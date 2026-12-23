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
import { defineChartElement, ReactWrapperElement } from "../react-wrapper.js";
import {
    ChartContainer,
    ChartCursorContainer,
    ChartLabel,
    ChartLegendTooltip,
    ChartTooltip,
    ChartVoronoiContainer,
    createContainer,
} from "@patternfly/react-charts/victory";
import { VictoryZoomContainer } from "victory-zoom-container";

/** Maps the type attribute to the PatternFly React container component. */
export const CONTAINER_TYPES = {
    container: ChartContainer,
    cursor: ChartCursorContainer,
    voronoi: ChartVoronoiContainer,
    // the order is important: voronoi for the tooltips, cursor for the cursor line
    voronoiCursor: createContainer("voronoi", "cursor"),
    zoom: VictoryZoomContainer,
};

const DEFAULT_LEGEND_TOOLTIP_TITLE = (datum) => datum.x;

// Moves the tooltip to the center of a range bar (from y0 to y), so that the pointer appears centered.
const CENTER_ON_RANGE = ({ x, x0 }) => -(x - x0) / 2;

/** Builds a ChartTooltip from the tooltip-* attributes or returns undefined if there are none. */
const customTooltip = ({ tooltipOrientation, tooltipDy, tooltipCenterOnRange, tooltipLabelDx, tooltipLabelTextAnchor }) => {
    const labelProps = {
        ...(tooltipLabelDx !== undefined && { dx: tooltipLabelDx }),
        ...(tooltipLabelTextAnchor !== undefined && { textAnchor: tooltipLabelTextAnchor }),
    };
    const tooltipProps = {
        ...(tooltipOrientation !== undefined && { orientation: tooltipOrientation }),
        ...(tooltipDy !== undefined && { dy: tooltipDy }),
        ...(tooltipCenterOnRange && { dx: CENTER_ON_RANGE }),
        ...(Object.keys(labelProps).length > 0 && { labelComponent: React.createElement(ChartLabel, labelProps) }),
    };
    return Object.keys(tooltipProps).length > 0 ? React.createElement(ChartTooltip, tooltipProps) : undefined;
};

/**
 * A container element. Nested inside another chart element, it becomes the containerComponent of its parent. As root,
 * it renders its children, for example a ChartLabel used as caption. The attribute type selects the container
 * component (see CONTAINER_TYPES) and defaults to "container".
 *
 * With the attribute legend-tooltip, the tooltip is a ChartLegendTooltip that uses the legend data of the parent chart.
 * The property legendTooltipTitle sets the function for the tooltip title (default: the x value of the datum).
 *
 * The attributes tooltip-orientation, tooltip-dy, tooltip-center-on-range, tooltip-label-dx and tooltip-label-text-anchor
 * customize the tooltip, for example for range bars.
 */
export class ChartContainerWebComponent extends ReactWrapperElement {
    static container = true;
    static properties = ["height", "labels", "legendTooltipTitle", "title", "width"];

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
        const {
            type: _type,
            legendTooltip,
            legendTooltipTitle,
            tooltipOrientation,
            tooltipDy,
            tooltipCenterOnRange,
            tooltipLabelDx,
            tooltipLabelTextAnchor,
            ...props
        } = super.reactProps();
        const tooltip = customTooltip({
            tooltipOrientation,
            tooltipDy,
            tooltipCenterOnRange,
            tooltipLabelDx,
            tooltipLabelTextAnchor,
        });
        if (tooltip) {
            props.labelComponent = tooltip;
        }
        if (legendTooltip) {
            props.labelComponent = React.createElement(ChartLegendTooltip, {
                legendData: this._parentWrapper()?._explicitProps().legendData,
                title: legendTooltipTitle ?? DEFAULT_LEGEND_TOOLTIP_TITLE,
            });
        }
        // Without dimensions, Victory renders an invalid viewBox ("0 0 undefined undefined") for responsive containers.
        if (this.isRoot() && props.width === undefined && props.height === undefined && props.responsive === undefined) {
            props.responsive = false;
        }
        return props;
    }
}

defineChartElement("pfj-chart-container", ChartContainerWebComponent);
