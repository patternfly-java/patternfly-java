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

import elemental2.core.JsDate;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;
import jsinterop.base.Any;
import jsinterop.base.Js;
import jsinterop.base.JsPropertyMap;

/**
 * A tick of an axis, passed to tick format functions. The value of a tick is a string (categories), a number, or a date.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class Tick {

    /** Creates a tick. Used by the charts to pass ticks to tick format functions. */
    @JsOverlay
    public static Tick tick(Any value, int index) {
        return Js.cast(JsPropertyMap.of("value", value, "index", index));
    }

    /** Returns the value as string. Numbers and dates are converted to their string representation. */
    @JsOverlay
    public final String asString() {
        return Values.asString(value(this));
    }

    /**
     * Returns the value as number. Dates are converted to milliseconds since the epoch. Returns {@link Double#NaN}
     * otherwise.
     */
    @JsOverlay
    public final double asNumber() {
        return Values.asNumber(value(this));
    }

    /** Returns the value as date. Numbers are interpreted as milliseconds since the epoch. Returns {@code null} otherwise. */
    @JsOverlay
    public final JsDate asDate() {
        return Values.asDate(value(this));
    }

    /** Returns the index of the tick. */
    @JsOverlay
    public final int index() {
        return Js.asPropertyMap(this).getAsAny("index").asInt();
    }

    @JsOverlay
    private static Any value(Tick tick) {
        return Js.asPropertyMap(tick).getAsAny("value");
    }
}
