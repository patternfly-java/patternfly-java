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
import { afterEach, describe, expect, it, vi } from "vite-plus/test";
import React from "react";
import { buildReactElement, defineChartElement, parseAttrValue, ReactWrapperElement } from "../src/react-wrapper.js";

// ------------------------------------------------------ test elements

const Root = (props) => React.createElement("div", { "data-testid": "root" }, props.children);
const Child = () => React.createElement("span");
const Container = () => null;

class TestRoot extends ReactWrapperElement {
    static reactComponent = Root;
    static properties = ["data", "labels", "width"];
}

class TestChild extends ReactWrapperElement {
    static reactComponent = Child;
    static properties = ["data"];
}

class TestContainer extends ReactWrapperElement {
    static reactComponent = Container;
    static container = true;
    static properties = ["labels"];
}

defineChartElement("test-root", TestRoot);
defineChartElement("test-child", TestChild);
defineChartElement("test-container", TestContainer);

const nextFrame = () => new Promise((resolve) => requestAnimationFrame(() => resolve()));

const attach = (el) => {
    document.body.append(el);
    return el;
};

afterEach(() => {
    document.body.replaceChildren();
    vi.restoreAllMocks();
});

// ------------------------------------------------------ tests

describe("parseAttrValue", () => {
    it("treats an empty attribute as true", () => {
        expect(parseAttrValue("")).toBe(true);
    });

    it("parses booleans", () => {
        expect(parseAttrValue("true")).toBe(true);
        expect(parseAttrValue("false")).toBe(false);
    });

    it("parses positive, negative and decimal numbers", () => {
        expect(parseAttrValue("42")).toBe(42);
        expect(parseAttrValue("-7")).toBe(-7);
        expect(parseAttrValue("3.5")).toBe(3.5);
        expect(parseAttrValue("1704067200000")).toBe(1704067200000);
    });

    it("parses JSON arrays and objects", () => {
        expect(parseAttrValue('[{"x":"a","y":1}]')).toEqual([{ x: "a", y: 1 }]);
        expect(parseAttrValue('{"top":20}')).toEqual({ top: 20 });
    });

    it("keeps invalid JSON and other values as strings", () => {
        expect(parseAttrValue("[oops")).toBe("[oops");
        expect(parseAttrValue("{oops}")).toBe("{oops}");
        expect(parseAttrValue("blue")).toBe("blue");
    });

    it("warns once about a value that looks like JSON but can't be parsed", () => {
        const warn = vi.spyOn(console, "warn").mockImplementation(() => {});

        parseAttrValue("[1, 2,]", "data");
        parseAttrValue("[1, 2,]", "data");

        expect(warn).toHaveBeenCalledTimes(1);
        expect(warn.mock.calls[0][0]).toContain('attribute "data"');
    });

    it("doesn't warn about valid JSON or plain strings", () => {
        const warn = vi.spyOn(console, "warn").mockImplementation(() => {});

        parseAttrValue("[1, 2]", "data");
        parseAttrValue("blue", "color");

        expect(warn).not.toHaveBeenCalled();
    });
});

describe("reactProps", () => {
    it("turns attributes into camel case props", () => {
        const el = document.createElement("test-root");
        el.setAttribute("aria-title", "Pets");
        el.setAttribute("max-domain", "100");
        el.setAttribute("invert", "");

        expect(el.reactProps()).toEqual({ ariaTitle: "Pets", maxDomain: 100, invert: true });
    });

    it("ignores standard, data and React element attributes", () => {
        const el = document.createElement("test-root");
        el.setAttribute("class", "c");
        el.setAttribute("id", "i");
        el.setAttribute("style", "color: red");
        el.setAttribute("data-ouia-component-type", "PF6/ChartPie");
        el.setAttribute("container-component", "x");
        vi.spyOn(console, "warn").mockImplementation(() => {});

        expect(el.reactProps()).toEqual({});
    });

    it("warns once about an attribute that expects a React element", () => {
        const warn = vi.spyOn(console, "warn").mockImplementation(() => {});
        const el = document.createElement("test-root");
        el.setAttribute("label-component", "x");

        el.reactProps();
        el.reactProps();

        expect(warn).toHaveBeenCalledTimes(1);
        expect(warn.mock.calls[0][0]).toContain('"label-component" is ignored');
    });

    it("keeps free text attributes as strings", () => {
        const el = document.createElement("test-root");
        el.setAttribute("name", "2024");
        el.setAttribute("label", "007");
        el.setAttribute("text", "true");
        el.setAttribute("aria-title", "42");

        expect(el.reactProps()).toEqual({ name: "2024", label: "007", text: "true", ariaTitle: "42" });
    });

    it("lets properties win over attributes", () => {
        const el = document.createElement("test-root");
        const labels = () => "label";
        el.setAttribute("data", '[{"x":"a","y":1}]');
        el.data = [{ x: "b", y: 2 }];
        el.labels = labels;

        expect(el.reactProps()).toEqual({ data: [{ x: "b", y: 2 }], labels });
    });

    it("omits properties set to null or undefined", () => {
        const el = document.createElement("test-root");
        el.data = null;
        el.labels = undefined;

        expect(el.reactProps()).toEqual({});
    });

    it("re-applies properties set before the element was upgraded", () => {
        class Late extends ReactWrapperElement {
            static reactComponent = Root;
            static properties = ["data"];
        }
        const el = document.createElement("test-late");
        el.data = [1, 2];
        defineChartElement("test-late", Late);
        customElements.upgrade(el);
        attach(el);

        expect(el.reactProps().data).toEqual([1, 2]);
    });
});

describe("buildReactElement", () => {
    it("builds nested elements as children", () => {
        const root = document.createElement("test-root");
        const child1 = document.createElement("test-child");
        const child2 = document.createElement("test-child");
        child1.data = [1];
        child2.setAttribute("name", "second");
        root.append(child1, document.createElement("div"), child2);

        const tree = buildReactElement(root);

        expect(tree.type).toBe(Root);
        const children = React.Children.toArray(tree.props.children);
        expect(children).toHaveLength(2);
        expect(children[0].type).toBe(Child);
        expect(children[0].props.data).toEqual([1]);
        expect(children[1].props.name).toBe("second");
    });

    it("builds deeply nested elements recursively", () => {
        const root = document.createElement("test-root");
        const group = document.createElement("test-child");
        const leaf = document.createElement("test-child");
        leaf.data = ["leaf"];
        group.append(leaf);
        root.append(group);

        const tree = buildReactElement(root);

        const groupElement = React.Children.only(tree.props.children);
        const leafElement = React.Children.only(groupElement.props.children);
        expect(leafElement.props.data).toEqual(["leaf"]);
    });

    it("maps a child to the prop declared by the parent", () => {
        class Mapping extends ReactWrapperElement {
            static reactComponent = Root;
            static childProps = { "test-child": "axisComponent" };
        }
        defineChartElement("test-mapping", Mapping);
        const parent = document.createElement("test-mapping");
        parent.append(document.createElement("test-child"), document.createElement("test-container"));

        const tree = buildReactElement(parent);

        expect(tree.props.axisComponent.type).toBe(Child);
        expect(tree.props.containerComponent.type).toBe(Container);
        expect(React.Children.toArray(tree.props.children)).toHaveLength(0);
    });

    it("maps a container child to the containerComponent prop", () => {
        const root = document.createElement("test-root");
        const container = document.createElement("test-container");
        const labels = () => "tooltip";
        container.labels = labels;
        container.setAttribute("constrain-to-visible-area", "");
        root.append(container, document.createElement("test-child"));

        const tree = buildReactElement(root);

        expect(tree.props.containerComponent.type).toBe(Container);
        expect(tree.props.containerComponent.props).toEqual({ labels, constrainToVisibleArea: true });
        expect(React.Children.toArray(tree.props.children)).toHaveLength(1);
    });
});

describe("root", () => {
    it("treats only the outermost element as root", () => {
        const root = document.createElement("test-root");
        const child = document.createElement("test-child");
        root.append(child);
        attach(root);

        expect(root.isRoot()).toBe(true);
        expect(child.isRoot()).toBe(false);
        expect(child.shadowRoot).toBeNull();
    });

    it("renders the React tree into its shadow root", async () => {
        const root = attach(document.createElement("test-root"));
        await nextFrame();
        await nextFrame();

        expect(root.shadowRoot.querySelector("[data-testid=root]")).not.toBeNull();
    });

    it("becomes a child when moved into another chart element", () => {
        const outer = attach(document.createElement("test-root"));
        const inner = attach(document.createElement("test-root"));
        expect(inner.isRoot()).toBe(true);

        outer.append(inner);

        expect(inner.isRoot()).toBe(false);
        expect(outer.isRoot()).toBe(true);
    });

    it("warns about a chart element behind a plain element", () => {
        const warn = vi.spyOn(console, "warn").mockImplementation(() => {});
        const root = document.createElement("test-root");
        const wrapper = document.createElement("div");
        wrapper.append(document.createElement("test-child"));
        root.append(wrapper);

        attach(root);

        expect(warn).toHaveBeenCalledTimes(1);
        expect(warn.mock.calls[0][0]).toContain("<test-child> is ignored");
    });

    it("demotes nested roots when the parent is upgraded later", () => {
        const parent = document.createElement("test-late-parent");
        const child = document.createElement("test-child");
        parent.append(child);
        attach(parent);
        expect(child.isRoot()).toBe(true);

        class LateParent extends ReactWrapperElement {
            static reactComponent = Root;
        }
        defineChartElement("test-late-parent", LateParent);

        expect(parent.isRoot()).toBe(true);
        expect(child.isRoot()).toBe(false);
    });

    it("uses the observed width unless a width is set", () => {
        const root = attach(document.createElement("test-root"));
        root._onResize(321.7);
        expect(root.reactProps().width).toBe(321);

        root.width = 500;
        expect(root.reactProps().width).toBe(500);
    });

    it("lets the page control the SVG overflow with a custom property", () => {
        const root = attach(document.createElement("test-root"));

        const css = root.shadowRoot.querySelector("style").textContent;

        expect(css).toContain("overflow: var(--pfj-chart-svg-overflow, hidden)");
    });

    it("limits the render container to an explicit width", () => {
        const root = attach(document.createElement("test-root"));
        const mount = root.shadowRoot.querySelector(".container");

        root.renderNow();
        expect(mount.style.maxWidth).toBe("");

        root.setAttribute("width", "300");
        root.renderNow();
        expect(mount.style.maxWidth).toBe("300px");

        root.width = 450;
        root.renderNow();
        expect(mount.style.maxWidth).toBe("450px");
    });

    it("drops the observed width when the root is hidden", () => {
        const root = attach(document.createElement("test-root"));
        root._onResize(400);
        expect(root.reactProps().width).toBe(400);

        root._onResize(0);
        expect(root.reactProps().width).toBeUndefined();
    });

    it("grows by the extra height of a wrapped legend", () => {
        const root = attach(document.createElement("test-root"));
        root.setAttribute("legend-allow-wrap", "");
        root.setAttribute("height", "200");

        const props = root.reactProps();
        expect(props.height).toBe(200);
        expect(typeof props.legendAllowWrap).toBe("function");

        props.legendAllowWrap(40);
        expect(root.reactProps().height).toBe(240);
    });

    it("moves a bottom legend down by the extra height of a wrapped legend", () => {
        const root = attach(document.createElement("test-root"));
        root.setAttribute("legend-allow-wrap", "");
        root.setAttribute("legend-position", "bottom");
        root.setAttribute("height", "200");
        root.setAttribute("padding", '{"top":20,"right":30,"bottom":110,"left":90}');

        root.reactProps().legendAllowWrap(40);

        expect(root.reactProps().padding).toEqual({ top: 20, right: 30, bottom: 150, left: 90 });
    });

    it("expands a single padding value for a wrapped bottom legend", () => {
        const root = attach(document.createElement("test-root"));
        root.setAttribute("legend-allow-wrap", "");
        root.setAttribute("legend-position", "bottom-left");
        root.setAttribute("height", "200");
        root.setAttribute("padding", "50");

        root.reactProps().legendAllowWrap(40);

        expect(root.reactProps().padding).toEqual({ top: 50, right: 50, bottom: 90, left: 50 });
    });

    it("keeps the padding of a wrapped legend that isn't at the bottom", () => {
        const root = attach(document.createElement("test-root"));
        root.setAttribute("legend-allow-wrap", "");
        root.setAttribute("legend-position", "right");
        root.setAttribute("height", "200");
        root.setAttribute("padding", "50");

        root.reactProps().legendAllowWrap(40);

        expect(root.reactProps().padding).toBe(50);
    });

    it("passes legendAllowWrap as is without height", () => {
        const root = attach(document.createElement("test-root"));
        root.setAttribute("legend-allow-wrap", "");

        expect(root.reactProps().legendAllowWrap).toBe(true);
    });

    it("measures its width before the first render", () => {
        vi.spyOn(HTMLElement.prototype, "getBoundingClientRect").mockReturnValue({ width: 640.6 });
        const root = document.createElement("test-root");
        root.style.padding = "0 10px";

        attach(root);

        expect(root.reactProps().width).toBe(620);
    });

    it("doesn't re-render for an unchanged legend height", async () => {
        const root = attach(document.createElement("test-root"));
        await nextFrame();
        const render = vi.spyOn(root, "renderNow");

        root._onLegendWrap(40);
        await nextFrame();
        root._onLegendWrap(40);
        await nextFrame();

        expect(render).toHaveBeenCalledTimes(1);
    });

    it("ignores the observed width for nested elements", () => {
        const root = document.createElement("test-root");
        const child = document.createElement("test-child");
        root.append(child);
        attach(root);
        child._onResize(300);

        expect(child.reactProps().width).toBeUndefined();
    });
});

describe("rendering", () => {
    it("coalesces changes into one render per frame", async () => {
        const root = document.createElement("test-root");
        const child = document.createElement("test-child");
        root.append(child);
        attach(root);
        await nextFrame();
        const render = vi.spyOn(root, "renderNow");

        root.data = [1];
        root.labels = () => "x";
        child.data = [2];
        child.setAttribute("name", "n");
        root.append(document.createElement("test-child"));
        await nextFrame();

        expect(render).toHaveBeenCalledTimes(1);
    });

    it("re-renders when only an attribute changes", async () => {
        const root = attach(document.createElement("test-root"));
        await nextFrame();
        const render = vi.spyOn(root, "renderNow");

        root.setAttribute("height", "300");
        // the mutation observer schedules the render in a microtask, after nextFrame() registered its callback
        await nextFrame();
        await nextFrame();

        expect(render).toHaveBeenCalledTimes(1);
    });

    it("re-renders the root when a nested property changes", async () => {
        const root = document.createElement("test-root");
        const child = document.createElement("test-child");
        root.append(child);
        attach(root);
        await nextFrame();
        const render = vi.spyOn(root, "renderNow");

        child.data = [42];
        await nextFrame();

        expect(render).toHaveBeenCalledTimes(1);
    });

    it("re-renders without a child that was removed", async () => {
        const root = document.createElement("test-root");
        const child = document.createElement("test-child");
        root.append(child, document.createElement("test-child"));
        attach(root);
        await nextFrame();
        const render = vi.spyOn(root, "renderNow");

        child.remove();
        // the mutation observer schedules the render in a microtask, after nextFrame() registered its callback
        await nextFrame();
        await nextFrame();

        expect(render).toHaveBeenCalledTimes(1);
        expect(React.Children.toArray(buildReactElement(root).props.children)).toHaveLength(1);
    });

    it("mounts and renders again when re-attached", async () => {
        const root = attach(document.createElement("test-root"));
        await nextFrame();
        root.remove();
        expect(root.isRoot()).toBe(false);

        attach(root);
        await nextFrame();
        await nextFrame();

        expect(root.isRoot()).toBe(true);
        expect(root.shadowRoot.querySelector("[data-testid=root]")).not.toBeNull();
    });

    it("stops rendering when disconnected", async () => {
        const root = attach(document.createElement("test-root"));
        const render = vi.spyOn(root, "renderNow");

        root.remove();
        root.data = [1];
        await nextFrame();

        expect(render).not.toHaveBeenCalled();
        expect(root.isRoot()).toBe(false);
    });
});
