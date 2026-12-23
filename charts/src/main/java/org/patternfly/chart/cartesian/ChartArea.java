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
 * An area series: the data points connected by a line, with the area below the line filled. Add it to a
 * {@link ChartGroup}.
 *
 * @see <a href="https://www.patternfly.org/charts/area-chart">PatternFly area chart</a>
 */
public class ChartArea extends BaseChart<ChartAreaElement, ChartArea> {

    // ------------------------------------------------------ factory

    public static ChartArea chartArea() {
        return new ChartArea();
    }

    // ------------------------------------------------------ instance

    ChartArea() {
        super(ChartType.ChartArea, Js.uncheckedCast(createHtmlElement("pfj-chart-area", ChartAreaElement.class)));
    }

    // ------------------------------------------------------ builder

    public ChartArea data(Data... data) {
        element().data = data != null ? JsArray.of(data) : new JsArray<>();
        return this;
    }

    /** Sets the interpolation between the data points. */
    public ChartArea interpolation(Interpolation interpolation) {
        element().setAttribute("interpolation", interpolation.name());
        return this;
    }

    /** Sets the name of the series. Use the name to link a legend entry to the series, for example in a legend tooltip. */
    public ChartArea name(String name) {
        element().setAttribute("name", name);
        return this;
    }

    @Override
    public ChartArea that() {
        return this;
    }

    // ------------------------------------------------------ api

    public JsArray<Data> data() {
        return element().data;
    }
}
