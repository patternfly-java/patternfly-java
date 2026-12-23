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
package org.patternfly.chart.cartesian;

import org.patternfly.chart.BaseChart;
import org.patternfly.chart.ChartType;
import org.patternfly.chart.Data;

import elemental2.core.JsArray;
import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * A box plot series: summarizes the values of each data point with minimum, first quartile, median, third quartile and
 * maximum. Create the data points with {@link Data#data(String, double[], String)} and add the box plot to a
 * {@link Chart}. In labels functions, the data points provide the statistics, for example {@link Data#median()}.
 *
 * @see <a href="https://www.patternfly.org/charts/box-plot-chart">PatternFly box plot chart</a>
 */
public class ChartBoxPlot extends BaseChart<ChartBoxPlotElement, ChartBoxPlot> {

    // ------------------------------------------------------ factory

    public static ChartBoxPlot chartBoxPlot() {
        return new ChartBoxPlot();
    }

    // ------------------------------------------------------ instance

    ChartBoxPlot() {
        super(ChartType.ChartBoxPlot, Js.uncheckedCast(createHtmlElement("pfj-chart-box-plot", ChartBoxPlotElement.class)));
    }

    // ------------------------------------------------------ builder

    public ChartBoxPlot data(Data... data) {
        element().data = data != null ? JsArray.of(data) : new JsArray<>();
        return this;
    }

    /** Sets the position of the labels relative to the box plot. */
    public ChartBoxPlot labelOrientation(LabelOrientation orientation) {
        element().setAttribute("label-orientation", orientation.name());
        return this;
    }

    /** Shows the maximum values as labels. */
    public ChartBoxPlot maxLabels() {
        element().setAttribute("max-labels", true);
        return this;
    }

    /** Shows the minimum values as labels. */
    public ChartBoxPlot minLabels() {
        element().setAttribute("min-labels", true);
        return this;
    }

    /** Sets the name of the series. Use the name to link a legend entry to the series, for example in a legend tooltip. */
    public ChartBoxPlot name(String name) {
        element().setAttribute("name", name);
        return this;
    }

    @Override
    public ChartBoxPlot that() {
        return this;
    }

    // ------------------------------------------------------ api

    public JsArray<Data> data() {
        return element().data;
    }
}
