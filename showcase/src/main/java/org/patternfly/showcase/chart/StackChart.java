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
package org.patternfly.showcase.chart;

import org.jboss.elemento.router.Route;
import org.patternfly.chart.Data;
import org.patternfly.chart.cartesian.Chart;
import org.patternfly.chart.cartesian.ChartArea;
import org.patternfly.chart.cartesian.ChartAxis;
import org.patternfly.chart.cartesian.ChartBar;
import org.patternfly.chart.cartesian.ChartContainer;
import org.patternfly.chart.cartesian.ChartStack;
import org.patternfly.showcase.Snippet;
import org.patternfly.showcase.SnippetPage;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.chart.ChartThemeColor.multiOrdered;
import static org.patternfly.chart.ChartThemeColor.multiUnordered;
import static org.patternfly.chart.ChartThemeColor.yellow;
import static org.patternfly.chart.Data.data;
import static org.patternfly.chart.Domain.y;
import static org.patternfly.chart.LegendData.legendData;
import static org.patternfly.chart.LegendOrientation.vertical;
import static org.patternfly.chart.LegendPosition.bottom;
import static org.patternfly.chart.LegendPosition.bottomLeft;
import static org.patternfly.chart.LegendPosition.right;
import static org.patternfly.chart.Padding.padding;
import static org.patternfly.chart.Range.x;
import static org.patternfly.chart.cartesian.Chart.chart;
import static org.patternfly.chart.cartesian.ChartArea.chartArea;
import static org.patternfly.chart.cartesian.ChartAxis.chartAxis;
import static org.patternfly.chart.cartesian.ChartBar.chartBar;
import static org.patternfly.chart.cartesian.ChartContainer.chartContainer;
import static org.patternfly.chart.cartesian.ChartContainerType.voronoi;
import static org.patternfly.chart.cartesian.ChartContainerType.voronoiCursor;
import static org.patternfly.chart.cartesian.ChartStack.chartStack;
import static org.patternfly.chart.cartesian.Dimension.x;
import static org.patternfly.chart.cartesian.Interpolation.monotoneX;
import static org.patternfly.showcase.ApiDoc.Type.chart;
import static org.patternfly.showcase.Code.code;
import static org.patternfly.showcase.Data.charts;

@Route(value = "/charts/stack", title = "Stack")
public class StackChart extends SnippetPage {

    public StackChart() {
        super(charts.get("stack"));

        startExamples();
        addSnippet(new Snippet("stack-right-legend", "Basic with right aligned legend",
                code("stack-right-legend"), () ->
                // @code-start:stack-right-legend
                div().style("height: 250px; width: 600px;")
                        .add(chart()
                                .ariaTitle("Stack chart example")
                                .ariaDesc("Average number of pets")
                                .domainPadding(x(30, 25))
                                .legendData("Cats", "Dogs", "Birds", "Mice")
                                .legendOrientation(vertical)
                                .legendPosition(right)
                                .height(250)
                                .padding(padding(50, 200, 50, 50))
                                .width(600)
                                .addContainer(chartContainer(voronoi)
                                        .labels(data -> data.name() + ": " + data.y())
                                        .constrainToVisibleArea())
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addStack(chartStack()
                                        .addBar(chartBar()
                                                .data(data("2015", 1, "Cats"), data("2016", 2, "Cats"),
                                                        data("2017", 5, "Cats"), data("2018", 3, "Cats")))
                                        .addBar(chartBar()
                                                .data(data("2015", 2, "Dogs"), data("2016", 1, "Dogs"),
                                                        data("2017", 7, "Dogs"), data("2018", 4, "Dogs")))
                                        .addBar(chartBar()
                                                .data(data("2015", 4, "Birds"), data("2016", 4, "Birds"),
                                                        data("2017", 9, "Birds"), data("2018", 7, "Birds")))
                                        .addBar(chartBar()
                                                .data(data("2015", 3, "Mice"), data("2016", 3, "Mice"),
                                                        data("2017", 8, "Mice"), data("2018", 5, "Mice")))))
                        .element()
                // @code-end:stack-right-legend
        ));

        addSnippet(new Snippet("stack-bottom-legend", "Horizontal with bottom aligned legend",
                code("stack-bottom-legend"), () ->
                // @code-start:stack-bottom-legend
                div().style("height: 275px; width: 450px;")
                        .add(chart()
                                .ariaTitle("Stack chart example")
                                .ariaDesc("Average number of pets")
                                .domainPadding(x(30, 25))
                                .legendData("Cats", "Dogs", "Birds", "Mice")
                                .legendPosition(bottom)
                                .height(275)
                                .padding(padding(50, 50, 75, 50))
                                .themeColor(yellow)
                                .width(450)
                                .addContainer(chartContainer(voronoi)
                                        .labels(data -> data.name() + ": " + data.y())
                                        .constrainToVisibleArea())
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addStack(chartStack()
                                        .addBar(chartBar()
                                                .data(data("2015", 1, "Cats"), data("2016", 2, "Cats"),
                                                        data("2017", 5, "Cats"), data("2018", 3, "Cats")))
                                        .addBar(chartBar()
                                                .data(data("2015", 2, "Dogs"), data("2016", 1, "Dogs"),
                                                        data("2017", 7, "Dogs"), data("2018", 4, "Dogs")))
                                        .addBar(chartBar()
                                                .data(data("2015", 4, "Birds"), data("2016", 4, "Birds"),
                                                        data("2017", 9, "Birds"), data("2018", 7, "Birds")))
                                        .addBar(chartBar()
                                                .data(data("2015", 3, "Mice"), data("2016", 3, "Mice"),
                                                        data("2017", 8, "Mice"), data("2018", 5, "Mice")))))
                        .element()
                // @code-end:stack-bottom-legend
        ));

        addSnippet(new Snippet("stack-multi-color-ordered", "Multi-color (ordered) horizontal with bottom aligned legend",
                "This demonstrates an alternate way of applying tooltips using data labels.",
                code("stack-multi-color-ordered"), () ->
                // @code-start:stack-multi-color-ordered
                div().style("height: 275px; width: 450px;")
                        .add(chart()
                                .ariaTitle("Stack chart example")
                                .ariaDesc("Average number of pets")
                                .domainPadding(x(30, 25))
                                .legendData("Cats", "Dogs", "Birds", "Mice")
                                .legendPosition(bottomLeft)
                                .height(275)
                                .padding(padding(50, 50, 75, 50))
                                .themeColor(multiOrdered)
                                .width(450)
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addStack(chartStack().horizontal()
                                        .addBar(chartBar()
                                                .labels(data -> data.name() + ": " + data.y())
                                                .tooltip()
                                                .constrainToVisibleArea()
                                                .data(data("2015", 1, "Cats"), data("2016", 2, "Cats"),
                                                        data("2017", 5, "Cats"), data("2018", 3, "Cats")))
                                        .addBar(chartBar()
                                                .labels(data -> data.name() + ": " + data.y())
                                                .tooltip()
                                                .constrainToVisibleArea()
                                                .data(data("2015", 2, "Dogs"), data("2016", 1, "Dogs"),
                                                        data("2017", 7, "Dogs"), data("2018", 4, "Dogs")))
                                        .addBar(chartBar()
                                                .labels(data -> data.name() + ": " + data.y())
                                                .tooltip()
                                                .constrainToVisibleArea()
                                                .data(data("2015", 4, "Birds"), data("2016", 4, "Birds"),
                                                        data("2017", 9, "Birds"), data("2018", 7, "Birds")))
                                        .addBar(chartBar()
                                                .labels(data -> data.name() + ": " + data.y())
                                                .tooltip()
                                                .constrainToVisibleArea()
                                                .data(data("2015", 3, "Mice"), data("2016", 3, "Mice"),
                                                        data("2017", 8, "Mice"), data("2018", 5, "Mice")))))
                        .element()
                // @code-end:stack-multi-color-ordered
        ));

        addSnippet(new Snippet("stack-monthly", "Monthly data with responsive container",
                code("stack-monthly"), () -> {
            // @code-start:stack-monthly
            int days = 31;
            String[] ticks = new String[days / 2];
            Data[] sockets = new Data[days];
            Data[] cores = new Data[days];
            Data[] nodes = new Data[days];
            for (int i = 1; i <= days; i++) {
                String day = "Aug. " + i;
                int value = (int) (Math.random() * 6) + 1;
                sockets[i - 1] = data(day, value, "Sockets");
                cores[i - 1] = data(day, value, "Cores");
                nodes[i - 1] = data(day, value, "Nodes");
                if (i % 2 == 0) {
                    ticks[i / 2 - 1] = day;
                }
            }
            ChartStack stack = chartStack().domainPadding(x(10, 2));
            for (Data[] series : new Data[][]{sockets, cores, nodes}) {
                stack.addBar(chartBar()
                        .labels(d -> d.xAsString() + " " + d.name() + ": " + d.y())
                        .tooltip()
                        .constrainToVisibleArea()
                        .data(series));
            }
            return div().style("height: 225px;")
                    .add(chart()
                            .ariaTitle("Monthly Stack Chart")
                            .ariaDesc("Stack Chart with monthly metric data")
                            .domainPadding(x(30, 25))
                            .legendData("Sockets", "Cores", "Nodes")
                            .legendPosition(bottom)
                            .height(225)
                            .padding(padding(50, 50, 75, 50))
                            .addAxis(chartAxis().tickValues(ticks).fixLabelOverlap())
                            .addAxis(chartAxis().dependentAxis().showGrid())
                            .addStack(stack))
                    .element();
            // @code-end:stack-monthly
        }));

        addSnippet(new Snippet("stack-multi-color-unordered", "Multi-color (unordered) responsive container",
                "This demonstrates monthly data with a bottom aligned legend and responsiveness for mobile.",
                code("stack-multi-color-unordered"), () ->
                // @code-start:stack-multi-color-unordered
                div().style("height: 225px;")
                        .add(chart()
                                .ariaTitle("Stack chart example")
                                .ariaDesc("Average number of pets")
                                .legendData(legendData("Cats", "cats"), legendData("Dogs", "dogs"),
                                        legendData("Birds", "birds"))
                                .legendPosition(bottomLeft)
                                .height(225)
                                .maxDomain(y(30))
                                .padding(padding(50, 50, 75, 50))
                                .themeColor(multiUnordered)
                                .addContainer(chartContainer(voronoiCursor)
                                        .labels(data -> String.valueOf(data.y()))
                                        .legendTooltip()
                                        .cursorDimension(x)
                                        .voronoiDimension(x)
                                        .voronoiPadding(50)
                                        .mouseFollowTooltips())
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addStack(chartStack()
                                        .addArea(chartArea().name("cats").interpolation(monotoneX)
                                                .data(data("Sunday", 6), data("Monday", 2), data("Tuesday", 8),
                                                        data("Wednesday", 15), data("Thursday", 6), data("Friday", 2),
                                                        data("Saturday", 0)))
                                        .addArea(chartArea().name("dogs").interpolation(monotoneX)
                                                .data(data("Sunday", 4), data("Monday", 5), data("Tuesday", 7),
                                                        data("Wednesday", 6), data("Thursday", 10), data("Friday", 3),
                                                        data("Saturday", 5)))
                                        .addArea(chartArea().name("birds").interpolation(monotoneX)
                                                .data(data("Sunday", 8), data("Monday", 18), data("Tuesday", 14),
                                                        data("Wednesday", 8), data("Thursday", 6), data("Friday", 8),
                                                        data("Saturday", 12)))))
                        .element()
                // @code-end:stack-multi-color-unordered
        ));

        startApiDocs(ChartStack.class);
        addApiDoc(Chart.class, chart);
        addApiDoc(ChartAxis.class, chart);
        addApiDoc(ChartStack.class, chart);
        addApiDoc(ChartBar.class, chart);
        addApiDoc(ChartArea.class, chart);
        addApiDoc(ChartContainer.class, chart);
    }
}
