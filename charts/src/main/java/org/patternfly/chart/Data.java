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

    /**
     * Creates a named data point of a box plot with a string x value. The values are the list of values the box plot
     * summarizes (the y value of the data point). Without values, the box plot shows no data for this x value.
     */
    @JsOverlay
    public static Data boxPlot(String x, double[] values, String name) {
        JsArray<Object> y = new JsArray<>();
        if (values == null || values.length == 0) {
            y.push((Object) null);
        } else {
            for (double value : values) {
                y.push(value);
            }
        }
        return create(x, y, name);
    }

    /**
     * Creates a named data point of a range with a numeric x value, for example the start and end of an alert in a
     * timeline of horizontal bars.
     */
    @JsOverlay
    public static Data range(double x, JsDate y0, JsDate y, String name) {
        Data data = create(x, y, name);
        Js.asPropertyMap(data).set("y0", y0);
        return data;
    }

    // ------------------------------------------------------ api

    /**
     * Returns the x value as string. Numbers and dates are converted to their string representation. Returns {@code null}
     * if there's no x value.
     */
    @JsOverlay
    public final String xAsString() {
        return Values.asString(x(this));
    }

    /**
     * Returns the x value as number. Dates are converted to milliseconds since the epoch. Returns {@link Double#NaN} if the x
     * value is missing or not a number.
     */
    @JsOverlay
    public final double xAsNumber() {
        return Values.asNumber(x(this));
    }

    /**
     * Returns the x value as date. Numbers are interpreted as milliseconds since the epoch. Returns {@code null} if the x
     * value is missing or neither a date nor a number.
     */
    @JsOverlay
    public final JsDate xAsDate() {
        return Values.asDate(x(this));
    }

    /** Returns the y value, or {@link Double#NaN} if the y value isn't a number, for example the values of a box plot. */
    @JsOverlay
    public final double y() {
        return number(this, "y");
    }

    /** Returns the y value as date. Numbers are interpreted as milliseconds since the epoch. Returns {@code null} otherwise. */
    @JsOverlay
    public final JsDate yAsDate() {
        return Values.asDate(Js.asPropertyMap(this).getAsAny("y"));
    }

    /**
     * Returns the start value of a range as date, for example the start of an alert. Numbers are interpreted as
     * milliseconds since the epoch. Returns {@code null} if there's no start value.
     */
    @JsOverlay
    public final JsDate y0AsDate() {
        return Values.asDate(Js.asPropertyMap(this).getAsAny("y0"));
    }

    /** Returns the maximum value of a box plot data point, or {@link Double#NaN} for other data points. */
    @JsOverlay
    public final double max() {
        return number(this, "_max");
    }

    /** Returns the median of a box plot data point, or {@link Double#NaN} for other data points. */
    @JsOverlay
    public final double median() {
        return number(this, "_median");
    }

    /** Returns the minimum value of a box plot data point, or {@link Double#NaN} for other data points. */
    @JsOverlay
    public final double min() {
        return number(this, "_min");
    }

    /** Returns the first quartile of a box plot data point, or {@link Double#NaN} for other data points. */
    @JsOverlay
    public final double q1() {
        return number(this, "_q1");
    }

    /** Returns the third quartile of a box plot data point, or {@link Double#NaN} for other data points. */
    @JsOverlay
    public final double q3() {
        return number(this, "_q3");
    }

    /**
     * Returns whether this data point has the statistics of a box plot. The charts add the statistics to the data points
     * passed to labels functions.
     */
    @JsOverlay
    public final boolean isBoxPlot() {
        return !Double.isNaN(median());
    }

    /**
     * Returns the name of the series of this data point, or {@code null} if the series has no name. The charts add the
     * child name to the data points passed to labels functions.
     */
    @JsOverlay
    public final String childName() {
        Any childName = Js.asPropertyMap(this).getAsAny("childName");
        return childName != null ? childName.asString() : null;
    }

    /** Returns the name or {@code null} if this data point has no name. */
    @JsOverlay
    public final String name() {
        Any name = Js.asPropertyMap(this).getAsAny("name");
        return name != null ? name.asString() : null;
    }

    // ------------------------------------------------------ internal

    @JsOverlay
    private static Data create(Object x, Object y, String name) {
        JsPropertyMap<Object> map = JsPropertyMap.of("x", x, "y", y);
        if (name != null) {
            map.set("name", name);
        }
        return Js.cast(map);
    }

    @JsOverlay
    private static double number(Data data, String key) {
        Any value = Js.asPropertyMap(data).getAsAny(key);
        return value != null && "number".equals(Js.typeof(value)) ? value.asDouble() : Double.NaN;
    }

    @JsOverlay
    private static Any x(Data data) {
        return Js.asPropertyMap(data).getAsAny("x");
    }
}
