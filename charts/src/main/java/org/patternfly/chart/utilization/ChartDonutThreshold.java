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
package org.patternfly.chart.utilization;

import org.patternfly.chart.AriaSupport;
import org.patternfly.chart.BaseChart;
import org.patternfly.chart.ChartType;
import org.patternfly.chart.Data;
import org.patternfly.chart.LabelsSupport;
import org.patternfly.chart.SizeSupport;
import org.patternfly.chart.SubTitlePositionSupport;
import org.patternfly.chart.ThemeSupport;
import org.patternfly.chart.TitleSupport;

import elemental2.core.JsArray;
import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * A donut threshold chart shows static thresholds around a nested {@link ChartDonutUtilization}.
 *
 * @see <a href=
 *      "https://www.patternfly.org/charts/donut-utilization-chart">https://www.patternfly.org/charts/donut-utilization-chart</a>
 */
public class ChartDonutThreshold extends BaseChart<ChartDonutThresholdElement, ChartDonutThreshold> implements
        AriaSupport<ChartDonutThresholdElement, ChartDonutThreshold>,
        LabelsSupport<ChartDonutThresholdElement, ChartDonutThreshold, Data>,
        SizeSupport<ChartDonutThresholdElement, ChartDonutThreshold>,
        SubTitlePositionSupport<ChartDonutThresholdElement, ChartDonutThreshold>,
        ThemeSupport<ChartDonutThresholdElement, ChartDonutThreshold>,
        TitleSupport<ChartDonutThresholdElement, ChartDonutThreshold> {

    // ------------------------------------------------------ factory

    public static ChartDonutThreshold chartDonutThreshold() {
        return new ChartDonutThreshold();
    }

    // ------------------------------------------------------ instance

    ChartDonutThreshold() {
        super(ChartType.ChartDonutThreshold,
                Js.uncheckedCast(createHtmlElement("pfj-chart-donut-threshold", ChartDonutThresholdElement.class)));
    }

    // ------------------------------------------------------ add

    public ChartDonutThreshold addUtilization(ChartDonutUtilization utilization) {
        return add(utilization);
    }

    public ChartDonutThreshold add(ChartDonutUtilization utilization) {
        return add(utilization.element());
    }

    // ------------------------------------------------------ builder

    public ChartDonutThreshold data(Data... data) {
        element().data = data != null ? JsArray.of(data) : new JsArray<>();
        return this;
    }

    public ChartDonutThreshold invert() {
        element().setAttribute("invert", true);
        return this;
    }

    @Override
    public ChartDonutThreshold that() {
        return this;
    }

    // ------------------------------------------------------ api

    public JsArray<Data> data() {
        return element().data;
    }
}
