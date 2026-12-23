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
package org.patternfly.chart.bullet;

import org.patternfly.chart.ChartElement;
import org.patternfly.chart.LegendData;

import elemental2.core.JsArray;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;

@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "HTMLElement")
public class ChartBulletElement extends ChartElement {

    public JsArray<BulletData> comparativeErrorMeasureData;
    public JsArray<LegendData> comparativeErrorMeasureLegendData;
    public JsArray<BulletData> comparativeWarningMeasureData;
    public JsArray<LegendData> comparativeWarningMeasureLegendData;
    public String groupSubTitle;
    public String groupTitle;
    public JsArray<BulletData> primaryDotMeasureData;
    public JsArray<LegendData> primaryDotMeasureLegendData;
    public JsArray<BulletData> primarySegmentedMeasureData;
    public JsArray<LegendData> primarySegmentedMeasureLegendData;
    public JsArray<BulletData> qualitativeRangeData;
    public JsArray<LegendData> qualitativeRangeLegendData;
    public String titlePosition;
}
