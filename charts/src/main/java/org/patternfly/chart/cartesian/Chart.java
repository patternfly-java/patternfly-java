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

import java.util.function.IntUnaryOperator;

import org.patternfly.chart.AriaSupport;
import org.patternfly.chart.BaseChart;
import org.patternfly.chart.ChartType;
import org.patternfly.chart.DomainSupport;
import org.patternfly.chart.LegendSupport;
import org.patternfly.chart.SizeSupport;
import org.patternfly.chart.ThemeSupport;

import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * An axis-based chart. Add axes, a group of series and optionally a container for interactions like tooltips. Without a
 * fixed width, the chart adapts its width to the width of its container.
 * <p>
 * {@snippet :
 * import static org.patternfly.chart.Data.data;
 * import static org.patternfly.chart.cartesian.Chart.chart;
 * import static org.patternfly.chart.cartesian.ChartArea.chartArea;
 * import static org.patternfly.chart.cartesian.ChartAxis.chartAxis;
 * import static org.patternfly.chart.cartesian.ChartContainer.chartContainer;
 * import static org.patternfly.chart.cartesian.ChartContainerType.voronoi;
 * import static org.patternfly.chart.cartesian.ChartGroup.chartGroup;
 * import static org.patternfly.chart.cartesian.Interpolation.monotoneX;
 *
 * Chart chart = chart()
 *         .ariaTitle("Area chart example")
 *         .legendData("Cats", "Dogs")
 *         .height(200)
 *         .addContainer(chartContainer(voronoi).labels(data -> data.name() + ": " + data.y()))
 *         .addAxis(chartAxis())
 *         .addAxis(chartAxis().dependentAxis().showGrid())
 *         .addGroup(chartGroup()
 *                 .addArea(chartArea().interpolation(monotoneX)
 *                         .data(data("2015", 3, "Cats"), data("2016", 4, "Cats")))
 *                 .addArea(chartArea().interpolation(monotoneX)
 *                         .data(data("2015", 2, "Dogs"), data("2016", 3, "Dogs"))));
 *}
 *
 * @see <a href="https://www.patternfly.org/charts/area-chart">PatternFly area chart</a>
 */
public class Chart extends BaseChart<CartesianChartElement, Chart> implements
        AriaSupport<CartesianChartElement, Chart>,
        DomainSupport<CartesianChartElement, Chart>,
        LegendSupport<CartesianChartElement, Chart>,
        SizeSupport<CartesianChartElement, Chart>,
        ThemeSupport<CartesianChartElement, Chart> {

    // ------------------------------------------------------ factory

    public static Chart chart() {
        return new Chart();
    }

    // ------------------------------------------------------ instance

    Chart() {
        super(ChartType.Chart, Js.uncheckedCast(createHtmlElement("pfj-chart", CartesianChartElement.class)));
    }

    // ------------------------------------------------------ add

    public Chart addAxis(ChartAxis axis) {
        return add(axis);
    }

    public Chart add(ChartAxis axis) {
        return add(axis.element());
    }

    /** Adds a single bar series without a group. */
    public Chart addBar(ChartBar bar) {
        return add(bar);
    }

    public Chart add(ChartBar bar) {
        return add(bar.element());
    }

    public Chart addStack(ChartStack stack) {
        return add(stack);
    }

    public Chart add(ChartStack stack) {
        return add(stack.element());
    }

    /** Adds a threshold line. */
    public Chart addThreshold(ChartThreshold threshold) {
        return add(threshold);
    }

    public Chart add(ChartThreshold threshold) {
        return add(threshold.element());
    }

    public Chart addBoxPlot(ChartBoxPlot boxPlot) {
        return add(boxPlot);
    }

    public Chart add(ChartBoxPlot boxPlot) {
        return add(boxPlot.element());
    }

    /** Sets the container of this chart. A chart has at most one container: an existing container is replaced. */
    public Chart addContainer(ChartContainer container) {
        ChartContainer.replaceContainer(element(), container);
        return this;
    }

    public Chart addGroup(ChartGroup group) {
        return add(group);
    }

    public Chart add(ChartGroup group) {
        return add(group.element());
    }

    // ------------------------------------------------------ builder

    /** Sets the number of legend items per row. */
    public Chart legendItemsPerRow(int items) {
        element().legendItemsPerRow = width -> items;
        return this;
    }

    /**
     * Sets a function that returns the number of legend items per row for the width of the chart in pixels, for example
     * fewer items per row on narrow charts. The chart calls the function again when its width changes.
     */
    public Chart legendItemsPerRow(IntUnaryOperator itemsPerWidth) {
        element().legendItemsPerRow = width -> itemsPerWidth.applyAsInt((int) width);
        return this;
    }

    @Override
    public Chart that() {
        return this;
    }
}
