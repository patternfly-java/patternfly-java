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
package org.patternfly.chart;

/** Enumerates the chart types with their OUIA component name. */
public enum ChartType {

    Chart("PF6/Chart/Chart"),

    ChartArea("PF6/Chart/ChartArea"),

    ChartAxis("PF6/Chart/ChartAxis"),

    ChartBar("PF6/Chart/ChartBar"),

    ChartBoxPlot("PF6/Chart/ChartBoxPlot"),

    ChartBullet("PF6/Chart/ChartBullet"),

    ChartContainer("PF6/Chart/ChartContainer"),

    ChartDonut("PF6/Chart/ChartDonut"),

    ChartDonutThreshold("PF6/Chart/ChartDonutThreshold"),

    ChartDonutUtilization("PF6/Chart/ChartDonutUtilization"),

    ChartGroup("PF6/Chart/ChartGroup"),

    ChartLabel("PF6/Chart/ChartLabel"),

    ChartLine("PF6/Chart/ChartLine"),

    ChartPie("PF6/Chart/ChartPie"),

    ChartScatter("PF6/Chart/ChartScatter"),

    ChartStack("PF6/Chart/ChartStack"),

    ChartThreshold("PF6/Chart/ChartThreshold");

    public final String chartName;

    ChartType(String chartName) {
        this.chartName = chartName;
    }
}
