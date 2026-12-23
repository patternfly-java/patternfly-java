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
import { defineChartElement, ReactWrapperElement } from "../react-wrapper.js";
import { ChartContainer, ChartVoronoiContainer } from "@patternfly/react-charts/victory";

/** Maps the type attribute to the PatternFly React container component. */
export const CONTAINER_TYPES = {
    container: ChartContainer,
    voronoi: ChartVoronoiContainer,
};

/**
 * A container element. Nested inside another chart element, it becomes the containerComponent of its parent. As root,
 * it renders its children, for example a ChartLabel used as caption. The attribute type selects the container
 * component (see CONTAINER_TYPES) and defaults to "container".
 */
export class ChartContainerWebComponent extends ReactWrapperElement {
    static container = true;
    static properties = ["height", "labels", "title", "width"];

    reactComponent() {
        const type = this.getAttribute("type") ?? "container";
        const component = CONTAINER_TYPES[type];
        if (!component) {
            console.warn(`pfj-chart-container: unknown type "${type}", using "container"`);
            return ChartContainer;
        }
        return component;
    }

    // Victory needs both dimensions for the viewBox. Without a height, keep the default size of the container.
    acceptsObservedWidth(props) {
        return props.height !== undefined;
    }

    reactProps() {
        const { type: _type, ...props } = super.reactProps();
        // Without dimensions, Victory renders an invalid viewBox ("0 0 undefined undefined") for responsive containers.
        if (this.isRoot() && props.width === undefined && props.height === undefined && props.responsive === undefined) {
            props.responsive = false;
        }
        return props;
    }
}

defineChartElement("pfj-chart-container", ChartContainerWebComponent);
