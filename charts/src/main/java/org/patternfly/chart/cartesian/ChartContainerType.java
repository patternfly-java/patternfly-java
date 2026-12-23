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
package org.patternfly.chart.cartesian;

/** The type of a {@link ChartContainer}. */
public enum ChartContainerType {

    /** A plain container without interactions. */
    container,

    /** Shows a vertical or horizontal line at the position of the mouse. */
    cursor,

    /** Shows a tooltip for the data point nearest to the mouse. Use it for series without individual shapes like areas. */
    voronoi,

    /** Combines {@link #voronoi} and {@link #cursor}: tooltips for the nearest data points and a cursor line. */
    voronoiCursor,

    /** Lets the user zoom and pan the chart. */
    zoom,
}
