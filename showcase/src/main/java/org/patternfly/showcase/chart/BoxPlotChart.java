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
import org.patternfly.chart.LegendPosition;
import org.patternfly.chart.cartesian.Chart;
import org.patternfly.chart.cartesian.ChartAxis;
import org.patternfly.chart.cartesian.ChartBoxPlot;
import org.patternfly.chart.cartesian.ChartContainer;
import org.patternfly.chart.cartesian.ChartThreshold;
import org.patternfly.showcase.Snippet;
import org.patternfly.showcase.SnippetPage;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.chart.ChartThemeColor.blue;
import static org.patternfly.chart.ChartThemeColor.green;
import static org.patternfly.chart.ChartThemeColor.yellow;
import static org.patternfly.chart.Data.boxPlot;
import static org.patternfly.chart.Data.data;
import static org.patternfly.chart.LegendData.legendData;
import static org.patternfly.chart.LegendOrientation.vertical;
import static org.patternfly.chart.LegendPosition.bottom;
import static org.patternfly.chart.Padding.padding;
import static org.patternfly.chart.Range.x;
import static org.patternfly.chart.Range.y;
import static org.patternfly.chart.cartesian.Chart.chart;
import static org.patternfly.chart.cartesian.ChartAxis.chartAxis;
import static org.patternfly.chart.cartesian.ChartBoxPlot.chartBoxPlot;
import static org.patternfly.chart.cartesian.ChartContainer.chartContainer;
import static org.patternfly.chart.cartesian.ChartContainerType.voronoiCursor;
import static org.patternfly.chart.cartesian.ChartThreshold.chartThreshold;
import static org.patternfly.chart.cartesian.Dimension.x;
import static org.patternfly.chart.cartesian.LabelOrientation.right;
import static org.patternfly.showcase.ApiDoc.Type.chart;
import static org.patternfly.showcase.Code.code;
import static org.patternfly.showcase.Data.charts;
import static org.patternfly.token.Token.chartColorOrange300;

@Route(value = "/charts/box-plot", title = "Box plot")
public class BoxPlotChart extends SnippetPage {

    public BoxPlotChart() {
        super(charts.get("box-plot"));

        startExamples();
        addSnippet(new Snippet("box-plot-right-legend", "Basic with right aligned legend",
                code("box-plot-right-legend"), () ->
                // @code-start:box-plot-right-legend
                div().style("height: 300px; width: 750px;")
                        .add(chart()
                                .ariaTitle("Box plot chart example")
                                .ariaDesc("Average number of pets")
                                .domain(y(0, 12))
                                .domainPadding(x(30, 25))
                                .legendData("Cats")
                                .legendOrientation(vertical)
                                .legendPosition(LegendPosition.right)
                                .height(300)
                                .padding(padding(50, 200, 50, 50))
                                .themeColor(blue)
                                .width(750)
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addBoxPlot(chartBoxPlot()
                                        .data(boxPlot("2015", new double[]{1, 2, 3, 5}, "Cats"),
                                                boxPlot("2016", new double[]{3, 2, 8, 10}, "Cats"),
                                                boxPlot("2017", new double[]{2, 8, 6, 5}, "Cats"),
                                                boxPlot("2018", new double[]{1, 3, 2, 9}, "Cats"))))
                        .element()
                // @code-end:box-plot-right-legend
        ));

        addSnippet(new Snippet("box-plot-labels", "Labels with bottom aligned legend",
                "This demonstrates how to display labels.",
                code("box-plot-labels"), () ->
                // @code-start:box-plot-labels
                div().style("height: 300px; width: 600px;")
                        .add(chart()
                                .ariaTitle("Box plot chart example")
                                .ariaDesc("Average number of pets")
                                .domain(y(0, 12))
                                .domainPadding(x(30, 25))
                                .legendData("Cats")
                                .legendPosition(bottom)
                                .height(300)
                                .padding(padding(50, 50, 75, 50))
                                .themeColor(yellow)
                                .width(600)
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addBoxPlot(chartBoxPlot()
                                        .labelOrientation(right)
                                        .maxLabels()
                                        .minLabels()
                                        .data(boxPlot("2015", new double[]{1, 2, 3, 5}, "Cats"),
                                                boxPlot("2016", new double[]{3, 2, 8, 10}, "Cats"),
                                                boxPlot("2017", new double[]{2, 8, 6, 5}, "Cats"),
                                                boxPlot("2018", new double[]{1, 3, 2, 9}, "Cats"))))
                        .element()
                // @code-end:box-plot-labels
        ));

        addSnippet(new Snippet("box-plot-embedded-legend", "Embedded legend",
                "This demonstrates how to embed a legend within a tooltip. Combining cursor and voronoi containers is "
                        + "required to display tooltips with a vertical cursor.",
                code("box-plot-embedded-legend"), () ->
                // @code-start:box-plot-embedded-legend
                div().style("height: 350px; width: 600px;")
                        .add(chart()
                                .ariaTitle("Embedded legend example chart title")
                                .ariaDesc("Average number of pets - possibly more information to summarize the data in "
                                        + "the chart.")
                                .domain(y(0, 13))
                                .domainPadding(x(30, 25))
                                // the empty entries force extra space in the tooltip for the box plot statistics
                                .legendData(
                                        legendData("Limit", "limit").symbol("threshold")
                                                .symbolFill(chartColorOrange300.var),
                                        legendData("Cats", "cats"),
                                        legendData("", "cats").symbolFill("none"),
                                        legendData("", "cats").symbolFill("none"))
                                .legendPosition(bottom)
                                .height(350)
                                .padding(padding(50, 50, 75, 50))
                                .themeColor(green)
                                .width(600)
                                .addContainer(chartContainer(voronoiCursor)
                                        .labels(data -> data.isBoxPlot()
                                                ? "Min: " + data.min() + ", Max: " + data.max() + "\n"
                                                        + "Median: " + data.median() + "\n"
                                                        + "Q1: " + data.q1() + ", Q3: " + data.q3()
                                                : Double.isNaN(data.y()) ? "no data" : String.valueOf(data.y()))
                                        .legendTooltip()
                                        .cursorDimension(x)
                                        .voronoiDimension(x)
                                        .voronoiPadding(50)
                                        .mouseFollowTooltips())
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addThreshold(chartThreshold()
                                        .name("limit")
                                        .stroke(chartColorOrange300.var)
                                        .data(data("2015", 12, "Limit"), data("2016", 12, "Limit"),
                                                data("2017", 12, "Limit"), data("2018", 12, "Limit")))
                                .addBoxPlot(chartBoxPlot()
                                        .name("cats")
                                        .data(boxPlot("2015", new double[0], "Cats"),
                                                boxPlot("2016", new double[]{3, 2, 8, 10}, "Cats"),
                                                boxPlot("2017", new double[]{2, 8, 6, 5}, "Cats"),
                                                boxPlot("2018", new double[]{1, 3, 2, 9}, "Cats"))))
                        .element()
                // @code-end:box-plot-embedded-legend
        ));

        startApiDocs(ChartBoxPlot.class);
        addApiDoc(Chart.class, chart);
        addApiDoc(ChartAxis.class, chart);
        addApiDoc(ChartBoxPlot.class, chart);
        addApiDoc(ChartThreshold.class, chart);
        addApiDoc(ChartContainer.class, chart);
    }
}
