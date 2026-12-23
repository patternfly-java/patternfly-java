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

import org.patternfly.chart.AriaSupport;
import org.patternfly.chart.BaseChart;
import org.patternfly.chart.ChartElement;
import org.patternfly.chart.ChartType;
import org.patternfly.chart.DomainSupport;
import org.patternfly.chart.SizeSupport;
import org.patternfly.chart.ThemeSupport;

import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * Groups series like {@link ChartArea}, {@link ChartBar}, {@link ChartLine} or {@link ChartScatter} so that they share
 * the same domain and theme. Use a group on its own for charts without axes, for example a sparkline:
 * <p>
 * {@snippet :
 * import static org.patternfly.chart.Data.data;
 * import static org.patternfly.chart.Domain.y;
 * import static org.patternfly.chart.Padding.padding;
 * import static org.patternfly.chart.cartesian.ChartArea.chartArea;
 * import static org.patternfly.chart.cartesian.ChartContainer.chartContainer;
 * import static org.patternfly.chart.cartesian.ChartContainerType.voronoi;
 * import static org.patternfly.chart.cartesian.ChartGroup.chartGroup;
 *
 * ChartGroup sparkline = chartGroup()
 *         .ariaTitle("Sparkline chart example")
 *         .ariaDesc("Average number of pets")
 *         .maxDomain(y(9))
 *         .padding(padding(0))
 *         .height(100)
 *         .width(400)
 *         .addContainer(chartContainer(voronoi)
 *                 .labels(data -> data.name() + ": " + data.y())
 *                 .constrainToVisibleArea())
 *         .addArea(chartArea()
 *                 .data(data("2015", 3, "Cats"), data("2016", 4, "Cats"), data("2017", 8, "Cats")));
 *}
 *
 * @see <a href="https://www.patternfly.org/charts/sparkline-chart">PatternFly sparkline chart</a>
 */
public class ChartGroup extends BaseChart<ChartElement, ChartGroup> implements
        AriaSupport<ChartElement, ChartGroup>,
        DomainSupport<ChartElement, ChartGroup>,
        SizeSupport<ChartElement, ChartGroup>,
        ThemeSupport<ChartElement, ChartGroup> {

    // ------------------------------------------------------ factory

    public static ChartGroup chartGroup() {
        return new ChartGroup();
    }

    // ------------------------------------------------------ instance

    ChartGroup() {
        super(ChartType.ChartGroup, Js.uncheckedCast(createHtmlElement("pfj-chart-group", ChartElement.class)));
    }

    // ------------------------------------------------------ add

    public ChartGroup addArea(ChartArea area) {
        return add(area);
    }

    public ChartGroup add(ChartArea area) {
        return add(area.element());
    }

    public ChartGroup addBar(ChartBar bar) {
        return add(bar);
    }

    public ChartGroup add(ChartBar bar) {
        return add(bar.element());
    }

    public ChartGroup addLine(ChartLine line) {
        return add(line);
    }

    public ChartGroup add(ChartLine line) {
        return add(line.element());
    }

    public ChartGroup addScatter(ChartScatter scatter) {
        return add(scatter);
    }

    public ChartGroup add(ChartScatter scatter) {
        return add(scatter.element());
    }

    /** Sets the container of this group. A group has at most one container: an existing container is replaced. */
    public ChartGroup addContainer(ChartContainer container) {
        ChartContainer.replaceContainer(element(), container);
        return this;
    }

    // ------------------------------------------------------ builder

    /** Draws the series horizontally, for example horizontal bars. */
    public ChartGroup horizontal() {
        element().setAttribute("horizontal", true);
        return this;
    }

    /** Sets the offset in pixels between the series of the group, for example to show bars side by side. */
    public ChartGroup offset(double offset) {
        element().setAttribute("offset", offset);
        return this;
    }

    @Override
    public ChartGroup that() {
        return this;
    }
}
