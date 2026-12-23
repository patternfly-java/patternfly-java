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

import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.Any;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;

/** A data point of a bullet chart with a name, a y value and an optional start value y0. */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class BulletData {

    // ------------------------------------------------------ factory

    /** Creates a bullet data point. */
    @JsOverlay
    public static BulletData bulletData(String name, double y) {
        return Js.cast(JsPropertyMap.of("name", name, "y", y));
    }

    /** Creates a bullet data point that starts at {@code y0} instead of zero, for example for a negative range. */
    @JsOverlay
    public static BulletData bulletData(String name, double y, double y0) {
        return Js.cast(JsPropertyMap.of("name", name, "y", y, "y0", y0));
    }

    // ------------------------------------------------------ api

    /** Returns the name or {@code null} if this data point has no name. */
    @JsOverlay
    public final String name() {
        Any name = Js.asPropertyMap(this).getAsAny("name");
        return name != null ? name.asString() : null;
    }

    /** Returns the y value. */
    @JsOverlay
    public final double y() {
        return Js.asPropertyMap(this).getAsAny("y").asDouble();
    }

    /** Returns the start value or {@code 0} if this data point starts at zero. */
    @JsOverlay
    public final double y0() {
        Any y0 = Js.asPropertyMap(this).getAsAny("y0");
        return y0 != null ? y0.asDouble() : 0;
    }
}
