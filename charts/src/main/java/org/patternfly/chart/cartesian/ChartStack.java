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
import org.patternfly.chart.ChartElement;
import org.patternfly.chart.ChartType;
import org.patternfly.chart.DomainSupport;

import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * Stacks series like {@link ChartBar} or {@link ChartArea} on top of each other. Add it to a {@link Chart}.
 * <p>
 * {@snippet :
 * import static org.patternfly.chart.Data.data;
 * import static org.patternfly.chart.cartesian.Chart.chart;
 * import static org.patternfly.chart.cartesian.ChartAxis.chartAxis;
 * import static org.patternfly.chart.cartesian.ChartBar.chartBar;
 * import static org.patternfly.chart.cartesian.ChartStack.chartStack;
 *
 * Chart chart = chart()
 *         .ariaTitle("Stack chart example")
 *         .legendData("Cats", "Dogs")
 *         .height(250)
 *         .addAxis(chartAxis())
 *         .addAxis(chartAxis().dependentAxis().showGrid())
 *         .addStack(chartStack()
 *                 .addBar(chartBar().data(data("2015", 1, "Cats"), data("2016", 2, "Cats")))
 *                 .addBar(chartBar().data(data("2015", 2, "Dogs"), data("2016", 1, "Dogs"))));
 *}
 *
 * @see <a href="https://www.patternfly.org/charts/stack-chart">PatternFly stack chart</a>
 */
public class ChartStack extends BaseChart<ChartElement, ChartStack> implements DomainSupport<ChartElement, ChartStack> {

    // ------------------------------------------------------ factory

    public static ChartStack chartStack() {
        return new ChartStack();
    }

    // ------------------------------------------------------ instance

    ChartStack() {
        super(ChartType.ChartStack, Js.uncheckedCast(createHtmlElement("pfj-chart-stack", ChartElement.class)));
    }

    // ------------------------------------------------------ add

    public ChartStack addArea(ChartArea area) {
        return add(area);
    }

    public ChartStack add(ChartArea area) {
        return add(area.element());
    }

    public ChartStack addBar(ChartBar bar) {
        return add(bar);
    }

    public ChartStack add(ChartBar bar) {
        return add(bar.element());
    }

    // ------------------------------------------------------ builder

    /** Draws the stack horizontally, for example horizontal bars. */
    public ChartStack horizontal() {
        element().setAttribute("horizontal", true);
        return this;
    }

    @Override
    public ChartStack that() {
        return this;
    }
}
