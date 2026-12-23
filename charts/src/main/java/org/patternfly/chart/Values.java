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
import jsinterop.base.Any;
import jsinterop.base.Js;

/** Conversions of chart values that are a string, a number, or a date. */
final class Values {

    static String asString(Any value) {
        if (value == null) {
            return null;
        }
        return "string".equals(Js.typeof(value)) ? value.asString() : String.valueOf((Object) value);
    }

    static double asNumber(Any value) {
        if (value instanceof JsDate) {
            return Js.<JsDate>cast(value).getTime();
        } else if ("number".equals(Js.typeof(value))) {
            return value.asDouble();
        }
        return Double.NaN;
    }

    static JsDate asDate(Any value) {
        if (value instanceof JsDate) {
            return Js.cast(value);
        } else if ("number".equals(Js.typeof(value))) {
            return new JsDate(value.asDouble());
        }
        return null;
    }

    private Values() {
    }
}
