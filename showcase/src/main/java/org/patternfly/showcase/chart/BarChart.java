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
import org.patternfly.chart.cartesian.ChartBar;
import org.patternfly.chart.cartesian.ChartContainer;
import org.patternfly.chart.cartesian.ChartGroup;
import org.patternfly.showcase.Snippet;
import org.patternfly.showcase.SnippetPage;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.chart.ChartThemeColor.multiOrdered;
import static org.patternfly.chart.ChartThemeColor.purple;
import static org.patternfly.chart.Data.data;
import static org.patternfly.chart.LegendOrientation.vertical;
import static org.patternfly.chart.LegendPosition.bottom;
import static org.patternfly.chart.LegendPosition.bottomLeft;
import static org.patternfly.chart.LegendPosition.right;
import static org.patternfly.chart.Padding.padding;
import static org.patternfly.chart.Range.x;
import static org.patternfly.chart.Range.y;
import static org.patternfly.chart.cartesian.Chart.chart;
import static org.patternfly.chart.cartesian.ChartAxis.chartAxis;
import static org.patternfly.chart.cartesian.ChartBar.chartBar;
import static org.patternfly.chart.cartesian.ChartContainer.chartContainer;
import static org.patternfly.chart.cartesian.ChartContainerType.voronoi;
import static org.patternfly.chart.cartesian.ChartContainerType.zoom;
import static org.patternfly.chart.cartesian.ChartGroup.chartGroup;
import static org.patternfly.showcase.ApiDoc.Type.chart;
import static org.patternfly.showcase.Code.code;
import static org.patternfly.showcase.Data.charts;

@Route(value = "/charts/bar", title = "Bar")
public class BarChart extends SnippetPage {

    public BarChart() {
        super(charts.get("bar"));

        startExamples();
        addSnippet(new Snippet("bar-right-legend", "Basic with right aligned legend",
                code("bar-right-legend"), () ->
                // @code-start:bar-right-legend
                div().style("height: 250px; width: 600px;")
                        .add(chart()
                                .ariaTitle("Bar chart example")
                                .ariaDesc("Average number of pets")
                                .domain(y(0, 9))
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
                                .addGroup(chartGroup().offset(11)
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
                // @code-end:bar-right-legend
        ));

        addSnippet(new Snippet("bar-bottom-legend", "Purple with bottom aligned legend",
                "The bars show their own tooltips, so this chart doesn't need a container.",
                code("bar-bottom-legend"), () ->
                // @code-start:bar-bottom-legend
                div().style("height: 275px; width: 450px;")
                        .add(chart()
                                .ariaTitle("Bar chart example")
                                .ariaDesc("Average number of pets")
                                .domainPadding(x(30, 25))
                                .legendData("Cats", "Dogs", "Birds", "Mice")
                                .legendPosition(bottom)
                                .height(275)
                                .padding(padding(50, 50, 75, 50))
                                .themeColor(purple)
                                .width(450)
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addGroup(chartGroup().offset(11)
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
                // @code-end:bar-bottom-legend
        ));

        addSnippet(new Snippet("bar-multi-color", "Multi-color (ordered) with bottom-left aligned legend",
                "This demonstrates horizontal bars and zoom.",
                code("bar-multi-color"), () ->
                // @code-start:bar-multi-color
                div().style("height: 400px; width: 450px;")
                        .add(chart()
                                .ariaTitle("Bar chart example")
                                .ariaDesc("Average number of pets")
                                .domainPadding(x(30, 25))
                                .legendData("Cats", "Dogs", "Birds", "Mice")
                                .legendPosition(bottomLeft)
                                .height(400)
                                .padding(padding(50, 100, 75, 50))
                                .themeColor(multiOrdered)
                                .width(450)
                                .addContainer(chartContainer(zoom))
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addGroup(chartGroup().offset(11).horizontal()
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
                // @code-end:bar-multi-color
        ));

        addSnippet(new Snippet("bar-single", "Single with right aligned legend",
                code("bar-single"), () ->
                // @code-start:bar-single
                div().style("height: 250px; width: 600px;")
                        .add(chart()
                                .ariaTitle("Bar chart example")
                                .ariaDesc("Average number of pets")
                                .domain(y(0, 9))
                                .domainPadding(x(30, 25))
                                .legendData("Cats")
                                .legendOrientation(vertical)
                                .legendPosition(right)
                                .height(250)
                                .padding(padding(50, 200, 50, 50))
                                .width(600)
                                .addContainer(chartContainer(voronoi)
                                        .labels(data -> data.name() + ": " + data.y())
                                        .constrainToVisibleArea())
                                .addBar(chartBar()
                                        .data(data("2015", 1, "Cats"), data("2016", 2, "Cats"),
                                                data("2017", 5, "Cats"), data("2018", 3, "Cats"))))
                        .element()
                // @code-end:bar-single
        ));

        startApiDocs(ChartBar.class);
        addApiDoc(Chart.class, chart);
        addApiDoc(ChartAxis.class, chart);
        addApiDoc(ChartGroup.class, chart);
        addApiDoc(ChartBar.class, chart);
        addApiDoc(ChartContainer.class, chart);
    }
}
