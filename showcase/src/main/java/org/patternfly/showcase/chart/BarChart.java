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

import java.util.function.Function;

import org.jboss.elemento.intl.DefaultLocale;
import org.jboss.elemento.router.Route;
import org.patternfly.chart.Data;
import org.patternfly.chart.Range;
import org.patternfly.chart.cartesian.Chart;
import org.patternfly.chart.cartesian.ChartAxis;
import org.patternfly.chart.cartesian.ChartBar;
import org.patternfly.chart.cartesian.ChartContainer;
import org.patternfly.chart.cartesian.ChartGroup;
import org.patternfly.component.timestamp.CustomFormat;
import org.patternfly.component.timestamp.DateTimeFormatOptions.Day;
import org.patternfly.component.timestamp.DateTimeFormatOptions.Hour;
import org.patternfly.component.timestamp.DateTimeFormatOptions.Minute;
import org.patternfly.component.timestamp.DateTimeFormatOptions.Month;
import org.patternfly.component.timestamp.DateTimeFormatOptions.Second;
import org.patternfly.showcase.Snippet;
import org.patternfly.showcase.SnippetPage;

import elemental2.core.JsDate;
import jsinterop.base.Js;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.chart.ChartThemeColor.multiOrdered;
import static org.patternfly.chart.ChartThemeColor.purple;
import static org.patternfly.chart.Data.data;
import static org.patternfly.chart.Data.range;
import static org.patternfly.chart.LegendData.legendData;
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
import static org.patternfly.chart.cartesian.LabelOrientation.top;
import static org.patternfly.chart.cartesian.TextAnchor.start;
import static org.patternfly.showcase.ApiDoc.Type.chart;
import static org.patternfly.showcase.Code.code;
import static org.patternfly.showcase.Data.charts;
import static org.patternfly.token.Token.globalColorStatusDanger100;
import static org.patternfly.token.Token.globalColorStatusInfo100;
import static org.patternfly.token.Token.globalColorStatusWarning100;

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

        addSnippet(new Snippet("bar-alerts-timeline", "Alerts timeline",
                "A Gantt-like chart using y and y0 data properties for alert start/end dates.",
                code("bar-alerts-timeline"), () -> {
            // @code-start:bar-alerts-timeline
            // start = y0, end = y
            String[][][] alerts = {
                    {{"2024-08-06T01:30:00", "2024-08-09T02:30:00", "danger"},
                     {"2024-08-10T05:30:00", "2024-08-10T20:00:00", "danger"},
                     {"2024-08-12T10:00:00", "2024-08-13T10:30:00", "danger"}},
                    {{"2024-08-06T01:30:00", "2024-08-07T02:30:00", "danger"},
                     {"2024-08-07T07:30:00", "2024-08-09T09:30:00", "danger"},
                     {"2024-08-10T05:30:00", "2024-08-10T20:00:00", "warn"},
                     {"2024-08-12T10:00:00", "2024-08-13T10:30:00", "danger"}},
                    {{"2024-08-06T01:30:00", "2024-08-07T02:30:00", "danger"},
                     {"2024-08-08T07:30:00", "2024-08-09T09:30:00", "danger"},
                     {"2024-08-10T05:30:00", "2024-08-10T20:00:00", "info"},
                     {"2024-08-12T10:00:00", "2024-08-13T10:30:00", "warn"}},
                    {{"2024-08-06T01:30:00", "2024-08-08T02:30:00", "info"},
                     {"2024-08-08T07:30:00", "2024-08-09T09:30:00", "info"},
                     {"2024-08-10T05:30:00", "2024-08-11T20:00:00", "warn"},
                     {"2024-08-12T10:00:00", "2024-08-13T10:30:00", "info"}},
                    {{"2024-08-06T01:30:00", "2024-08-07T02:30:00", "warn"},
                     {"2024-08-08T07:30:00", "2024-08-09T09:30:00", "warn"},
                     {"2024-08-09T11:30:00", "2024-08-10T20:00:00", "warn"},
                     {"2024-08-12T10:00:00", "2024-08-13T10:30:00", "warn"}},
                    {{"2024-08-06T01:30:00", "2024-08-08T02:30:00", "warn"},
                     {"2024-08-08T07:30:00", "2024-08-09T09:30:00", "warn"},
                     {"2024-08-10T05:30:00", "2024-08-11T20:00:00", "warn"},
                     {"2024-08-12T10:00:00", "2024-08-13T10:30:00", "warn"}},
                    {{"2024-08-06T01:30:00", "2024-08-07T02:30:00", "warn"},
                     {"2024-08-07T04:30:00", "2024-08-08T05:30:00", "warn"},
                     {"2024-08-08T07:30:00", "2024-08-09T09:30:00", "warn"},
                     {"2024-08-10T05:30:00", "2024-08-10T20:00:00", "warn"},
                     {"2024-08-11T05:30:00", "2024-08-11T20:00:00", "warn"},
                     {"2024-08-12T10:00:00", "2024-08-13T10:30:00", "warn"}},
                    {{"2024-08-06T01:30:00", "2024-08-08T02:30:00", "warn"},
                     {"2024-08-08T07:30:00", "2024-08-09T09:30:00", "warn"},
                     {"2024-08-10T05:30:00", "2024-08-11T20:00:00", "warn"},
                     {"2024-08-12T10:00:00", "2024-08-13T10:30:00", "warn"}}
            };
            String locale = DefaultLocale.get().orElseGet(() -> Js.uncheckedCast(Js.undefined()));
            CustomFormat day = CustomFormat.create().month(Month._short).day(Day.numeric);
            CustomFormat dayTime = CustomFormat.create().month(Month._short).day(Day.numeric)
                    .hour(Hour._2digit).minute(Minute._2digit).second(Second._2digit).hour12(false);
            Function<Data, String> severityColor = data -> "danger".equals(data.name())
                    ? globalColorStatusDanger100.var
                    : "warn".equals(data.name()) ? globalColorStatusWarning100.var : globalColorStatusInfo100.var;

            ChartGroup group = chartGroup().horizontal();
            for (int i = 0; i < alerts.length; i++) {
                Data[] points = new Data[alerts[i].length];
                for (int j = 0; j < alerts[i].length; j++) {
                    String[] alert = alerts[i][j];
                    points[j] = range(alerts.length - i, new JsDate(alert[0]), new JsDate(alert[1]), alert[2]);
                }
                group.addBar(chartBar().fill(severityColor).stroke(severityColor).data(points));
            }
            return div().style("height: 400px; width: 450px;")
                    .add(chart()
                            .ariaTitle("Alerts timeline chart example")
                            .ariaDesc("Alerts by severity over time")
                            .domainPadding(Range.xy(20, 20, 20, 20))
                            .legendData(legendData("Danger").symbolFill(globalColorStatusDanger100.var),
                                    legendData("Info").symbolFill(globalColorStatusInfo100.var),
                                    legendData("Warning").symbolFill(globalColorStatusWarning100.var))
                            .legendPosition(bottomLeft)
                            .height(400)
                            .padding(padding(50, 50, 75, 100))
                            .width(450)
                            .addContainer(chartContainer(voronoi)
                                    .labels(data -> "Severity: " + data.name()
                                            + "\nStart: " + data.y0AsDate().toLocaleString(locale, dayTime)
                                            + "\nEnd: " + data.yAsDate().toLocaleString(locale, dayTime))
                                    .constrainToVisibleArea()
                                    .tooltipCenterOnRange()
                                    .tooltipDy(-5)
                                    .tooltipLabelDx(-68)
                                    .tooltipLabelTextAnchor(start)
                                    .tooltipOrientation(top))
                            .addAxis(chartAxis().dependentAxis().showGrid()
                                    .tickFormat(tick -> tick.asDate().toLocaleString(locale, day))
                                    .tickValues(new JsDate("2024-08-06T00:00:00"), new JsDate("2024-08-08T00:00:00"),
                                            new JsDate("2024-08-10T00:00:00"), new JsDate("2024-08-12T00:00:00")))
                            .addAxis(chartAxis().label("Incidents").hideAxis().labelAngle(0).labelDy(-125))
                            .addGroup(group))
                    .element();
            // @code-end:bar-alerts-timeline
        }));

        startApiDocs(ChartBar.class);
        addApiDoc(Chart.class, chart);
        addApiDoc(ChartAxis.class, chart);
        addApiDoc(ChartGroup.class, chart);
        addApiDoc(ChartBar.class, chart);
        addApiDoc(ChartContainer.class, chart);
    }
}
