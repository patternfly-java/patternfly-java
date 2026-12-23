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

import org.jboss.elemento.IsElement;
import org.jboss.elemento.TypedBuilder;

import elemental2.core.JsArray;

/**
 * Capability interface for charts with a legend.
 */
public interface LegendSupport<E extends ChartElement, B extends TypedBuilder<E, B>> extends LegendLayoutSupport<E, B> {

    /** Sets the legend entries using the given names. */
    default B legendData(String... names) {
        JsArray<LegendData> array = new JsArray<>();
        if (names != null) {
            for (String name : names) {
                array.push(LegendData.legendData(name));
            }
        }
        element().legendData = array;
        return that();
    }

    /** Sets the legend entries. */
    default B legendData(LegendData... legend) {
        element().legendData = legend != null ? JsArray.of(legend) : new JsArray<>();
        return that();
    }
}
