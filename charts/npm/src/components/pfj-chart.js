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
import { COMMON_PROPERTIES, defineChartElement, DOMAIN_PROPERTIES, ReactWrapperElement } from "../react-wrapper.js";
import { Chart, ChartLegend } from "@patternfly/react-charts/victory";
import { resolveItemsPerRow } from "../legend.js";

/**
 * The root of axis-based charts. The property legendItemsPerRow sets the number of legend items per row: either a number
 * or a function that receives the width of the chart, for example to show fewer items per row on narrow charts.
 */
export class ChartWebComponent extends ReactWrapperElement {
    static reactComponent = Chart;
    static themePadding = "chart";
    static properties = [...COMMON_PROPERTIES, ...DOMAIN_PROPERTIES, "legendItemsPerRow"];

    reactProps() {
        const { legendItemsPerRow, ...props } = super.reactProps();
        if (legendItemsPerRow === undefined) {
            return props;
        }
        const itemsPerRow = resolveItemsPerRow(legendItemsPerRow, props.width);
        return { ...props, legendComponent: React.createElement(ChartLegend, { itemsPerRow }) };
    }
}

defineChartElement("pfj-chart", ChartWebComponent);
