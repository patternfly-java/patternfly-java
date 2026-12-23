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
import org.patternfly.chart.ConstrainToVisibleAreaSupport;
import org.patternfly.chart.Data;
import org.patternfly.chart.LabelsSupport;

import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * A bar series. Add it to a {@link ChartGroup} for several series side by side, or directly to a {@link Chart} for a
 * single series. Each bar is its own shape, so bars can show tooltips without a {@link ChartContainer}: set
 * {@link #labels(Function) labels} and {@link #tooltip()}.
 *
 * @see <a href="https://www.patternfly.org/charts/bar-chart">PatternFly bar chart</a>
 */
public class ChartBar extends BaseChart<ChartBarElement, ChartBar> implements
        ConstrainToVisibleAreaSupport<ChartBarElement, ChartBar>,
        LabelsSupport<ChartBarElement, ChartBar, Data>,
        SeriesSupport<ChartBarElement, ChartBar> {

    // ------------------------------------------------------ factory

    public static ChartBar chartBar() {
        return new ChartBar();
    }

    // ------------------------------------------------------ instance

    ChartBar() {
        super(ChartType.ChartBar, Js.uncheckedCast(createHtmlElement("pfj-chart-bar", ChartBarElement.class)));
    }

    // ------------------------------------------------------ builder

    /** Sets a function that returns the fill color of the bar of a data point, for example a color per severity. */
    public ChartBar fill(Function<Data, String> fill) {
        element().fill = datum -> fill.apply(Js.cast(datum));
        return this;
    }

    /** Sets a function that returns the stroke color of the bar of a data point, for example a color per severity. */
    public ChartBar stroke(Function<Data, String> stroke) {
        element().stroke = datum -> stroke.apply(Js.cast(datum));
        return this;
    }

    /**
     * Shows the labels as tooltips when the mouse hovers a bar. Use {@link #constrainToVisibleArea()} to keep the tooltips
     * inside the chart.
     */
    public ChartBar tooltip() {
        element().setAttribute("tooltip", true);
        return this;
    }

    @Override
    public ChartBar that() {
        return this;
    }
}
