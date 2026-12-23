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

import java.util.function.Function;

import org.jboss.elemento.IsElement;
import org.jboss.elemento.TypedBuilder;

import jsinterop.base.Js;

/**
 * Capability interface for charts with tooltips. The labels function receives the datum of the hovered data point and
 * returns the tooltip text.
 *
 * @param <E> the type of the chart element
 * @param <B> the type of the chart (builder)
 * @param <D> the type of the data points
 */
public interface LabelsSupport<E extends ChartElement, B extends TypedBuilder<E, B>, D>
        extends TypedBuilder<E, B>, IsElement<E> {

    /** Sets the function that returns the label (tooltip) for a data point. */
    default B labels(Function<D, String> labels) {
        // Victory passes an object with a lot more properties, but we only want the datum
        element().labels = data -> labels.apply(Js.cast(data.asPropertyMap().get("datum")));
        return that();
    }
}
