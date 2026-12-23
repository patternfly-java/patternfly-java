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
import org.patternfly.chart.bullet.ChartBullet;
import org.patternfly.showcase.Snippet;
import org.patternfly.showcase.SnippetPage;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.chart.ChartThemeColor.green;
import static org.patternfly.chart.ChartThemeColor.yellow;
import static org.patternfly.chart.Domain.y;
import static org.patternfly.chart.LegendOrientation.vertical;
import static org.patternfly.chart.LegendPosition.bottomLeft;
import static org.patternfly.chart.LegendPosition.right;
import static org.patternfly.chart.Padding.padding;
import static org.patternfly.chart.bullet.BulletData.bulletData;
import static org.patternfly.chart.bullet.ChartBullet.chartBullet;
import static org.patternfly.chart.bullet.TitlePosition.topLeft;
import static org.patternfly.chart.cartesian.ChartAxis.chartAxis;
import static org.patternfly.chart.cartesian.ChartContainer.chartContainer;
import static org.patternfly.showcase.ApiDoc.Type.chart;
import static org.patternfly.showcase.Code.code;
import static org.patternfly.showcase.Data.charts;

@Route(value = "/charts/bullet", title = "Bullet")
public class BulletChart extends SnippetPage {

    public BulletChart() {
        super(charts.get("bullet"));

        startExamples();
        addSnippet(new Snippet("bullet-basic", "Basic",
                code("bullet-basic"), () ->
                // @code-start:bullet-basic
                div().style("height: 150px; width: 600px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .comparativeWarningMeasureData(bulletData("Warning", 88))
                                .primarySegmentedMeasureData(bulletData("Measure", 60))
                                .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
                                .constrainToVisibleArea()
                                .labels(data -> data.name() + ": " + data.y())
                                .maxDomain(y(100))
                                .height(150)
                                .width(600))
                        .element()
                // @code-end:bullet-basic
        ));

        addSnippet(new Snippet("bullet-spm", "Segmented primary measure",
                code("bullet-spm"), () ->
                // @code-start:bullet-spm
                div().style("height: 200px; width: 600px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .title("Text label")
                                .subTitle("Measure details")
                                .comparativeWarningMeasureData(bulletData("Warning", 88))
                                .comparativeWarningMeasureLegendData("Warning")
                                .primarySegmentedMeasureData(bulletData("Measure", 25), bulletData("Measure", 60))
                                .primarySegmentedMeasureLegendData("Measure 1", "Measure 2")
                                .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
                                .qualitativeRangeLegendData("Range 1", "Range 2")
                                .constrainToVisibleArea()
                                .labels(data -> data.name() + ": " + data.y())
                                .maxDomain(y(100))
                                .padding(padding(50, 50, 50, 150))
                                .height(200)
                                .width(600))
                        .element()
                // @code-end:bullet-spm
        ));

        addSnippet(new Snippet("bullet-responsive-legend", "Responsive container with bottom aligned legend",
                code("bullet-responsive-legend"), () ->
                // @code-start:bullet-responsive-legend
                div()
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .title("Text label")
                                .subTitle("Measure details")
                                .comparativeWarningMeasureData(bulletData("Warning", 88))
                                .comparativeWarningMeasureLegendData("Warning")
                                .primarySegmentedMeasureData(bulletData("Measure", 25), bulletData("Measure", 60))
                                .primarySegmentedMeasureLegendData("Measure 1", "Measure 2")
                                .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
                                .qualitativeRangeLegendData("Range 1", "Range 2")
                                .constrainToVisibleArea()
                                .labels(data -> data.name() + ": " + data.y())
                                .legendAllowWrap()
                                .legendPosition(bottomLeft)
                                .maxDomain(y(100))
                                .padding(padding(100, 50, 50, 50))
                                .titlePosition(topLeft)
                                .height(200))
                        .element()
                // @code-end:bullet-responsive-legend
        ));

        addSnippet(new Snippet("bullet-primary-dot", "Primary measure dot",
                code("bullet-primary-dot"), () ->
                // @code-start:bullet-primary-dot
                div().style("height: 200px; width: 600px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .title("Text label")
                                .subTitle("Measure details")
                                .comparativeWarningMeasureData(bulletData("Warning", 88))
                                .comparativeWarningMeasureLegendData("Warning")
                                .primaryDotMeasureData(bulletData("Measure", 25), bulletData("Measure", 60))
                                .primaryDotMeasureLegendData("Measure 1", "Measure 2")
                                .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
                                .qualitativeRangeLegendData("Range 1", "Range 2")
                                .constrainToVisibleArea()
                                .labels(data -> data.name() + ": " + data.y())
                                .maxDomain(y(100))
                                .padding(padding(50, 50, 50, 150))
                                .height(200)
                                .width(600))
                        .element()
                // @code-end:bullet-primary-dot
        ));

        addSnippet(new Snippet("bullet-error-custom-ticks", "Error measure and custom axis ticks",
                code("bullet-error-custom-ticks"), () ->
                // @code-start:bullet-error-custom-ticks
                div().style("height: 200px; width: 600px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .title("Text label")
                                .subTitle("Measure details")
                                .addAxis(chartAxis().tickValues(0, 75, 150))
                                .comparativeErrorMeasureData(bulletData("Error", 120))
                                .comparativeErrorMeasureLegendData("Error")
                                .comparativeWarningMeasureData(bulletData("Warning", 80))
                                .comparativeWarningMeasureLegendData("Warning")
                                .primarySegmentedMeasureData(bulletData("Measure", 25), bulletData("Measure", 75))
                                .primarySegmentedMeasureLegendData("Measure 1", "Measure 2")
                                .qualitativeRangeData(bulletData("Range", 65), bulletData("Range", 100),
                                        bulletData("Range", 150))
                                .qualitativeRangeLegendData("Range 1", "Range 2")
                                .constrainToVisibleArea()
                                .labels(data -> data.name() + ": " + data.y())
                                .legendItemsPerRow(3)
                                .padding(padding(50, 50, 50, 150))
                                .themeColor(green)
                                .height(200)
                                .width(600))
                        .element()
                // @code-end:bullet-error-custom-ticks
        ));

        addSnippet(new Snippet("bullet-outside-range", "Primary measure outside range",
                code("bullet-outside-range"), () ->
                // @code-start:bullet-outside-range
                div().style("height: 200px; width: 600px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .title("Text label")
                                .subTitle("Measure details")
                                .comparativeWarningMeasureData(bulletData("Warning", 80))
                                .comparativeWarningMeasureLegendData("Warning")
                                .primarySegmentedMeasureData(bulletData("Measure", 75), bulletData("Measure", 135))
                                .primarySegmentedMeasureLegendData("Measure 1", "Measure 2")
                                .qualitativeRangeData(bulletData("Range", 85), bulletData("Range", 125))
                                .qualitativeRangeLegendData("Range 1", "Range 2")
                                .constrainToVisibleArea()
                                .labels(data -> data.name() + ": " + data.y())
                                .maxDomain(y(125))
                                .minDomain(y(50))
                                .padding(padding(50, 75, 50, 150))
                                .themeColor(yellow)
                                .height(200)
                                .width(600))
                        .element()
                // @code-end:bullet-outside-range
        ));

        addSnippet(new Snippet("bullet-negative-measure", "Negative primary measure",
                code("bullet-negative-measure"), () ->
                // @code-start:bullet-negative-measure
                div().style("height: 200px; width: 600px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .title("Text label")
                                .subTitle("Measure details")
                                .comparativeWarningMeasureData(bulletData("Warning", 60))
                                .comparativeWarningMeasureLegendData("Warning")
                                .primarySegmentedMeasureData(bulletData("Measure", -15))
                                .primarySegmentedMeasureLegendData("Measure 1")
                                .qualitativeRangeData(bulletData("Range", 25, -25), bulletData("Range", 50))
                                .qualitativeRangeLegendData("Range 1", "Range 2")
                                .constrainToVisibleArea()
                                .labels(data -> data.name() + ": " + data.y())
                                .maxDomain(y(75))
                                .minDomain(y(-25))
                                .padding(padding(65, 50, 50, 150))
                                .height(200)
                                .width(600))
                        .element()
                // @code-end:bullet-negative-measure
        ));

        addSnippet(new Snippet("bullet-reversed", "Reversed with right aligned legend",
                code("bullet-reversed"), () ->
                // @code-start:bullet-reversed
                div().style("height: 200px; width: 700px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .title("Text label")
                                .subTitle("Measure details")
                                .comparativeWarningMeasureData(bulletData("Warning", -88))
                                .comparativeWarningMeasureLegendData("Warning")
                                .primarySegmentedMeasureData(bulletData("Measure", -60), bulletData("Measure", -25))
                                .primarySegmentedMeasureLegendData("Measure 1", "Measure 2")
                                .qualitativeRangeData(bulletData("Range", -50), bulletData("Range", -75))
                                .qualitativeRangeLegendData("Range 1", "Range 2")
                                .constrainToVisibleArea()
                                .invert()
                                .labels(data -> data.name() + ": " + data.y())
                                .legendPosition(right)
                                .legendOrientation(vertical)
                                .maxDomain(y(0))
                                .minDomain(y(-100))
                                .padding(padding(80, 150, 50, 150))
                                .height(200)
                                .width(700))
                        .element()
                // @code-end:bullet-reversed
        ));

        addSnippet(new Snippet("bullet-negative-positive-measure", "Negative and positive primary measures",
                code("bullet-negative-positive-measure"), () ->
                // @code-start:bullet-negative-positive-measure
                div().style("height: 200px; width: 600px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .title("Text label")
                                .subTitle("Measure details")
                                .comparativeWarningMeasureData(bulletData("Warning", 60))
                                .comparativeWarningMeasureLegendData("Warning")
                                .primarySegmentedMeasureData(bulletData("Measure", -10), bulletData("Measure", -20),
                                        bulletData("Measure", 10), bulletData("Measure", 40))
                                .primarySegmentedMeasureLegendData("Measure 1", "Measure 2", "Measure 3", "Measure 4")
                                .qualitativeRangeData(bulletData("Range", 25, -25), bulletData("Range", 50))
                                .qualitativeRangeLegendData("Range 1", "Range 2")
                                .constrainToVisibleArea()
                                .labels(data -> data.name() + ": " + data.y())
                                .legendItemsPerRow(4)
                                .maxDomain(y(75))
                                .minDomain(y(-25))
                                .padding(padding(65, 50, 50, 150))
                                .height(200)
                                .width(600))
                        .element()
                // @code-end:bullet-negative-positive-measure
        ));

        addSnippet(new Snippet("bullet-vertical-segmented", "Vertical with segmented primary measure",
                code("bullet-vertical-segmented"), () ->
                // @code-start:bullet-vertical-segmented
                div().style("height: 500px; width: 500px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .title("Text label")
                                .subTitle("Measure details")
                                .comparativeWarningMeasureData(bulletData("Warning", 88))
                                .comparativeWarningMeasureLegendData("Warning")
                                .primarySegmentedMeasureData(bulletData("Measure", 25), bulletData("Measure", 60))
                                .primarySegmentedMeasureLegendData("Measure 1", "Measure 2")
                                .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
                                .qualitativeRangeLegendData("Range 1", "Range 2")
                                .constrainToVisibleArea()
                                .vertical()
                                .labels(data -> data.name() + ": " + data.y())
                                .maxDomain(y(100))
                                .padding(padding(50, 50, 125, 400))
                                .height(500)
                                .width(500))
                        .element()
                // @code-end:bullet-vertical-segmented
        ));

        addSnippet(new Snippet("bullet-vertical-max-range", "Vertical primary measure outside max range",
                code("bullet-vertical-max-range"), () ->
                // @code-start:bullet-vertical-max-range
                div().style("height: 500px; width: 500px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .title("Text label")
                                .subTitle("Measure details")
                                .comparativeWarningMeasureData(bulletData("Warning", 100))
                                .comparativeWarningMeasureLegendData("Warning")
                                .primarySegmentedMeasureData(bulletData("Measure", 75), bulletData("Measure", 135))
                                .primarySegmentedMeasureLegendData("Measure 1", "Measure 2")
                                .qualitativeRangeData(bulletData("Range", 85), bulletData("Range", 125))
                                .qualitativeRangeLegendData("Range 1", "Range 2")
                                .constrainToVisibleArea()
                                .vertical()
                                .labels(data -> data.name() + ": " + data.y())
                                .maxDomain(y(125))
                                .minDomain(y(50))
                                .padding(padding(50, 50, 125, 400))
                                .themeColor(yellow)
                                .height(500)
                                .width(500))
                        .element()
                // @code-end:bullet-vertical-max-range
        ));

        addSnippet(new Snippet("bullet-custom-labels", "Custom labels",
                code("bullet-custom-labels"), () ->
                // @code-start:bullet-custom-labels
                div().style("height: 150px; width: 600px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .addAxis(chartAxis()
                                        .tickValues(0, 25, 50, 75, 100)
                                        .tickFormat(tick -> switch ((int) tick.asNumber()) {
                                            case 0 -> "New";
                                            case 25 -> "Beginner";
                                            case 50 -> "Intermediate";
                                            case 75 -> "Advanced";
                                            case 100 -> "Expert";
                                            default -> "";
                                        }))
                                .comparativeWarningMeasureData(bulletData("Warning", 88))
                                .primarySegmentedMeasureData(bulletData("Measure", 60))
                                .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
                                .constrainToVisibleArea()
                                .labels(data -> data.name() + ": " + data.y())
                                .maxDomain(y(100))
                                .height(150)
                                .width(600))
                        .element()
                // @code-end:bullet-custom-labels
        ));

        addSnippet(new Snippet("bullet-custom-size", "Custom size",
                code("bullet-custom-size"), () ->
                // @code-start:bullet-custom-size
                div().style("height: 200px; width: 600px;")
                        .add(chartBullet()
                                .ariaTitle("Bullet chart example")
                                .ariaDesc("Storage capacity")
                                .title("Text label")
                                .subTitle("Measure details")
                                .bulletSize(160)
                                .comparativeWarningMeasureData(bulletData("Warning", 88))
                                .comparativeWarningMeasureLegendData("Warning")
                                .primarySegmentedMeasureData(bulletData("Measure", 60))
                                .primarySegmentedMeasureLegendData("Measure 1")
                                .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
                                .qualitativeRangeLegendData("Range 1", "Range 2")
                                .labels(data -> data.name() + ": " + data.y())
                                .maxDomain(y(100))
                                .padding(padding(50, 50, 50, 150))
                                .height(200)
                                .width(600))
                        .element()
                // @code-end:bullet-custom-size
        ));

        addSnippet(new Snippet("bullet-horizontal-group", "Horizontal group",
                code("bullet-horizontal-group"), () ->
                // @code-start:bullet-horizontal-group
                div().style("height: 500px; width: 600px;")
                        .add(chartContainer().title("Bullet chart example").height(500).width(600)
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 78))
                                        .primarySegmentedMeasureData(bulletData("Measure", 15), bulletData("Measure", 50))
                                        .qualitativeRangeData(bulletData("Range", 40), bulletData("Range", 65))
                                        .constrainToVisibleArea()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(75, 50, 100, 150))
                                        .height(500)
                                        .width(600))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 88))
                                        .primarySegmentedMeasureData(bulletData("Measure", 25), bulletData("Measure", 60))
                                        .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
                                        .constrainToVisibleArea()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(300, 50, 100, 150))
                                        .height(500)
                                        .width(600))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 98))
                                        .primarySegmentedMeasureData(bulletData("Measure", 35), bulletData("Measure", 70))
                                        .qualitativeRangeData(bulletData("Range", 60), bulletData("Range", 85))
                                        .constrainToVisibleArea()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(525, 50, 100, 150))
                                        .height(500)
                                        .width(600))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 78))
                                        .comparativeWarningMeasureLegendData("Warning")
                                        .primarySegmentedMeasureData(bulletData("Measure", 15), bulletData("Measure", 50))
                                        .primarySegmentedMeasureLegendData("Measure 1", "Measure 2")
                                        .qualitativeRangeData(bulletData("Range", 40), bulletData("Range", 65))
                                        .qualitativeRangeLegendData("Range 1", "Range 2")
                                        .constrainToVisibleArea()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(750, 50, 100, 150))
                                        .height(500)
                                        .width(600)))
                        .element()
                // @code-end:bullet-horizontal-group
        ));

        addSnippet(new Snippet("bullet-vertical-group", "Vertical group",
                code("bullet-vertical-group"), () ->
                // @code-start:bullet-vertical-group
                div().style("height: 600px; width: 500px;")
                        .add(chartContainer().title("Bullet chart example").height(600).width(500)
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 78))
                                        .comparativeWarningMeasureLegendData("Warning")
                                        .primarySegmentedMeasureData(bulletData("Measure", 15), bulletData("Measure", 50))
                                        .primarySegmentedMeasureLegendData("Measure 1", "Measure 2")
                                        .qualitativeRangeData(bulletData("Range", 40), bulletData("Range", 65))
                                        .qualitativeRangeLegendData("Range 1", "Range 2")
                                        .constrainToVisibleArea()
                                        .vertical()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(50, 50, 125, 50))
                                        .height(600)
                                        .width(500))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 88))
                                        .primarySegmentedMeasureData(bulletData("Measure", 25), bulletData("Measure", 60))
                                        .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
                                        .constrainToVisibleArea()
                                        .vertical()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(50, 50, 125, 300))
                                        .height(600)
                                        .width(500))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 98))
                                        .primarySegmentedMeasureData(bulletData("Measure", 35), bulletData("Measure", 70))
                                        .qualitativeRangeData(bulletData("Range", 60), bulletData("Range", 85))
                                        .constrainToVisibleArea()
                                        .vertical()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(50, 50, 125, 550))
                                        .height(600)
                                        .width(500))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 78))
                                        .primarySegmentedMeasureData(bulletData("Measure", 15), bulletData("Measure", 50))
                                        .qualitativeRangeData(bulletData("Range", 40), bulletData("Range", 65))
                                        .constrainToVisibleArea()
                                        .vertical()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(50, 50, 125, 800))
                                        .height(600)
                                        .width(500)))
                        .element()
                // @code-end:bullet-vertical-group
        ));

        addSnippet(new Snippet("bullet-horizontal-group-title", "Horizontal group with title",
                code("bullet-horizontal-group-title"), () ->
                // @code-start:bullet-horizontal-group-title
                div().style("height: 600px; width: 600px;")
                        .add(chartContainer().title("Bullet chart example").height(600).width(600)
                                .add(chartBullet()
                                        .groupTitle("Text label")
                                        .groupSubTitle("Measure details")
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 78))
                                        .primarySegmentedMeasureData(bulletData("Measure", 15), bulletData("Measure", 50))
                                        .qualitativeRangeData(bulletData("Range", 40), bulletData("Range", 65))
                                        .constrainToVisibleArea()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(275, 50, 100, 150))
                                        .height(575)
                                        .width(600))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 88))
                                        .primarySegmentedMeasureData(bulletData("Measure", 25), bulletData("Measure", 60))
                                        .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
                                        .constrainToVisibleArea()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(500, 50, 100, 150))
                                        .height(600)
                                        .width(600))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 98))
                                        .primarySegmentedMeasureData(bulletData("Measure", 35), bulletData("Measure", 70))
                                        .qualitativeRangeData(bulletData("Range", 60), bulletData("Range", 85))
                                        .constrainToVisibleArea()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(725, 50, 100, 150))
                                        .height(600)
                                        .width(600))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 78))
                                        .comparativeWarningMeasureLegendData("Warning")
                                        .primarySegmentedMeasureData(bulletData("Measure", 15), bulletData("Measure", 50))
                                        .primarySegmentedMeasureLegendData("Measure 1", "Measure 2")
                                        .qualitativeRangeData(bulletData("Range", 40), bulletData("Range", 65))
                                        .qualitativeRangeLegendData("Range 1", "Range 2")
                                        .constrainToVisibleArea()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(950, 50, 100, 150))
                                        .height(600)
                                        .width(600)))
                        .element()
                // @code-end:bullet-horizontal-group-title
        ));

        addSnippet(new Snippet("bullet-vertical-group-title", "Vertical group with title",
                code("bullet-vertical-group-title"), () ->
                // @code-start:bullet-vertical-group-title
                div().style("height: 600px; width: 500px;")
                        .add(chartContainer().title("Bullet chart example").height(600).width(500)
                                .add(chartBullet()
                                        .groupTitle("Text label")
                                        .groupSubTitle("Measure details")
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 78))
                                        .comparativeWarningMeasureLegendData("Warning")
                                        .primarySegmentedMeasureData(bulletData("Measure", 15), bulletData("Measure", 50))
                                        .primarySegmentedMeasureLegendData("Measure 1", "Measure 2")
                                        .qualitativeRangeData(bulletData("Range", 40), bulletData("Range", 65))
                                        .qualitativeRangeLegendData("Range 1", "Range 2")
                                        .constrainToVisibleArea()
                                        .vertical()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(150, 50, 125, 50))
                                        .height(600)
                                        .width(500))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 88))
                                        .primarySegmentedMeasureData(bulletData("Measure", 25), bulletData("Measure", 60))
                                        .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
                                        .constrainToVisibleArea()
                                        .vertical()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(150, 50, 125, 300))
                                        .height(600)
                                        .width(500))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 98))
                                        .primarySegmentedMeasureData(bulletData("Measure", 35), bulletData("Measure", 70))
                                        .qualitativeRangeData(bulletData("Range", 60), bulletData("Range", 85))
                                        .constrainToVisibleArea()
                                        .vertical()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(150, 50, 125, 550))
                                        .height(600)
                                        .width(500))
                                .add(chartBullet()
                                        .title("Text label")
                                        .subTitle("Measure details")
                                        .comparativeWarningMeasureData(bulletData("Warning", 78))
                                        .primarySegmentedMeasureData(bulletData("Measure", 15), bulletData("Measure", 50))
                                        .qualitativeRangeData(bulletData("Range", 40), bulletData("Range", 65))
                                        .constrainToVisibleArea()
                                        .vertical()
                                        .labels(data -> data.name() + ": " + data.y())
                                        .maxDomain(y(100))
                                        .padding(padding(150, 50, 125, 800))
                                        .height(600)
                                        .width(500)))
                        .element()
                // @code-end:bullet-vertical-group-title
        ));

        startApiDocs(ChartBullet.class);
        addApiDoc(ChartBullet.class, chart);
    }
}
