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
 * A threshold line, for example a limit that changes over time. Add it to a {@link Chart}. Use
 * {@link org.patternfly.chart.LegendData#symbol(String) symbol("threshold")} for the matching legend entry.
 *
 * @see <a href="https://www.patternfly.org/charts/threshold-chart">PatternFly threshold chart</a>
 */
public class ChartThreshold extends BaseChart<ChartThresholdElement, ChartThreshold> {

    // ------------------------------------------------------ factory

    public static ChartThreshold chartThreshold() {
        return new ChartThreshold();
    }

    // ------------------------------------------------------ instance

    ChartThreshold() {
        super(ChartType.ChartThreshold,
                Js.uncheckedCast(createHtmlElement("pfj-chart-threshold", ChartThresholdElement.class)));
    }

    // ------------------------------------------------------ builder

    public ChartThreshold data(Data... data) {
        element().data = data != null ? JsArray.of(data) : new JsArray<>();
        return this;
    }

    /**
     * Sets the name of the threshold. Use the name to link a legend entry to the threshold, for example in a legend
     * tooltip.
     */
    public ChartThreshold name(String name) {
        element().setAttribute("name", name);
        return this;
    }

    /** Sets the color of the line, for example a CSS custom property like {@code var(--my-color)}. */
    public ChartThreshold stroke(String color) {
        element().setAttribute("stroke", color);
        return this;
    }

    @Override
    public ChartThreshold that() {
        return this;
    }

    // ------------------------------------------------------ api

    public JsArray<Data> data() {
        return element().data;
    }
}
