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

/** Enumerates the chart types with their short ID and OUIA component name. */
public enum ChartType {

    Chart("c", "PF6/Chart/Chart"),

    ChartArea("ca", "PF6/Chart/ChartArea"),

    ChartAxis("cax", "PF6/Chart/ChartAxis"),

    ChartBar("cba", "PF6/Chart/ChartBar"),

    ChartBoxPlot("cbp", "PF6/Chart/ChartBoxPlot"),

    ChartBullet("cb", "PF6/Chart/ChartBullet"),

    ChartContainer("cc", "PF6/Chart/ChartContainer"),

    ChartDonut("cd", "PF6/Chart/ChartDonut"),

    ChartDonutThreshold("cdt", "PF6/Chart/ChartDonutThreshold"),

    ChartDonutUtilization("cdu", "PF6/Chart/ChartDonutUtilization"),

    ChartGroup("cg", "PF6/Chart/ChartGroup"),

    ChartLabel("cl", "PF6/Chart/ChartLabel"),

    ChartLine("cln", "PF6/Chart/ChartLine"),

    ChartPie("cp", "PF6/Chart/ChartPie"),

    ChartScatter("csc", "PF6/Chart/ChartScatter"),

    ChartStack("cs", "PF6/Chart/ChartStack"),

    ChartThreshold("ct", "PF6/Chart/ChartThreshold");

    public final String id;
    public final String chartName;

    ChartType(String id, String chartName) {
        this.id = id;
        this.chartName = chartName;
    }
}
