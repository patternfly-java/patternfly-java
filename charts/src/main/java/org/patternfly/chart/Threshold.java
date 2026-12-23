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

/** A threshold of a donut utilization chart: the value at which the color of the utilization changes. */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class Threshold {

    @JsOverlay
    public static Threshold threshold(double value) {
        Threshold threshold = new Threshold();
        threshold.value = value;
        return threshold;
    }

    @JsOverlay
    public static Threshold threshold(double value, String color) {
        Threshold threshold = new Threshold();
        threshold.value = value;
        threshold.color = color;
        return threshold;
    }

    public double value;
    public String color;
}
