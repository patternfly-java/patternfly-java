/*
 *  Copyright 2023 Red Hat
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
import React from "react";
import { createRoot } from "react-dom/client";
import { getTheme } from "@patternfly/react-charts/victory";

// ------------------------------------------------------ attributes

const NUMBER = /^-?\d+(?:\.\d+)?$/;

// Attributes that are never turned into React props
const IGNORED_ATTRIBUTES = new Set(["class", "id", "slot", "style"]);

// Attributes with free text, passed as strings: a series named "2024" or an axis label "007" must not become a number
const TEXT_ATTRIBUTES = new Set([
    "aria-desc",
    "aria-title",
    "group-sub-title",
    "group-title",
    "label",
    "name",
    "sub-title",
    "text",
    "title",
]);

// Props that expect React elements and can't be set as attributes
const DISALLOWED_PROPS = new Set([
    "containerComponent",
    "dataComponent",
    "events",
    "groupComponent",
    "labelComponent",
    "legendComponent",
    "subTitleComponent",
    "titleComponent",
]);

// Warnings already logged, to log each warning only once and not on every render
const warnings = new Set();

const warnOnce = (message) => {
    if (!warnings.has(message)) {
        warnings.add(message);
        console.warn(message);
    }
};

/**
 * Parses an attribute value to a boolean, number, JSON array or object, or string. A value that looks like JSON but
 * can't be parsed is returned as string, and a warning is logged.
 */
export const parseAttrValue = (value, name = "") => {
    if (value === "" || value === undefined || value === null) {
        // boolean attribute presence => true
        return true;
    }
    const trimmed = String(value).trim();
    if (trimmed === "true") return true;
    if (trimmed === "false") return false;
    if (NUMBER.test(trimmed)) return Number(trimmed);
    if ((trimmed.startsWith("{") && trimmed.endsWith("}")) || (trimmed.startsWith("[") && trimmed.endsWith("]"))) {
        try {
            return JSON.parse(trimmed);
        } catch (error) {
            warnOnce(`pfj-chart: attribute "${name}" looks like JSON but can't be parsed (${error.message}): ${trimmed}`);
        }
    }
    return value;
};

const dashToCamel = (str) => str.replace(/-([a-z])/g, (_, c) => c.toUpperCase());

const propsFromAttributes = (el) => {
    const props = {};
    for (const attr of el.attributes) {
        if (IGNORED_ATTRIBUTES.has(attr.name) || attr.name.startsWith("data-")) continue;
        const name = dashToCamel(attr.name);
        if (DISALLOWED_PROPS.has(name)) {
            warnOnce(`<${el.localName}>: attribute "${attr.name}" is ignored, "${name}" expects a React element`);
        } else if (TEXT_ATTRIBUTES.has(attr.name)) {
            props[name] = attr.value;
        } else {
            props[name] = parseAttrValue(attr.value, attr.name);
        }
    }
    return props;
};

/** Adds extra space to the bottom of a padding given as number or as object; an undefined padding stays undefined. */
const withExtraBottom = (padding, extra) => {
    if (typeof padding === "number") {
        return { top: padding, right: padding, bottom: padding + extra, left: padding };
    }
    if (padding && typeof padding === "object") {
        return { ...padding, bottom: Number(padding.bottom ?? 0) + extra };
    }
    return padding;
};

// ------------------------------------------------------ tree

/**
 * Builds the React element for a wrapper element and its nested wrapper elements. A nested element becomes a prop of its
 * parent if the parent maps its tag in childProps (for example an axis that becomes the axisComponent of a bullet chart)
 * or if its class is marked as container (it becomes the containerComponent). All other nested elements become children.
 */
export const buildReactElement = (el) => {
    const props = el.reactProps();
    const children = [];
    for (const child of el.children) {
        if (!(child instanceof ReactWrapperElement)) continue;
        const prop = el.constructor.childProps[child.localName] ?? (child.constructor.container ? "containerComponent" : null);
        if (prop) {
            props[prop] = buildReactElement(child);
        } else {
            children.push(buildReactElement(child));
        }
    }
    return React.createElement(el.reactComponent(), props, ...children);
};

// ------------------------------------------------------ element

/**
 * Base class for all chart elements. Each element maps to one PatternFly React chart component. Elements can be
 * nested to mirror the composition of PatternFly React charts. The outermost element (the root) mounts the React root
 * and renders the whole tree. Any change in the tree (attribute, property, child) re-renders the tree from the root, at
 * most once per animation frame.
 *
 * Subclasses set the static field reactComponent and list their properties in the static field properties.
 * Properties are meant for values that can't be expressed as attributes, like functions or structured data. Register
 * a subclass with defineChartElement().
 */
export class ReactWrapperElement extends HTMLElement {
    /** The PatternFly React component to render. */
    static reactComponent = null;

    /** Names of the properties forwarded as React props, in addition to the attributes. */
    static properties = [];

    /** Whether this element becomes the containerComponent of its parent instead of a child. */
    static container = false;

    /** Maps the tags of nested elements to the props they become instead of children, for example "axisComponent". */
    static childProps = {};

    /**
     * The section of the PatternFly theme ("chart" or "pie") whose padding the React component uses by default. A wrapped
     * bottom legend without explicit padding starts from this padding.
     */
    static themePadding = null;

    constructor() {
        super();
        this._props = {};
        this._reactRoot = null;
        this._mount = null;
        this._frame = 0;
        this._observedWidth = 0;
        this._legendExtraHeight = 0;
        this._mutationObserver = null;
        this._resizeObserver = null;
    }

    // ------------------------------------------------------ lifecycle

    connectedCallback() {
        this._upgradeProperties();
        const parentWrapper = this._parentWrapper();
        if (parentWrapper && this.parentElement !== parentWrapper) {
            warnOnce(
                `<${this.localName}> is ignored: nest it directly inside <${parentWrapper.localName}>, not inside <${this.parentElement.localName}>`,
            );
        }
        if (parentWrapper) {
            this._unmount();
            this._requestRender();
        } else {
            this._mountRoot();
        }
    }

    disconnectedCallback() {
        this._unmount();
    }

    // ------------------------------------------------------ react

    /** Returns the React component to render. */
    reactComponent() {
        return this.constructor.reactComponent;
    }

    /**
     * Returns the React props: parsed attributes, overridden by properties. Roots get the observed width as fallback. A
     * root with legendAllowWrap and a height grows by the extra height of the wrapped legend. A legend at the bottom
     * also gets the extra height as bottom padding, so that the legend rows get the room instead of the data area. Without
     * explicit padding, the bottom padding starts from the default padding of the theme.
     */
    reactProps() {
        const props = this._explicitProps();
        if (this.isRoot() && props.width === undefined && this._observedWidth > 0 && this.acceptsObservedWidth(props)) {
            props.width = this._observedWidth;
        }
        if (this.isRoot() && props.legendAllowWrap === true && props.height !== undefined) {
            props.legendAllowWrap = (extraHeight) => this._onLegendWrap(extraHeight);
            props.height = Number(props.height) + this._legendExtraHeight;
            if (this._legendExtraHeight > 0 && this.padsWrappedLegend(props)) {
                props.padding = withExtraBottom(props.padding ?? this._themePadding(props), this._legendExtraHeight);
            }
        }
        return props;
    }

    /** Whether a root without explicit width uses the observed width. Subclasses can opt out depending on the props. */
    acceptsObservedWidth(_props) {
        return true;
    }

    /**
     * Whether the extra height of a wrapped legend goes to the bottom padding as well. That's the case for a legend at
     * the bottom. Subclasses whose data area doesn't depend on the height can opt out.
     */
    padsWrappedLegend(props) {
        return String(props.legendPosition ?? "").startsWith("bottom");
    }

    /** Returns the default padding of the React component from the theme, if the subclass declares one. */
    _themePadding(props) {
        const section = this.constructor.themePadding;
        return section ? getTheme(props.themeColor)[section].padding : undefined;
    }

    /** Whether this element mounts the React root, that is, it isn't nested inside another chart element. */
    isRoot() {
        return this._reactRoot !== null;
    }

    /** Renders the tree synchronously. Only applies to roots. */
    renderNow() {
        if (this._frame) {
            cancelAnimationFrame(this._frame);
            this._frame = 0;
        }
        if (this._reactRoot) {
            // Victory scales the SVG to the width of its container. Limit the container to an explicit width, so that the
            // chart doesn't grow beyond it.
            const width = Number(this._props.width ?? this.getAttribute("width"));
            this._mount.style.maxWidth = width > 0 ? `${width}px` : "";
            this._reactRoot.render(buildReactElement(this));
        }
    }

    // ------------------------------------------------------ internal

    /** Returns the parsed attributes, overridden by the properties, without the props that depend on the element state. */
    _explicitProps() {
        const props = propsFromAttributes(this);
        for (const [name, value] of Object.entries(this._props)) {
            if (value !== undefined && value !== null) {
                props[name] = value;
            }
        }
        return props;
    }

    _mountRoot() {
        if (this._reactRoot) return;
        if (!this.shadowRoot) {
            // Light DOM children aren't rendered since there's no <slot>.
            const shadow = this.attachShadow({ mode: "open" });
            // --pfj-chart-svg-overflow: set to "visible" to let tooltips overflow the chart
            shadow.innerHTML = `<style>
                    :host { display: block; }
                    .container { width: 100%; height: 100%; }
                    .container svg { overflow: var(--pfj-chart-svg-overflow, hidden); }
                </style>
                <div class="container"></div>`;
        }
        this._mount = this.shadowRoot.querySelector(".container");
        this._reactRoot = createRoot(this._mount);
        // Nested elements upgraded before this element (e.g. because their custom element was defined first) mounted
        // their own root. Now that this element is the root, they're nested.
        for (const nested of this.querySelectorAll("*")) {
            if (nested instanceof ReactWrapperElement && nested.isRoot()) {
                nested._unmount();
            }
        }
        this._mutationObserver = new MutationObserver(() => this._scheduleRender());
        this._mutationObserver.observe(this, { attributes: true, childList: true, subtree: true });
        if (typeof ResizeObserver !== "undefined") {
            this._resizeObserver = new ResizeObserver((entries) => {
                for (const entry of entries) {
                    this._onResize(entry.contentRect.width);
                }
            });
            this._resizeObserver.observe(this);
        }
        // The resize observer reports the width only after the first frame. Measure it now, so that the first render
        // doesn't use the default width of Victory.
        this._observedWidth = this._contentWidth();
        this._scheduleRender();
    }

    _contentWidth() {
        const style = getComputedStyle(this);
        const horizontal = ["paddingLeft", "paddingRight", "borderLeftWidth", "borderRightWidth"]
            .map((name) => parseFloat(style[name]) || 0)
            .reduce((sum, value) => sum + value, 0);
        return Math.max(0, Math.floor(this.getBoundingClientRect().width - horizontal));
    }

    _unmount() {
        if (this._frame) {
            cancelAnimationFrame(this._frame);
            this._frame = 0;
        }
        this._mutationObserver?.disconnect();
        this._mutationObserver = null;
        this._resizeObserver?.disconnect();
        this._resizeObserver = null;
        if (this._reactRoot) {
            const reactRoot = this._reactRoot;
            this._reactRoot = null;
            reactRoot.unmount();
        }
    }

    _onResize(width) {
        const rounded = Math.floor(width);
        if (rounded !== this._observedWidth) {
            this._observedWidth = rounded;
            this._scheduleRender();
        }
    }

    _onLegendWrap(extraHeight) {
        if (extraHeight !== this._legendExtraHeight) {
            this._legendExtraHeight = extraHeight;
            this._scheduleRender();
        }
    }

    _parentWrapper() {
        for (let parent = this.parentElement; parent; parent = parent.parentElement) {
            if (parent instanceof ReactWrapperElement) return parent;
        }
        return null;
    }

    _rootWrapper() {
        let root = this;
        for (let parent = this._parentWrapper(); parent; parent = parent._parentWrapper()) {
            root = parent;
        }
        return root;
    }

    _requestRender() {
        this._rootWrapper()._scheduleRender();
    }

    _scheduleRender() {
        if (!this._reactRoot || this._frame) return;
        this._frame = requestAnimationFrame(() => {
            this._frame = 0;
            this.renderNow();
        });
    }

    // Properties set before the element was upgraded shadow the accessors. Re-apply them.
    _upgradeProperties() {
        for (const name of this.constructor._allProperties()) {
            if (Object.prototype.hasOwnProperty.call(this, name)) {
                const value = this[name];
                delete this[name];
                this[name] = value;
            }
        }
    }

    static _allProperties() {
        const names = new Set();
        for (let c = this; c && c !== ReactWrapperElement; c = Object.getPrototypeOf(c)) {
            if (Object.prototype.hasOwnProperty.call(c, "properties")) {
                c.properties.forEach((name) => names.add(name));
            }
        }
        return names;
    }
}

/**
 * Defines accessors for the properties declared by the class (and its superclasses) and registers the custom element.
 * A property change requests a re-render of the tree.
 */
export const defineChartElement = (tag, elementClass) => {
    for (const name of elementClass._allProperties()) {
        if (Object.prototype.hasOwnProperty.call(elementClass.prototype, name)) continue;
        Object.defineProperty(elementClass.prototype, name, {
            configurable: true,
            enumerable: true,
            get() {
                return this._props[name];
            },
            set(value) {
                this._props[name] = value;
                this._requestRender();
            },
        });
    }
    if (!customElements.get(tag)) {
        customElements.define(tag, elementClass);
    }
    return elementClass;
};

/** Properties of the charts with a domain: the chart, groups and stacks. Add them to COMMON_PROPERTIES. */
export const DOMAIN_PROPERTIES = ["domain", "domainPadding", "maxDomain", "minDomain"];

/** Properties shared by the PatternFly React chart components. */
export const COMMON_PROPERTIES = [
    "data",
    "height",
    "labels",
    "legendData",
    "legendOrientation",
    "legendPosition",
    "padding",
    "subTitle",
    "subTitlePosition",
    "themeColor",
    "title",
    "width",
];
