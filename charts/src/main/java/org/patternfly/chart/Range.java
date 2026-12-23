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

import elemental2.core.JsArray;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;

/**
 * A pair of values for the x and/or y axis, for example the domain {@code y(0, 9)} or the domain padding
 * {@code x(30, 25)} of a chart. An axis without a pair uses the values calculated by the chart.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class Range {

    /** Creates a pair of values for the x axis only. */
    @JsOverlay
    public static Range x(double from, double to) {
        return Js.cast(JsPropertyMap.of("x", JsArray.of(from, to)));
    }

    /** Creates a pair of values for the y axis only. */
    @JsOverlay
    public static Range y(double from, double to) {
        return Js.cast(JsPropertyMap.of("y", JsArray.of(from, to)));
    }

    /** Creates pairs of values for both axes. */
    @JsOverlay
    public static Range xy(double fromX, double toX, double fromY, double toY) {
        return Js.cast(JsPropertyMap.of("x", JsArray.of(fromX, toX), "y", JsArray.of(fromY, toY)));
    }
}
