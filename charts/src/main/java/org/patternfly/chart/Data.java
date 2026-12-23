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
 * A data point with an x and a y value and an optional name. The x value is either a string (categories), a number, or a
 * date. Use the typed factory methods to create data points and the typed getters to read them, for example in a
 * {@linkplain LabelsSupport#labels(java.util.function.Function) labels} function.
 * <p>
 * The data point doesn't declare the kind of scale. If the x values are dates or numbers, declare the scale on the chart
 * or axis.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class Data {

    // ------------------------------------------------------ factory

    /** Creates a data point with a string x value. */
    @JsOverlay
    public static Data data(String x, double y) {
        return create(x, y, null);
    }

    /** Creates a named data point with a string x value. */
    @JsOverlay
    public static Data data(String x, double y, String name) {
        return create(x, y, name);
    }

    /** Creates a data point with a numeric x value. */
    @JsOverlay
    public static Data data(double x, double y) {
        return create(x, y, null);
    }

    /** Creates a named data point with a numeric x value. */
    @JsOverlay
    public static Data data(double x, double y, String name) {
        return create(x, y, name);
    }

    /** Creates a data point with a date x value. */
    @JsOverlay
    public static Data data(JsDate x, double y) {
        return create(x, y, null);
    }

    /** Creates a named data point with a date x value. */
    @JsOverlay
    public static Data data(JsDate x, double y, String name) {
        return create(x, y, name);
    }

    @JsOverlay
    private static Data create(Object x, double y, String name) {
        JsPropertyMap<Object> map = JsPropertyMap.of("x", x, "y", y);
        if (name != null) {
            map.set("name", name);
        }
        return Js.cast(map);
    }

    // ------------------------------------------------------ api

    /**
     * Returns the x value as string. Numbers and dates are converted to their string representation. Returns {@code null}
     * if there's no x value.
     */
    @JsOverlay
    public final String xAsString() {
        Any x = x(this);
        if (x == null) {
            return null;
        }
        return "string".equals(Js.typeof(x)) ? x.asString() : String.valueOf((Object) x);
    }

    /**
     * Returns the x value as number. Dates are converted to milliseconds since the epoch. Returns {@link Double#NaN} if the x
     * value is missing or not a number.
     */
    @JsOverlay
    public final double xAsNumber() {
        Any x = x(this);
        if (x instanceof JsDate) {
            return Js.<JsDate>cast(x).getTime();
        } else if ("number".equals(Js.typeof(x))) {
            return x.asDouble();
        }
        return Double.NaN;
    }

    /**
     * Returns the x value as date. Numbers are interpreted as milliseconds since the epoch. Returns {@code null} if the x
     * value is missing or neither a date nor a number.
     */
    @JsOverlay
    public final JsDate xAsDate() {
        Any x = x(this);
        if (x instanceof JsDate) {
            return Js.cast(x);
        } else if ("number".equals(Js.typeof(x))) {
            return new JsDate(x.asDouble());
        }
        return null;
    }

    /** Returns the y value. */
    @JsOverlay
    public final double y() {
        return Js.asPropertyMap(this).getAsAny("y").asDouble();
    }

    /** Returns the name or {@code null} if this data point has no name. */
    @JsOverlay
    public final String name() {
        Any name = Js.asPropertyMap(this).getAsAny("name");
        return name != null ? name.asString() : null;
    }

    @JsOverlay
    private static Any x(Data data) {
        return Js.asPropertyMap(data).getAsAny("x");
    }
}
