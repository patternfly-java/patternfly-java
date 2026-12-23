// noinspection BadExpressionStatementJS,JSUnusedGlobalSymbols,SpellCheckingInspection,ES6ConvertVarToLetConst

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
 * @fileoverview Declaration for the custom chart element.
 * ChartElement and the referenced types are the connections / glue code
 * between J2CL and the React wrapper. We need to preserve their names!
 *
 * @externs
 */

// ------------------------------------------------------ elements (a-z)

/** @constructor */
function CartesianChartElement() {
}

/** @constructor */
function ChartAreaElement() {
}

/** @type {!Array<!Data>} */
ChartAreaElement.prototype.data;

/** @constructor */
function ChartAxisElement() {
}

/** @type {!TickFormatFn} */
ChartAxisElement.prototype.tickFormat;

/** @type {!Array<*>} */
ChartAxisElement.prototype.tickValues;

/** @constructor */
function ChartBarElement() {
}

/** @type {!Array<!Data>} */
ChartBarElement.prototype.data;

/** @type {!LabelsFn} */
ChartBarElement.prototype.fill;

/** @type {!LabelsFn} */
ChartBarElement.prototype.stroke;

/** @constructor */
function ChartBoxPlotElement() {
}

/** @type {!Array<!Data>} */
ChartBoxPlotElement.prototype.data;

/** @constructor */
function ChartBulletElement() {
}

/** @type {!Array<!BulletData>} */
ChartBulletElement.prototype.comparativeErrorMeasureData;

/** @type {!Array<!LegendData>} */
ChartBulletElement.prototype.comparativeErrorMeasureLegendData;

/** @type {!Array<!BulletData>} */
ChartBulletElement.prototype.comparativeWarningMeasureData;

/** @type {!Array<!LegendData>} */
ChartBulletElement.prototype.comparativeWarningMeasureLegendData;

/** @type {string} */
ChartBulletElement.prototype.groupSubTitle;

/** @type {string} */
ChartBulletElement.prototype.groupTitle;

/** @type {!Array<!BulletData>} */
ChartBulletElement.prototype.primaryDotMeasureData;

/** @type {!Array<!LegendData>} */
ChartBulletElement.prototype.primaryDotMeasureLegendData;

/** @type {!Array<!BulletData>} */
ChartBulletElement.prototype.primarySegmentedMeasureData;

/** @type {!Array<!LegendData>} */
ChartBulletElement.prototype.primarySegmentedMeasureLegendData;

/** @type {!Array<!BulletData>} */
ChartBulletElement.prototype.qualitativeRangeData;

/** @type {!Array<!LegendData>} */
ChartBulletElement.prototype.qualitativeRangeLegendData;

/** @type {string} */
ChartBulletElement.prototype.titlePosition;

/** @constructor */
function ChartContainerElement() {
}

/** @type {!LabelsFn} */
ChartContainerElement.prototype.legendTooltipTitle;

/** @constructor */
function ChartElement() {
}

/** @type {!Array<string>} */
ChartElement.prototype.colorScale;

/** @type {!ChartRange} */
ChartElement.prototype.domain;

/** @type {!ChartRange} */
ChartElement.prototype.domainPadding;

/** @type {number} */
ChartElement.prototype.height;

/** @type {!LabelsFn} */
ChartElement.prototype.labels;

/** @type {!Array<!LegendData>} */
ChartElement.prototype.legendData;

/** @type {!ItemsPerRowFn} */
ChartElement.prototype.legendItemsPerRow;

/** @type {string} */
ChartElement.prototype.legendOrientation;

/** @type {string} */
ChartElement.prototype.legendPosition;

/** @type {!Domain} */
ChartElement.prototype.maxDomain;

/** @type {!Domain} */
ChartElement.prototype.minDomain;

/** @type {!Padding} */
ChartElement.prototype.padding;

/** @type {string} */
ChartElement.prototype.subTitle;

/** @type {string} */
ChartElement.prototype.subTitlePosition;

/** @type {string} */
ChartElement.prototype.themeColor;

/** @type {string} */
ChartElement.prototype.title;

/** @type {number} */
ChartElement.prototype.width;

/** @constructor */
function ChartDonutElement() {
}

/** @type {!Array<!Data>} */
ChartDonutElement.prototype.data;

/** @constructor */
function ChartDonutThresholdElement() {
}

/** @type {!Array<!Data>} */
ChartDonutThresholdElement.prototype.data;

/** @constructor */
function ChartDonutUtilizationElement() {
}

/** @type {!Data} */
ChartDonutUtilizationElement.prototype.data;

/** @type {!Array<!Threshold>} */
ChartDonutUtilizationElement.prototype.thresholds;


/** @constructor */
function ChartLineElement() {
}

/** @type {!Array<!Data>} */
ChartLineElement.prototype.data;

/** @constructor */
function ChartPieElement() {
}

/** @type {!Array<!Data>} */
ChartPieElement.prototype.data;

/** @constructor */
function ChartScatterElement() {
}

/** @type {!Array<!Data>} */
ChartScatterElement.prototype.data;

/** @constructor */
function ChartThresholdElement() {
}

/** @type {!Array<!Data>} */
ChartThresholdElement.prototype.data;


// ------------------------------------------------------ data classes (a-z)

/** @constructor */
function BulletData() {
}

/** @type {string} */
BulletData.prototype.name;

/** @type {number} */
BulletData.prototype.y;

/** @constructor */
function Data() {
}

/** @type {*} */
Data.prototype.x;

/** @type {*} */
Data.prototype.y;

/** @type {string} */
Data.prototype.name;

/** @constructor */
function Domain() {
}

/** @type {number} */
Domain.prototype.x;

/** @type {number} */
Domain.prototype.y;

/** @constructor */
function LegendData() {
}

/** @type {string} */
LegendData.prototype.childName;

/** @type {string} */
LegendData.prototype.name;

/** @type {!LegendDataSymbol} */
LegendData.prototype.symbol;

/** @constructor */
function LegendDataSymbol() {
}

/** @type {string} */
LegendDataSymbol.prototype.fill;

/** @type {string} */
LegendDataSymbol.prototype.type;

/** @constructor */
function Padding() {
}

/** @type {number} */
Padding.prototype.top;

/** @type {number} */
Padding.prototype.right;

/** @type {number} */
Padding.prototype.bottom;

/** @type {number} */
Padding.prototype.left;

// Java class org.patternfly.chart.Range. Declared as ChartRange, because Range is a DOM global.
/** @constructor */
function ChartRange() {
}

/** @type {!Array<number>} */
ChartRange.prototype.x;

/** @type {!Array<number>} */
ChartRange.prototype.y;

/** @constructor */
function Threshold() {
}

/** @type {number} */
Threshold.prototype.value;

/** @type {string} */
Threshold.prototype.color;

// ------------------------------------------------------ callbacks

/**
 * @typedef {function(*): string}
 */
var LabelsFn;

/**
 * @typedef {function(*, number): string}
 */
var TickFormatFn;

/**
 * @typedef {function(number): number}
 */
var ItemsPerRowFn;
