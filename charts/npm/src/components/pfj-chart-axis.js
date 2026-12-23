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
import { ChartAxis, ChartLabel } from "@patternfly/react-charts/victory";

const HIDDEN_AXIS_STYLE = {
    axis: { stroke: "transparent" },
    ticks: { stroke: "transparent" },
    tickLabels: { fill: "transparent" },
};

/**
 * An axis. The attribute hide-axis hides the axis line, ticks and tick labels, but keeps the axis label. The attributes
 * label-angle and label-dy position the axis label.
 */
export class ChartAxisWebComponent extends ReactWrapperElement {
    static reactComponent = ChartAxis;
    static properties = ["tickFormat", "tickValues"];

    reactProps() {
        const { hideAxis, labelAngle, labelDy, ...props } = super.reactProps();
        const labelProps = {
            ...(labelAngle !== undefined && { angle: labelAngle }),
            ...(labelDy !== undefined && { dy: labelDy }),
        };
        return {
            ...props,
            ...(hideAxis && { style: HIDDEN_AXIS_STYLE }),
            ...(Object.keys(labelProps).length > 0 && { axisLabelComponent: React.createElement(ChartLabel, labelProps) }),
        };
    }
}

defineChartElement("pfj-chart-axis", ChartAxisWebComponent);
