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
import org.patternfly.chart.cartesian.ChartThreshold;
import org.patternfly.showcase.Snippet;
import org.patternfly.showcase.SnippetPage;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.chart.ChartThemeColor.multiUnordered;
import static org.patternfly.chart.Data.data;
import static org.patternfly.chart.Domain.y;
import static org.patternfly.chart.LegendData.legendData;
import static org.patternfly.chart.LegendPosition.bottomLeft;
import static org.patternfly.chart.Padding.padding;
import static org.patternfly.chart.cartesian.Chart.chart;
import static org.patternfly.chart.cartesian.ChartArea.chartArea;
import static org.patternfly.chart.cartesian.ChartAxis.chartAxis;
import static org.patternfly.chart.cartesian.ChartContainer.chartContainer;
import static org.patternfly.chart.cartesian.ChartContainerType.voronoi;
import static org.patternfly.chart.cartesian.ChartGroup.chartGroup;
import static org.patternfly.chart.cartesian.ChartThreshold.chartThreshold;
import static org.patternfly.chart.cartesian.Interpolation.monotoneX;
import static org.patternfly.showcase.ApiDoc.Type.chart;
import static org.patternfly.showcase.Code.code;
import static org.patternfly.showcase.Data.charts;
import static org.patternfly.token.Token.chartColorBlue300;
import static org.patternfly.token.Token.chartColorOrange300;

@Route(value = "/charts/threshold", title = "Threshold")
public class ThresholdChart extends SnippetPage {

    public ThresholdChart() {
        super(charts.get("threshold"));

        startExamples();
        addSnippet(new Snippet("threshold-multi-color", "Multi-color (unordered) with responsive container",
                code("threshold-multi-color"), () ->
                // @code-start:threshold-multi-color
                div().style("height: 250px;")
                        .add(chart()
                                .ariaTitle("Threshold chart example")
                                .ariaDesc("Average number of pets")
                                .legendData(legendData("Cats"), legendData("Birds"),
                                        legendData("Cats Threshold").symbol("threshold").symbolFill(chartColorBlue300.var),
                                        legendData("Birds Threshold").symbol("threshold").symbolFill(chartColorOrange300.var))
                                .legendItemsPerRow(width -> width > 650 ? 4 : 2)
                                .legendPosition(bottomLeft)
                                .height(250)
                                .maxDomain(y(9))
                                .padding(padding(50, 50, 100, 50))
                                .themeColor(multiUnordered)
                                .addContainer(chartContainer(voronoi)
                                        .labels(data -> data.name() + ": " + data.y())
                                        .constrainToVisibleArea())
                                .addAxis(chartAxis())
                                .addAxis(chartAxis().dependentAxis().showGrid())
                                .addGroup(chartGroup()
                                        .addArea(chartArea().interpolation(monotoneX)
                                                .data(data(1, 3, "Cats"), data(2, 4, "Cats"), data(3, 8, "Cats"),
                                                        data(4, 6, "Cats")))
                                        .addArea(chartArea().interpolation(monotoneX)
                                                .data(data(1, 2, "Birds"), data(2, 3, "Birds"), data(3, 4, "Birds"),
                                                        data(4, 5, "Birds"), data(5, 6, "Birds"))))
                                .addThreshold(chartThreshold()
                                        .stroke(chartColorBlue300.var)
                                        .data(data(0, 4, "Cats Threshold"), data(3, 4, "Cats Threshold"),
                                                data(3, 6, "Cats Threshold"), data(5, 6, "Cats Threshold")))
                                .addThreshold(chartThreshold()
                                        .stroke(chartColorOrange300.var)
                                        .data(data(0, 2, "Birds Threshold"), data(2, 2, "Birds Threshold"),
                                                data(2, 3, "Birds Threshold"), data(5, 3, "Birds Threshold"))))
                        .element()
                // @code-end:threshold-multi-color
        ));

        startApiDocs(ChartThreshold.class);
        addApiDoc(Chart.class, chart);
        addApiDoc(ChartAxis.class, chart);
        addApiDoc(ChartGroup.class, chart);
        addApiDoc(ChartArea.class, chart);
        addApiDoc(ChartThreshold.class, chart);
        addApiDoc(ChartContainer.class, chart);
    }
}
