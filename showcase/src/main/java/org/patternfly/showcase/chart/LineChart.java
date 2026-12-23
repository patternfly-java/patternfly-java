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
import org.patternfly.chart.cartesian.ChartLine;
import org.patternfly.showcase.Snippet;
import org.patternfly.showcase.SnippetPage;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.chart.ChartThemeColor.green;
import static org.patternfly.chart.ChartThemeColor.multiUnordered;
import static org.patternfly.chart.Data.data;
import static org.patternfly.chart.Domain.y;
import static org.patternfly.chart.LegendData.legendData;
import static org.patternfly.chart.LegendOrientation.vertical;
import static org.patternfly.chart.LegendPosition.bottom;
import static org.patternfly.chart.LegendPosition.bottomLeft;
import static org.patternfly.chart.LegendPosition.right;
import static org.patternfly.chart.Padding.padding;
import static org.patternfly.chart.cartesian.Chart.chart;
import static org.patternfly.chart.cartesian.ChartAxis.chartAxis;
import static org.patternfly.chart.cartesian.ChartContainer.chartContainer;
import static org.patternfly.chart.cartesian.ChartContainerType.voronoi;
import static org.patternfly.chart.cartesian.ChartContainerType.voronoiCursor;
import static org.patternfly.chart.cartesian.ChartContainerType.zoom;
import static org.patternfly.chart.cartesian.ChartGroup.chartGroup;
import static org.patternfly.chart.cartesian.ChartLine.chartLine;
import static org.patternfly.chart.cartesian.Dimension.x;
import static org.patternfly.showcase.ApiDoc.Type.chart;
import static org.patternfly.showcase.Code.code;
import static org.patternfly.showcase.Data.charts;

@Route(value = "/charts/line", title = "Line")
public class LineChart extends SnippetPage {

    public LineChart() {
        super(charts.get("line"));

        startExamples();
        addSnippet(new Snippet("line-right-legend", "Basic with right aligned legend",
                code("line-right-legend"), () ->
                // @code-start:line-right-legend
                div().style("height: 250px; width: 600px;")
                        .add(chart()
                                .ariaTitle("Line chart example")
                                .ariaDesc("Average number of pets")
                                .legendData(legendData("Cats"), legendData("Dogs").symbol("dash"), legendData("Birds"),
                                        legendData("Mice"))
                                .legendOrientation(vertical)
                                .legendPosition(right)
                                .height(250)
                                .maxDomain(y(10))
                                .minDomain(y(0))
                                .padding(padding(50, 200, 50, 50))
                                .width(600)
                                .addContainer(chartContainer(voronoi)
                                        .labels(data -> data.name() + ": " + data.y())
                                        .constrainToVisibleArea())
                                .addAxis(chartAxis().tickValues(2, 3, 4))
                                .addAxis(chartAxis().dependentAxis().showGrid().tickValues(2, 5, 8))
                                .addGroup(chartGroup()
                                        .addLine(chartLine()
                                                .data(data("2015", 1, "Cats"), data("2016", 2, "Cats"),
                                                        data("2017", 5, "Cats"), data("2018", 3, "Cats")))
                                        .addLine(chartLine().strokeDasharray("3,3")
                                                .data(data("2015", 2, "Dogs"), data("2016", 1, "Dogs"),
                                                        data("2017", 7, "Dogs"), data("2018", 4, "Dogs")))
                                        .addLine(chartLine()
                                                .data(data("2015", 3, "Birds"), data("2016", 4, "Birds"),
                                                        data("2017", 9, "Birds"), data("2018", 5, "Birds")))
                                        .addLine(chartLine()
                                                .data(data("2015", 3, "Mice"), data("2016", 3, "Mice"),
                                                        data("2017", 8, "Mice"), data("2018", 7, "Mice")))))
                        .element()
                // @code-end:line-right-legend
        ));

        addSnippet(new Snippet("line-bottom-legend", "Green with bottom aligned legend",
                "This demonstrates how to combine cursor and voronoi containers to display tooltips along with a cursor.",
                code("line-bottom-legend"), () ->
                // @code-start:line-bottom-legend
                div().style("height: 275px; width: 450px;")
                        .add(chart()
                                .ariaTitle("Line chart example")
                                .ariaDesc("Average number of pets")
                                .legendData(legendData("Cats", "cats"), legendData("Dogs", "dogs").symbol("dash"),
                                        legendData("Birds", "birds"), legendData("Mice", "mice"))
                                .legendPosition(bottom)
                                .height(275)
                                .maxDomain(y(10))
                                .minDomain(y(0))
                                .padding(padding(50, 50, 75, 50))
                                .themeColor(green)
                                .width(450)
                                .addContainer(chartContainer(voronoiCursor)
                                        .labels(data -> String.valueOf(data.y()))
                                        .legendTooltip()
                                        .cursorDimension(x)
                                        .voronoiDimension(x)
                                        .voronoiPadding(50)
                                        .mouseFollowTooltips())
                                .addAxis(chartAxis().tickValues(2, 3, 4))
                                .addAxis(chartAxis().dependentAxis().showGrid().tickValues(2, 5, 8))
                                .addGroup(chartGroup()
                                        .addLine(chartLine().name("cats")
                                                .data(data("2015", 1), data("2016", 2), data("2017", 5), data("2018", 3)))
                                        .addLine(chartLine().name("dogs").strokeDasharray("3,3")
                                                .data(data("2015", 2), data("2016", 1), data("2017", 7), data("2018", 4)))
                                        .addLine(chartLine().name("birds")
                                                .data(data("2015", 3), data("2016", 4), data("2017", 9), data("2018", 5)))
                                        .addLine(chartLine().name("mice")
                                                .data(data("2015", 3), data("2016", 3), data("2017", 8), data("2018", 7)))))
                        .element()
                // @code-end:line-bottom-legend
        ));

        addSnippet(new Snippet("line-multi-color", "Multi-color (unordered) with responsive container",
                "This demonstrates zoom for the x-axis only. Without a fixed width, the chart adapts its width to the width of "
                        + "its container.",
                code("line-multi-color"), () ->
                // @code-start:line-multi-color
                div().style("height: 275px;")
                        .add(chart()
                                .ariaTitle("Line chart example")
                                .ariaDesc("Average number of pets")
                                .legendData(legendData("Cats"), legendData("Dogs").symbol("dash"), legendData("Birds"),
                                        legendData("Mice"))
                                .legendPosition(bottomLeft)
                                .height(275)
                                .maxDomain(y(10))
                                .minDomain(y(0))
                                .padding(padding(50, 50, 75, 50))
                                .themeColor(multiUnordered)
                                .addContainer(chartContainer(zoom).zoomDimension(x))
                                .addAxis(chartAxis().tickValues(2, 3, 4))
                                .addAxis(chartAxis().dependentAxis().showGrid().tickValues(2, 5, 8))
                                .addGroup(chartGroup()
                                        .addLine(chartLine()
                                                .data(data("2015", 1, "Cats"), data("2016", 2, "Cats"),
                                                        data("2017", 5, "Cats"), data("2018", 3, "Cats")))
                                        .addLine(chartLine().strokeDasharray("3,3")
                                                .data(data("2015", 2, "Dogs"), data("2016", 1, "Dogs"),
                                                        data("2017", 7, "Dogs"), data("2018", 4, "Dogs")))
                                        .addLine(chartLine()
                                                .data(data("2015", 3, "Birds"), data("2016", 4, "Birds"),
                                                        data("2017", 9, "Birds"), data("2018", 5, "Birds")))
                                        .addLine(chartLine()
                                                .data(data("2015", 3, "Mice"), data("2016", 3, "Mice"),
                                                        data("2017", 8, "Mice"), data("2018", 7, "Mice")))))
                        .element()
                // @code-end:line-multi-color
        ));

        startApiDocs(ChartLine.class);
        addApiDoc(Chart.class, chart);
        addApiDoc(ChartAxis.class, chart);
        addApiDoc(ChartGroup.class, chart);
        addApiDoc(ChartLine.class, chart);
        addApiDoc(ChartContainer.class, chart);
    }
}
