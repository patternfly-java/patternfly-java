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

/** A legend entry with a name and an optional symbol. */
@JsType(isNative = true, namespace = JsPackage.GLOBAL, name = "Object")
public class LegendData {

    /** Creates a legend entry with the given name. */
    @JsOverlay
    public static LegendData legendData(String name) {
        LegendData legendData = new LegendData();
        legendData.name = name;
        return legendData;
    }

    /**
     * Creates a legend entry with the given name for the series with the given name. The child name links the legend entry
     * to the series, for example in a legend tooltip.
     */
    @JsOverlay
    public static LegendData legendData(String name, String childName) {
        LegendData legendData = legendData(name);
        legendData.childName = childName;
        return legendData;
    }

    /** Creates legend entries with the given names. */
    @JsOverlay
    public static JsArray<LegendData> legend(String... names) {
        JsArray<LegendData> array = new JsArray<>();
        if (names != null) {
            for (String name : names) {
                array.push(legendData(name));
            }
        }
        return array;
    }

    /** Collects the given legend entries in an array. */
    @JsOverlay
    public static JsArray<LegendData> legend(LegendData... legend) {
        return legend != null ? JsArray.of(legend) : new JsArray<>();
    }

    /** Sets the type of the symbol of this legend entry, for example {@code "dash"} for a dashed series. */
    @JsOverlay
    public final LegendData symbol(String type) {
        LegendDataSymbol legendDataSymbol = symbol != null ? symbol : new LegendDataSymbol();
        legendDataSymbol.type = type;
        symbol = legendDataSymbol;
        return this;
    }

    /** Sets the color of the symbol of this legend entry, for example a CSS custom property like {@code var(--my-color)}. */
    @JsOverlay
    public final LegendData symbolFill(String fill) {
        LegendDataSymbol legendDataSymbol = symbol != null ? symbol : new LegendDataSymbol();
        legendDataSymbol.fill = fill;
        symbol = legendDataSymbol;
        return this;
    }

    public String childName;
    public String name;
    public LegendDataSymbol symbol;
}
