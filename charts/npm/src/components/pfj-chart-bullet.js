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
import { COMMON_PROPERTIES, defineChartElement, ReactWrapperElement } from "../react-wrapper.js";
import { ChartBullet } from "@patternfly/react-charts/victory";
import { resolveItemsPerRow } from "../legend.js";

/**
 * A bullet chart. A nested pfj-chart-axis becomes the axisComponent, for example for custom ticks. Nested inside another
 * chart element, for example a pfj-chart-container that groups several bullet charts, the bullet chart isn't standalone
 * and renders into the SVG of its parent. The property legendItemsPerRow is either a number or a function that receives
 * the width of the chart.
 */
export class ChartBulletWebComponent extends ReactWrapperElement {
    static reactComponent = ChartBullet;
    static childProps = { "pfj-chart-axis": "axisComponent" };
    static properties = [
        ...COMMON_PROPERTIES,
        "comparativeErrorMeasureData",
        "comparativeErrorMeasureLegendData",
        "comparativeWarningMeasureData",
        "comparativeWarningMeasureLegendData",
        "groupSubTitle",
        "groupTitle",
        "legendItemsPerRow",
        "maxDomain",
        "minDomain",
        "primaryDotMeasureData",
        "primaryDotMeasureLegendData",
        "primarySegmentedMeasureData",
        "primarySegmentedMeasureLegendData",
        "qualitativeRangeData",
        "qualitativeRangeLegendData",
        "titlePosition",
    ];

    reactProps() {
        const { legendItemsPerRow, ...props } = super.reactProps();
        if (legendItemsPerRow !== undefined) {
            props.legendItemsPerRow = resolveItemsPerRow(legendItemsPerRow, props.width);
        }
        if (props.standalone === undefined && this._parentWrapper()) {
            props.standalone = false;
        }
        return props;
    }

    /**
     * The bullet chart draws its measures in an area of fixed size and places a bottom legend relative to it. More
     * bottom padding would move the legend up instead of making room for the wrapped rows; the extra height suffices.
     */
    padsWrappedLegend(_props) {
        return false;
    }
}

defineChartElement("pfj-chart-bullet", ChartBulletWebComponent);
