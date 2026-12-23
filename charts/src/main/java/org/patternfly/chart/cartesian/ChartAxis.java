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

import java.util.function.Function;

import org.patternfly.chart.BaseChart;
import org.patternfly.chart.ChartType;
import org.patternfly.chart.Tick;

import elemental2.core.JsArray;
import jsinterop.base.Any;
import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * An axis of a {@link Chart}. By default, the axis is the independent (x) axis. Use {@link #dependentAxis()} for the
 * dependent (y) axis.
 *
 * @see <a href="https://www.patternfly.org/charts/about-charts">PatternFly charts</a>
 */
public class ChartAxis extends BaseChart<ChartAxisElement, ChartAxis> {

    // ------------------------------------------------------ factory

    public static ChartAxis chartAxis() {
        return new ChartAxis();
    }

    // ------------------------------------------------------ instance

    ChartAxis() {
        super(ChartType.ChartAxis, Js.uncheckedCast(createHtmlElement("pfj-chart-axis", ChartAxisElement.class)));
    }

    // ------------------------------------------------------ builder

    /** Makes this axis the dependent (y) axis. */
    public ChartAxis dependentAxis() {
        element().setAttribute("dependent-axis", true);
        return this;
    }

    /** Reserves the height of the axis label, so that the label doesn't overlap a legend below the chart. */
    public ChartAxis fixAxisLabelHeight() {
        element().setAttribute("fix-axis-label-height", true);
        return this;
    }

    /** Hides tick labels that would overlap, for example for many categories on a narrow chart. */
    public ChartAxis fixLabelOverlap() {
        element().setAttribute("fix-label-overlap", true);
        return this;
    }

    /** Sets the label of the axis. */
    public ChartAxis label(String label) {
        element().setAttribute("label", label);
        return this;
    }

    /** Shows the grid lines of this axis. */
    public ChartAxis showGrid() {
        element().setAttribute("show-grid", true);
        return this;
    }

    /** Sets the function that formats the ticks of this axis. */
    public ChartAxis tickFormat(Function<Tick, String> tickFormat) {
        element().tickFormat = (tick, index) -> tickFormat.apply(Tick.tick(tick, index));
        return this;
    }

    /** Sets the values of the ticks of a numeric axis. */
    public ChartAxis tickValues(double... values) {
        JsArray<Any> array = new JsArray<>();
        if (values != null) {
            for (double value : values) {
                array.push(Js.asAny(value));
            }
        }
        element().tickValues = array;
        return this;
    }

    /** Sets the values of the ticks of a categorical axis. */
    public ChartAxis tickValues(String... values) {
        JsArray<Any> array = new JsArray<>();
        if (values != null) {
            for (String value : values) {
                array.push(Js.asAny(value));
            }
        }
        element().tickValues = array;
        return this;
    }

    @Override
    public ChartAxis that() {
        return this;
    }
}
