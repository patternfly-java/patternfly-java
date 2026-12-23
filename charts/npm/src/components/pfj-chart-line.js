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
import { ChartLine } from "@patternfly/react-charts/victory";

/**
 * A line series. The attribute stroke-dasharray (for example "3,3" for a dashed line) is merged into the data style.
 * The property chartStyle sets the Victory style prop (style is taken by the HTML element).
 */
export class ChartLineWebComponent extends ReactWrapperElement {
    static reactComponent = ChartLine;
    static properties = ["chartStyle", "data"];

    reactProps() {
        const { chartStyle, strokeDasharray, ...props } = super.reactProps();
        if (chartStyle === undefined && strokeDasharray === undefined) {
            return props;
        }
        const style = { ...chartStyle };
        if (strokeDasharray !== undefined) {
            style.data = { ...style.data, strokeDasharray: String(strokeDasharray) };
        }
        return { ...props, style };
    }
}

defineChartElement("pfj-chart-line", ChartLineWebComponent);
