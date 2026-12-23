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
import org.patternfly.chart.cartesian.Chart;
import org.patternfly.chart.cartesian.ChartAxis;
import org.patternfly.chart.cartesian.ChartContainer;
import org.patternfly.chart.cartesian.ChartGroup;
import org.patternfly.chart.cartesian.ChartScatter;
import org.patternfly.showcase.Snippet;
import org.patternfly.showcase.SnippetPage;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.chart.ChartThemeColor.multiUnordered;
import static org.patternfly.chart.ChartThemeColor.orange;
import static org.patternfly.chart.Data.data;
import static org.patternfly.chart.Domain.y;
import static org.patternfly.chart.LegendPosition.bottomLeft;
import static org.patternfly.chart.Padding.padding;
import static org.patternfly.chart.cartesian.Chart.chart;
import static org.patternfly.chart.cartesian.ChartArea.chartArea;
import static org.patternfly.chart.cartesian.ChartAxis.chartAxis;
import static org.patternfly.chart.cartesian.ChartContainer.chartContainer;
import static org.patternfly.chart.cartesian.ChartContainerType.voronoi;
import static org.patternfly.chart.cartesian.ChartGroup.chartGroup;
import static org.patternfly.chart.cartesian.ChartLine.chartLine;
import static org.patternfly.chart.cartesian.ChartScatter.chartScatter;
import static org.patternfly.chart.cartesian.Interpolation.monotoneX;
import static org.patternfly.showcase.ApiDoc.Type.chart;
import static org.patternfly.showcase.Code.code;
import static org.patternfly.showcase.Data.charts;

@Route(value = "/charts/scatter", title = "Scatter")
public class ScatterChart extends SnippetPage {

    public ScatterChart() {
        super(charts.get("scatter"));

        startExamples();
        addSnippet(new Snippet("scatter-basic", "Basic",
                code("scatter-basic"), () ->
                // @code-start:scatter-basic
                div().style("height: 275px; width: 450px;")
                        .add(chart()
                                .ariaTitle("Scatter chart example")
                                .ariaDesc("Average number of pets")
                                .height(275)
                                .maxDomain(y(8))
                                .minDomain(y(0))
                                .width(450)
                                .addContainer(chartContainer(voronoi)
                                        .labels(data -> data.name() + ": " + data.y())
                                        .constrainToVisibleArea())
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid().tickValues(2, 4, 6))
                                .addGroup(chartGroup()
                                        .addScatter(chartScatter()
                                                .data(data("2015", 1, "Cats"), data("2016", 2, "Cats"),
                                                        data("2017", 5, "Cats"), data("2018", 4, "Cats")))))
                        .element()
                // @code-end:scatter-basic
        ));

        addSnippet(new Snippet("scatter-line", "Line chart",
                "This demonstrates how to add interactive data points to a line chart.",
                code("scatter-line"), () ->
                // @code-start:scatter-line
                div().style("height: 275px;")
                        .add(chart()
                                .ariaTitle("Scatter chart with line example")
                                .ariaDesc("Average number of pets")
                                .legendData("Cats", "Dogs", "Birds", "Mice")
                                .legendPosition(bottomLeft)
                                .height(275)
                                .maxDomain(y(10))
                                .minDomain(y(0))
                                .padding(padding(50, 50, 75, 50))
                                .themeColor(orange)
                                .addContainer(chartContainer(voronoi)
                                        .labels(data -> data.childName().startsWith("line-")
                                                ? data.name() + ": " + data.y()
                                                : null)
                                        .constrainToVisibleArea())
                                .addAxis(chartAxis().tickValues(2, 3, 4))
                                .addAxis(chartAxis().dependentAxis().showGrid().tickValues(2, 5, 8))
                                .addGroup(chartGroup()
                                        .addScatter(chartScatter().name("scatter-0")
                                                .data(data("2015", 1, "Cats"), data("2016", 2, "Cats"),
                                                        data("2017", 5, "Cats"), data("2018", 3, "Cats")))
                                        .addScatter(chartScatter().name("scatter-1")
                                                .data(data("2015", 2, "Dogs"), data("2016", 1, "Dogs"),
                                                        data("2017", 7, "Dogs"), data("2018", 4, "Dogs")))
                                        .addScatter(chartScatter().name("scatter-2")
                                                .data(data("2015", 3, "Birds"), data("2016", 4, "Birds"),
                                                        data("2017", 9, "Birds"), data("2018", 5, "Birds")))
                                        .addScatter(chartScatter().name("scatter-3")
                                                .data(data("2015", 3, "Mice"), data("2016", 3, "Mice"),
                                                        data("2017", 8, "Mice"), data("2018", 7, "Mice"))))
                                .addGroup(chartGroup()
                                        .addLine(chartLine().name("line-0")
                                                .data(data("2015", 1, "Cats"), data("2016", 2, "Cats"),
                                                        data("2017", 5, "Cats"), data("2018", 3, "Cats")))
                                        .addLine(chartLine().name("line-1")
                                                .data(data("2015", 2, "Dogs"), data("2016", 1, "Dogs"),
                                                        data("2017", 7, "Dogs"), data("2018", 4, "Dogs")))
                                        .addLine(chartLine().name("line-2")
                                                .data(data("2015", 3, "Birds"), data("2016", 4, "Birds"),
                                                        data("2017", 9, "Birds"), data("2018", 5, "Birds")))
                                        .addLine(chartLine().name("line-3")
                                                .data(data("2015", 3, "Mice"), data("2016", 3, "Mice"),
                                                        data("2017", 8, "Mice"), data("2018", 7, "Mice")))))
                        .element()
                // @code-end:scatter-line
        ));

        addSnippet(new Snippet("scatter-area", "Area chart",
                "This demonstrates how to add interactive data points to an area chart.",
                code("scatter-area"), () ->
                // @code-start:scatter-area
                div().style("height: 250px;")
                        .add(chart()
                                .ariaTitle("Scatter chart with area example")
                                .ariaDesc("Average number of pets")
                                .legendData("Cats", "Dogs", "Birds")
                                .legendPosition(bottomLeft)
                                .height(225)
                                .maxDomain(y(9))
                                .padding(padding(50, 50, 75, 50))
                                .themeColor(multiUnordered)
                                .addContainer(chartContainer(voronoi)
                                        .labels(data -> data.childName().startsWith("area-")
                                                ? data.name() + ": " + data.y()
                                                : null)
                                        .constrainToVisibleArea())
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addGroup(chartGroup()
                                        .addScatter(chartScatter().name("scatter-0")
                                                .data(data("2015", 3, "Cats"), data("2016", 4, "Cats"),
                                                        data("2017", 8, "Cats"), data("2018", 6, "Cats")))
                                        .addScatter(chartScatter().name("scatter-1")
                                                .data(data("2015", 2, "Dogs"), data("2016", 3, "Dogs"),
                                                        data("2017", 4, "Dogs"), data("2018", 5, "Dogs"),
                                                        data("2019", 6, "Dogs")))
                                        .addScatter(chartScatter().name("scatter-2")
                                                .data(data("2015", 1, "Birds"), data("2016", 2, "Birds"),
                                                        data("2017", 3, "Birds"), data("2018", 2, "Birds"),
                                                        data("2019", 4, "Birds"))))
                                .addGroup(chartGroup()
                                        .addArea(chartArea().name("area-0").interpolation(monotoneX)
                                                .data(data("2015", 3, "Cats"), data("2016", 4, "Cats"),
                                                        data("2017", 8, "Cats"), data("2018", 6, "Cats")))
                                        .addArea(chartArea().name("area-1").interpolation(monotoneX)
                                                .data(data("2015", 2, "Dogs"), data("2016", 3, "Dogs"),
                                                        data("2017", 4, "Dogs"), data("2018", 5, "Dogs"),
                                                        data("2019", 6, "Dogs")))
                                        .addArea(chartArea().name("area-2").interpolation(monotoneX)
                                                .data(data("2015", 1, "Birds"), data("2016", 2, "Birds"),
                                                        data("2017", 3, "Birds"), data("2018", 2, "Birds"),
                                                        data("2019", 4, "Birds")))))
                        .element()
                // @code-end:scatter-area
        ));

        startApiDocs(ChartScatter.class);
        addApiDoc(Chart.class, chart);
        addApiDoc(ChartAxis.class, chart);
        addApiDoc(ChartGroup.class, chart);
        addApiDoc(ChartScatter.class, chart);
        addApiDoc(ChartContainer.class, chart);
    }
}
