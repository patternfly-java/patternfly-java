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

import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;

/**
 * A domain boundary for the x and/or y axis, for example the maximum y value of a chart. An axis without a value uses the
 * boundary calculated from the data.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class Domain {

    /** Creates a domain boundary for the x axis only. */
    @JsOverlay
    public static Domain x(double x) {
        return Js.cast(JsPropertyMap.of("x", x));
    }

    /** Creates a domain boundary for the y axis only. */
    @JsOverlay
    public static Domain y(double y) {
        return Js.cast(JsPropertyMap.of("y", y));
    }

    /** Creates a domain boundary for both axes. */
    @JsOverlay
    public static Domain xy(double x, double y) {
        return Js.cast(JsPropertyMap.of("x", x, "y", y));
    }
}
