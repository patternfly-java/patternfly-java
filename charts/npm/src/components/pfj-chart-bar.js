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
import { withDataStyle } from "../data-style.js";
import { ChartBar, ChartTooltip } from "@patternfly/react-charts/victory";

/**
 * A bar series. With the attribute tooltip, the labels are shown as ChartTooltip on hover. The attribute
 * constrain-to-visible-area keeps the tooltip inside the chart. The properties fill and stroke set the colors of the
 * bars: a color or a function that returns the color for a datum.
 */
export class ChartBarWebComponent extends ReactWrapperElement {
    static reactComponent = ChartBar;
    static properties = ["chartStyle", "data", "fill", "labels", "stroke"];

    reactProps() {
        const { tooltip, constrainToVisibleArea, ...props } = withDataStyle(super.reactProps(), ["fill", "stroke"]);
        if (!tooltip) {
            return constrainToVisibleArea === undefined ? props : { ...props, constrainToVisibleArea };
        }
        const tooltipProps = constrainToVisibleArea ? { constrainToVisibleArea: true } : {};
        return { ...props, labelComponent: React.createElement(ChartTooltip, tooltipProps) };
    }
}

defineChartElement("pfj-chart-bar", ChartBarWebComponent);
