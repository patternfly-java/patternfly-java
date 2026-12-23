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
import org.patternfly.chart.cartesian.ChartArea;
import org.patternfly.chart.cartesian.ChartAxis;
import org.patternfly.chart.cartesian.ChartContainer;
import org.patternfly.chart.cartesian.ChartGroup;
import org.patternfly.showcase.Snippet;
import org.patternfly.showcase.SnippetPage;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.chart.ChartThemeColor.multiUnordered;
import static org.patternfly.chart.ChartThemeColor.teal;
import static org.patternfly.chart.Data.data;
import static org.patternfly.chart.Domain.y;
import static org.patternfly.chart.LegendData.legendData;
import static org.patternfly.chart.LegendOrientation.vertical;
import static org.patternfly.chart.LegendPosition.bottom;
import static org.patternfly.chart.LegendPosition.bottomLeft;
import static org.patternfly.chart.LegendPosition.right;
import static org.patternfly.chart.Padding.padding;
import static org.patternfly.chart.cartesian.Chart.chart;
import static org.patternfly.chart.cartesian.ChartArea.chartArea;
import static org.patternfly.chart.cartesian.ChartAxis.chartAxis;
import static org.patternfly.chart.cartesian.ChartContainer.chartContainer;
import static org.patternfly.chart.cartesian.ChartContainerType.voronoi;
import static org.patternfly.chart.cartesian.ChartContainerType.voronoiCursor;
import static org.patternfly.chart.cartesian.ChartGroup.chartGroup;
import static org.patternfly.chart.cartesian.Dimension.x;
import static org.patternfly.chart.cartesian.Interpolation.monotoneX;
import static org.patternfly.showcase.ApiDoc.Type.chart;
import static org.patternfly.showcase.Code.code;
import static org.patternfly.showcase.Data.charts;

@Route(value = "/charts/area", title = "Area")
public class AreaChart extends SnippetPage {

    public AreaChart() {
        super(charts.get("area"));

        startExamples();
        addSnippet(new Snippet("area-right-legend", "Basic with right aligned legend",
                code("area-right-legend"), () ->
                // @code-start:area-right-legend
                div().style("height: 200px; width: 800px;")
                        .add(chart()
                                .ariaTitle("Area chart example")
                                .ariaDesc("Average number of pets")
                                .legendData("Cats", "Dogs", "Birds")
                                .legendOrientation(vertical)
                                .legendPosition(right)
                                .height(200)
                                .maxDomain(y(9))
                                .padding(padding(50, 200, 50, 50))
                                .width(800)
                                .addContainer(chartContainer(voronoi)
                                        .labels(data -> data.name() + ": " + data.y())
                                        .constrainToVisibleArea())
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addGroup(chartGroup()
                                        .addArea(chartArea().interpolation(monotoneX)
                                                .data(data("2015", 3, "Cats"), data("2016", 4, "Cats"),
                                                        data("2017", 8, "Cats"), data("2018", 6, "Cats")))
                                        .addArea(chartArea().interpolation(monotoneX)
                                                .data(data("2015", 2, "Dogs"), data("2016", 3, "Dogs"),
                                                        data("2017", 4, "Dogs"), data("2018", 5, "Dogs"),
                                                        data("2019", 6, "Dogs")))
                                        .addArea(chartArea().interpolation(monotoneX)
                                                .data(data("2015", 1, "Birds"), data("2016", 2, "Birds"),
                                                        data("2017", 3, "Birds"), data("2018", 2, "Birds"),
                                                        data("2019", 4, "Birds")))))
                        .element()
                // @code-end:area-right-legend
        ));

        addSnippet(new Snippet("area-bottom-legend", "Teal with bottom aligned legend and axis label",
                "This demonstrates how to combine cursor and voronoi containers to display tooltips along with a cursor.",
                code("area-bottom-legend"), () ->
                // @code-start:area-bottom-legend
                div().style("height: 250px; width: 650px;")
                        .add(chart()
                                .ariaTitle("Area chart example")
                                .ariaDesc("Average number of pets")
                                .legendData(legendData("Cats", "cats"), legendData("Dogs", "dogs"),
                                        legendData("Birds", "birds"))
                                .legendPosition(bottom)
                                .height(250)
                                .maxDomain(y(9))
                                .padding(padding(50, 50, 100, 50))
                                .themeColor(teal)
                                .width(650)
                                .addContainer(chartContainer(voronoiCursor)
                                        .labels(data -> String.valueOf(data.y()))
                                        .legendTooltip()
                                        .cursorDimension(x)
                                        .voronoiDimension(x)
                                        .voronoiPadding(50)
                                        .mouseFollowTooltips())
                                .addAxis(chartAxis().label("Years").fixAxisLabelHeight())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addGroup(chartGroup()
                                        .addArea(chartArea().name("cats").interpolation(monotoneX)
                                                .data(data("2015", 3), data("2016", 4), data("2017", 8),
                                                        data("2018", 6)))
                                        .addArea(chartArea().name("dogs").interpolation(monotoneX)
                                                .data(data("2015", 2), data("2016", 3), data("2017", 4),
                                                        data("2018", 5), data("2019", 6)))
                                        .addArea(chartArea().name("birds").interpolation(monotoneX)
                                                .data(data("2015", 1), data("2016", 2), data("2017", 3),
                                                        data("2018", 2), data("2019", 4)))))
                        .element()
                // @code-end:area-bottom-legend
        ));

        addSnippet(new Snippet("area-multi-color",
                "Multi-color (unordered) with bottom-left aligned legend and responsive container",
                "Without a fixed width, the chart adapts its width to the width of its container.",
                code("area-multi-color"), () ->
                // @code-start:area-multi-color
                div().style("height: 225px;")
                        .add(chart()
                                .ariaTitle("Area chart example")
                                .ariaDesc("Average number of pets")
                                .legendData("Cats", "Dogs", "Birds")
                                .legendPosition(bottomLeft)
                                .height(225)
                                .maxDomain(y(9))
                                .padding(padding(50, 50, 75, 50))
                                .themeColor(multiUnordered)
                                .addContainer(chartContainer(voronoi)
                                        .labels(data -> data.name() + ": " + data.y())
                                        .constrainToVisibleArea())
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addGroup(chartGroup()
                                        .addArea(chartArea().interpolation(monotoneX)
                                                .data(data("2015", 3, "Cats"), data("2016", 4, "Cats"),
                                                        data("2017", 8, "Cats"), data("2018", 6, "Cats")))
                                        .addArea(chartArea().interpolation(monotoneX)
                                                .data(data("2015", 2, "Dogs"), data("2016", 3, "Dogs"),
                                                        data("2017", 4, "Dogs"), data("2018", 5, "Dogs"),
                                                        data("2019", 6, "Dogs")))
                                        .addArea(chartArea().interpolation(monotoneX)
                                                .data(data("2015", 1, "Birds"), data("2016", 2, "Birds"),
                                                        data("2017", 3, "Birds"), data("2018", 2, "Birds"),
                                                        data("2019", 4, "Birds")))))
                        .element()
                // @code-end:area-multi-color
        ));

        startApiDocs(ChartArea.class);
        addApiDoc(ChartArea.class, chart);
        addApiDoc(Chart.class, chart);
        addApiDoc(ChartAxis.class, chart);
        addApiDoc(ChartGroup.class, chart);
        addApiDoc(ChartArea.class, chart);
        addApiDoc(ChartContainer.class, chart);
    }
}
