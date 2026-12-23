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
 * A line series: the data points connected by a line. Add it to a {@link ChartGroup}.
 *
 * @see <a href="https://www.patternfly.org/charts/line-chart">PatternFly line chart</a>
 */
public class ChartLine extends BaseChart<ChartLineElement, ChartLine> {

    // ------------------------------------------------------ factory

    public static ChartLine chartLine() {
        return new ChartLine();
    }

    // ------------------------------------------------------ instance

    ChartLine() {
        super(ChartType.ChartLine, Js.uncheckedCast(createHtmlElement("pfj-chart-line", ChartLineElement.class)));
    }

    // ------------------------------------------------------ builder

    public ChartLine data(Data... data) {
        element().data = data != null ? JsArray.of(data) : new JsArray<>();
        return this;
    }

    /** Sets the name of the series. Use the name to link a legend entry to the series, for example in a legend tooltip. */
    public ChartLine name(String name) {
        element().setAttribute("name", name);
        return this;
    }

    /**
     * Sets the pattern of dashes and gaps of the line, for example {@code "3,3"} for a dashed line. Use
     * {@link org.patternfly.chart.LegendData#symbol(String) symbol("dash")} for the matching legend entry.
     */
    public ChartLine strokeDasharray(String dasharray) {
        element().setAttribute("stroke-dasharray", dasharray);
        return this;
    }

    @Override
    public ChartLine that() {
        return this;
    }

    // ------------------------------------------------------ api

    public JsArray<Data> data() {
        return element().data;
    }
}
