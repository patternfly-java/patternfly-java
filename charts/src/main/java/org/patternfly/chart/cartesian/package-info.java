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
 * Provides the building blocks of axis-based charts. The building blocks mirror the composition of PatternFly React
 * charts: a {@link org.patternfly.chart.cartesian.Chart} contains {@link org.patternfly.chart.cartesian.ChartAxis axes}
 * and a {@link org.patternfly.chart.cartesian.ChartGroup} or {@link org.patternfly.chart.cartesian.ChartStack} of series like
 * {@link org.patternfly.chart.cartesian.ChartArea}.
 * A {@link org.patternfly.chart.cartesian.ChartContainer} adds interactions like tooltips.
 *
 * @see <a href="https://www.patternfly.org/charts/about-charts">PatternFly charts</a>
 */
package org.patternfly.chart.cartesian;
