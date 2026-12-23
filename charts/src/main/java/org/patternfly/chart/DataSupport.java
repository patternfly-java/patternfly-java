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
 * Capability interface for charts with a list of data points.
 *
 * @param <E> the type of the chart element
 * @param <B> the type of the chart (builder)
 */
public interface DataSupport<E extends DataElement, B extends TypedBuilder<E, B>> extends TypedBuilder<E, B>, IsElement<E> {

    /** Sets the data points. */
    default B data(Data... data) {
        element().data = data != null ? JsArray.of(data) : new JsArray<>();
        return that();
    }

    /** Returns the data points. */
    default JsArray<Data> data() {
        return element().data;
    }
}
