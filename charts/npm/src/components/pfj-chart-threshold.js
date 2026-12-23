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
import { withDataStyle } from "../data-style.js";
import { ChartThreshold } from "@patternfly/react-charts/victory";

/**
 * A threshold line. The attributes stroke (the color) and stroke-dasharray are merged into the data style. The property
 * chartStyle sets the Victory style prop (style is taken by the HTML element).
 */
export class ChartThresholdWebComponent extends ReactWrapperElement {
    static reactComponent = ChartThreshold;
    static properties = ["chartStyle", "data"];

    reactProps() {
        return withDataStyle(super.reactProps(), ["stroke", "strokeDasharray"]);
    }
}

defineChartElement("pfj-chart-threshold", ChartThresholdWebComponent);
