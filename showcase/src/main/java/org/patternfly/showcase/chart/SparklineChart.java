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
import org.patternfly.chart.cartesian.ChartArea;
import org.patternfly.chart.cartesian.ChartContainer;
import org.patternfly.chart.cartesian.ChartGroup;
import org.patternfly.chart.cartesian.ChartLabel;
import org.patternfly.showcase.Snippet;
import org.patternfly.showcase.SnippetPage;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.chart.ChartThemeColor.green;
import static org.patternfly.chart.Data.data;
import static org.patternfly.chart.Domain.y;
import static org.patternfly.chart.Padding.padding;
import static org.patternfly.chart.cartesian.ChartArea.chartArea;
import static org.patternfly.chart.cartesian.ChartContainer.chartContainer;
import static org.patternfly.chart.cartesian.ChartContainerType.voronoi;
import static org.patternfly.chart.cartesian.ChartGroup.chartGroup;
import static org.patternfly.chart.cartesian.ChartLabel.chartLabel;
import static org.patternfly.showcase.ApiDoc.Type.chart;
import static org.patternfly.showcase.Code.code;
import static org.patternfly.showcase.Data.charts;

@Route(value = "/charts/sparkline", title = "Sparkline")
public class SparklineChart extends SnippetPage {

    public SparklineChart() {
        super(charts.get("sparkline"));

        startExamples();
        addSnippet(new Snippet("sparkline-basic", "Basic",
                code("sparkline-basic"), () ->
                // @code-start:sparkline-basic
                div().style("margin-left: 50px; margin-top: 50px; height: 135px;")
                        .add(div().style("height: 100px; width: 400px;")
                                .add(chartGroup()
                                        .ariaTitle("Sparkline chart example")
                                        .ariaDesc("Average number of pets")
                                        .maxDomain(y(9))
                                        .padding(padding(0))
                                        .height(100)
                                        .width(400)
                                        .addContainer(chartContainer(voronoi)
                                                .labels(data -> data.name() + ": " + data.y())
                                                .constrainToVisibleArea())
                                        .addArea(chartArea()
                                                .data(data("2015", 3, "Cats"), data("2016", 4, "Cats"),
                                                        data("2017", 8, "Cats"), data("2018", 6, "Cats")))))
                        .add(chartContainer()
                                .title("CPU utilization")
                                .addLabel(chartLabel("CPU utilization").dy(15)))
                        .element()
                // @code-end:sparkline-basic
        ));

        addSnippet(new Snippet("sparkline-green", "Green",
                "This demonstrates an alternate way of applying tooltips using CSS overflow.",
                code("sparkline-green"), () ->
                // @code-start:sparkline-green
                div().style("margin-left: 50px; margin-top: 50px; height: 135px;")
                        .add(div().style("height: 100px; width: 400px;")
                                .add(chartGroup()
                                        .ariaTitle("Sparkline chart example")
                                        .ariaDesc("Average number of pets")
                                        .maxDomain(y(9))
                                        .padding(padding(0))
                                        .themeColor(green)
                                        .height(100)
                                        .width(400)
                                        .style("--pfj-chart-svg-overflow: visible")
                                        .addContainer(chartContainer(voronoi)
                                                .labels(data -> data.name() + ": " + data.y()))
                                        .addArea(chartArea()
                                                .data(data("2015", 3, "Cats"), data("2016", 4, "Cats"),
                                                        data("2017", 8, "Cats"), data("2018", 6, "Cats")))))
                        .add(chartContainer()
                                .title("CPU utilization")
                                .addLabel(chartLabel("CPU utilization").dy(15)))
                        .element()
                // @code-end:sparkline-green
        ));

        startApiDocs(ChartGroup.class);
        addApiDoc(ChartGroup.class, chart);
        addApiDoc(ChartArea.class, chart);
        addApiDoc(ChartContainer.class, chart);
        addApiDoc(ChartLabel.class, chart);
    }
}
