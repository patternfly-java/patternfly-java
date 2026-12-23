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
import org.patternfly.chart.ColorScaleSupport;
import org.patternfly.chart.ConstrainToVisibleAreaSupport;
import org.patternfly.chart.Data;
import org.patternfly.chart.InvertSupport;
import org.patternfly.chart.LabelsSupport;
import org.patternfly.chart.LegendSupport;
import org.patternfly.chart.PaddingSupport;
import org.patternfly.chart.SizeSupport;
import org.patternfly.chart.SubTitlePositionSupport;
import org.patternfly.chart.ThemeSupport;
import org.patternfly.chart.Threshold;
import org.patternfly.chart.TitleSupport;

import elemental2.core.JsArray;
import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;
import static org.patternfly.chart.Threshold.threshold;

/**
 * A donut utilization chart shows a single value as a percentage of a whole, for example the usage of a resource. Nest it
 * inside a {@link ChartDonutThreshold} to show static thresholds.
 *
 * @see <a href="https://www.patternfly.org/charts/donut-utilization-chart">PatternFly donut utilization chart</a>
 */
public class ChartDonutUtilization extends BaseChart<ChartDonutUtilizationElement, ChartDonutUtilization> implements
        AriaSupport<ChartDonutUtilizationElement, ChartDonutUtilization>,
        ColorScaleSupport<ChartDonutUtilizationElement, ChartDonutUtilization>,
        ConstrainToVisibleAreaSupport<ChartDonutUtilizationElement, ChartDonutUtilization>,
        InvertSupport<ChartDonutUtilizationElement, ChartDonutUtilization>,
        LabelsSupport<ChartDonutUtilizationElement, ChartDonutUtilization, Data>,
        LegendSupport<ChartDonutUtilizationElement, ChartDonutUtilization>,
        PaddingSupport<ChartDonutUtilizationElement, ChartDonutUtilization>,
        SizeSupport<ChartDonutUtilizationElement, ChartDonutUtilization>,
        SubTitlePositionSupport<ChartDonutUtilizationElement, ChartDonutUtilization>,
        ThemeSupport<ChartDonutUtilizationElement, ChartDonutUtilization>,
        TitleSupport<ChartDonutUtilizationElement, ChartDonutUtilization> {

    // ------------------------------------------------------ factory

    public static ChartDonutUtilization chartDonutUtilization() {
        return new ChartDonutUtilization();
    }

    // ------------------------------------------------------ instance

    ChartDonutUtilization() {
        super(ChartType.ChartDonutUtilization,
                Js.uncheckedCast(createHtmlElement("pfj-chart-donut-utilization", ChartDonutUtilizationElement.class)));
    }

    // ------------------------------------------------------ builder

    /** Sets the utilization: the x value is the name, the y value the percentage. */
    public ChartDonutUtilization data(Data data) {
        element().data = data;
        return this;
    }

    /** Sets the thresholds as percentages: the color of the utilization changes when it reaches a threshold. */
    public ChartDonutUtilization thresholds(double... thresholds) {
        JsArray<Threshold> array = new JsArray<>();
        if (thresholds != null) {
            for (double value : thresholds) {
                array.push(threshold(value));
            }
        }
        element().thresholds = array;
        return this;
    }

    /** Sets the thresholds: the color of the utilization changes when it reaches a threshold. */
    public ChartDonutUtilization thresholds(Threshold... thresholds) {
        element().thresholds = thresholds != null ? JsArray.of(thresholds) : new JsArray<>();
        return this;
    }

    @Override
    public ChartDonutUtilization that() {
        return this;
    }

    // ------------------------------------------------------ api

    public Data data() {
        return element().data;
    }

    public JsArray<Threshold> thresholds() {
        return element().thresholds;
    }
}
