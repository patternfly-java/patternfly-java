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

/**
 * Capability interface for charts that can invert the color scale of their thresholds, measures or ranges, for example
 * when lower values are worse.
 *
 * @param <E> the type of the chart element
 * @param <B> the type of the chart (builder)
 */
public interface InvertSupport<E extends ChartElement, B extends TypedBuilder<E, B>> extends TypedBuilder<E, B>,
        IsElement<E> {

    /** Inverts the color scale used for the thresholds, measures or ranges. */
    default B invert() {
        element().setAttribute("invert", true);
        return that();
    }
}
