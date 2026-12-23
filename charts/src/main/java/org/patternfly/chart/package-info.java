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
/**
 * Provides PatternFly chart implementations for building data visualizations in Java.
 * <p>
 * This package contains the core chart infrastructure of PatternFly Java, wrapping
 * <a href="https://www.patternfly.org/charts/about-charts">PatternFly chart</a> web components. Charts are built using the same
 * fluent builder API as other PatternFly Java components and work with both GWT and J2CL. Without an explicit width, a
 * chart adapts its width to the width of its container.
 *
 * <h2>Core Classes</h2>
 * <p>
 * This package provides the shared foundation for all chart types:
 * <ul>
 *     <li>{@link org.patternfly.chart.ChartComponent} - Common chart interface</li>
 *     <li>{@link org.patternfly.chart.BaseChart} - Base class for all charts (element plumbing and OUIA)</li>
 *     <li>Capability interfaces implemented by the charts that support them: {@link org.patternfly.chart.SizeSupport},
 *     {@link org.patternfly.chart.PaddingSupport}, {@link org.patternfly.chart.LegendSupport},
 *     {@link org.patternfly.chart.LegendLayoutSupport}, {@link org.patternfly.chart.ThemeSupport},
 *     {@link org.patternfly.chart.TitleSupport}, {@link org.patternfly.chart.SubTitlePositionSupport},
 *     {@link org.patternfly.chart.LabelsSupport}, {@link org.patternfly.chart.DataSupport},
 *     {@link org.patternfly.chart.ColorScaleSupport}, {@link org.patternfly.chart.InvertSupport},
 *     {@link org.patternfly.chart.ConstrainToVisibleAreaSupport}, {@link org.patternfly.chart.LegendItemsPerRowSupport},
 *     {@link org.patternfly.chart.DomainSupport}, and {@link org.patternfly.chart.AriaSupport}. Series of axis-based charts
 *     implement {@link org.patternfly.chart.cartesian.SeriesSupport}, areas, lines and thresholds
 *     {@link org.patternfly.chart.cartesian.InterpolationSupport}, lines and thresholds
 *     {@link org.patternfly.chart.cartesian.StrokeDasharraySupport}, and the chart, groups and stacks
 *     {@link org.patternfly.chart.cartesian.HorizontalSupport}</li>
 *     <li>{@link org.patternfly.chart.Data} - Data point with an x value (string, number, or date), a y value, and an
 *     optional name</li>
 *     <li>{@link org.patternfly.chart.ChartThemeColor} - Theme color presets for charts</li>
 *     <li>{@link org.patternfly.chart.LegendPosition} and {@link org.patternfly.chart.LegendOrientation} - Legend
 *     placement</li>
 *     <li>{@link org.patternfly.chart.Domain} - Domain boundaries, see {@link org.patternfly.chart.DomainSupport}</li>
 *     <li>{@link org.patternfly.chart.Padding} - Chart padding configuration</li>
 *     <li>{@link org.patternfly.chart.Threshold} - Threshold value definitions</li>
 * </ul>
 *
 * <h2>Available Chart Types</h2>
 * <p>
 * Standalone charts:
 * <ul>
 *     <li>{@link org.patternfly.chart.bullet.ChartBullet} - Bullet charts for comparing a measure against ranges and
 *     markers</li>
 *     <li>{@link org.patternfly.chart.donut.ChartDonut} - Donut charts for displaying proportional data</li>
 *     <li>{@link org.patternfly.chart.pie.ChartPie} - Pie charts for displaying proportional data as a circle</li>
 *     <li>{@link org.patternfly.chart.utilization.ChartDonutUtilization} - Donut utilization charts for capacity and usage</li>
 *     <li>{@link org.patternfly.chart.utilization.ChartDonutThreshold} - Donut threshold charts with warning and danger
 *     levels</li>
 * </ul>
 * <p>
 * Axis-based charts are composed of the building blocks in {@link org.patternfly.chart.cartesian}: a
 * {@link org.patternfly.chart.cartesian.Chart} with {@link org.patternfly.chart.cartesian.ChartAxis axes}, an optional
 * {@link org.patternfly.chart.cartesian.ChartContainer} for tooltips, cursors or zoom, and one or more series:
 * <ul>
 *     <li>{@link org.patternfly.chart.cartesian.ChartArea} - Area charts</li>
 *     <li>{@link org.patternfly.chart.cartesian.ChartBar} - Bar charts, also horizontal or as a timeline</li>
 *     <li>{@link org.patternfly.chart.cartesian.ChartBoxPlot} - Box plot charts</li>
 *     <li>{@link org.patternfly.chart.cartesian.ChartLine} - Line charts</li>
 *     <li>{@link org.patternfly.chart.cartesian.ChartScatter} - Scatter charts</li>
 *     <li>{@link org.patternfly.chart.cartesian.ChartThreshold} - Threshold lines</li>
 *     <li>{@link org.patternfly.chart.cartesian.ChartGroup} and {@link org.patternfly.chart.cartesian.ChartStack} - Several
 *     series side by side or stacked</li>
 * </ul>
 * <p>
 * A sparkline is a {@link org.patternfly.chart.cartesian.ChartGroup} with a {@link org.patternfly.chart.cartesian.ChartArea}
 * and a voronoi {@link org.patternfly.chart.cartesian.ChartContainer}, without axes.
 *
 * <h2>Quick Start</h2>
 * <p>
 * Charts are created using static factory methods and configured with a fluent builder API:
 * <p>
 * {@snippet :
 * import static org.patternfly.chart.Data.data;
 * import static org.patternfly.chart.donut.ChartDonut.chartDonut;
 *
 * ChartDonut chart = chartDonut()
 *         .title("100")
 *         .subTitle("Pets")
 *         .ariaTitle("Donut chart example")
 *         .ariaDesc("Average number of pets")
 *         .data(data("Cats", 35), data("Dogs", 55), data("Birds", 10))
 *         .labels(data -> data.xAsString() + ": " + data.y() + "%");
 *}
 *
 * @see <a href="https://www.patternfly.org/charts/about-charts">PatternFly Charts</a>
 * @see <a href="https://patternfly-java.github.io/">PatternFly Java Showcase</a>
 * @see org.patternfly.chart.BaseChart
 * @see org.patternfly.chart.Data
 */
package org.patternfly.chart;
