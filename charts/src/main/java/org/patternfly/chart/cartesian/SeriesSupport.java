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
package org.patternfly.chart.cartesian;

import org.jboss.elemento.IsElement;
import org.jboss.elemento.TypedBuilder;
import org.patternfly.chart.Data;

import elemental2.core.JsArray;

/**
 * Capability interface for the series of an axis-based chart: a list of data points with an optional name.
 *
 * @param <E> the type of the series element
 * @param <B> the type of the series (builder)
 */
public interface SeriesSupport<E extends SeriesElement, B extends TypedBuilder<E, B>> extends TypedBuilder<E, B>,
        IsElement<E> {

    /** Sets the data points of the series. */
    default B data(Data... data) {
        element().data = data != null ? JsArray.of(data) : new JsArray<>();
        return that();
    }

    /**
     * Sets the name of the series. Use the name to link a legend entry to the series, for example in a legend tooltip.
     * In a labels function, the name is available as {@link Data#childName()}, for example to show tooltips for some
     * series only.
     */
    default B name(String name) {
        element().setAttribute("name", name);
        return that();
    }

    /** Returns the data points of the series. */
    default JsArray<Data> data() {
        return element().data;
    }
}
