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

import { ReactWrapperElement } from "./react-wrapper.js";

// The JsInterop type org.patternfly.chart.ChartElement maps to window.ChartElement. J2CL checks casts to this type
// with instanceof, so it must be the actual base class of all chart elements.
window.ChartElement = ReactWrapperElement;

import "./components/pfj-chart.js";
import "./components/pfj-chart-area.js";
import "./components/pfj-chart-axis.js";
import "./components/pfj-chart-bar.js";
import "./components/pfj-chart-box-plot.js";
import "./components/pfj-chart-bullet.js";
import "./components/pfj-chart-container.js";
import "./components/pfj-chart-donut.js";
import "./components/pfj-chart-donut-utilization.js";
import "./components/pfj-chart-donut-threshold.js";
import "./components/pfj-chart-group.js";
import "./components/pfj-chart-label.js";
import "./components/pfj-chart-line.js";
import "./components/pfj-chart-pie.js";
import "./components/pfj-chart-scatter.js";
import "./components/pfj-chart-stack.js";
import "./components/pfj-chart-threshold.js";

export { ChartWebComponent } from "./components/pfj-chart.js";
export { ChartAreaWebComponent } from "./components/pfj-chart-area.js";
export { ChartAxisWebComponent } from "./components/pfj-chart-axis.js";
export { ChartBarWebComponent } from "./components/pfj-chart-bar.js";
export { ChartBoxPlotWebComponent } from "./components/pfj-chart-box-plot.js";
export { ChartBulletWebComponent } from "./components/pfj-chart-bullet.js";
export { ChartContainerWebComponent } from "./components/pfj-chart-container.js";
export { ChartDonutWebComponent } from "./components/pfj-chart-donut.js";
export { ChartDonutUtilizationWebComponent } from "./components/pfj-chart-donut-utilization.js";
export { ChartDonutThresholdWebComponent } from "./components/pfj-chart-donut-threshold.js";
export { ChartGroupWebComponent } from "./components/pfj-chart-group.js";
export { ChartLabelWebComponent } from "./components/pfj-chart-label.js";
export { ChartLineWebComponent } from "./components/pfj-chart-line.js";
export { ChartPieWebComponent } from "./components/pfj-chart-pie.js";
export { ChartScatterWebComponent } from "./components/pfj-chart-scatter.js";
export { ChartStackWebComponent } from "./components/pfj-chart-stack.js";
export { ChartThresholdWebComponent } from "./components/pfj-chart-threshold.js";
