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
import org.patternfly.chart.ChartElement;

/**
 * Capability interface for lines with a custom pattern of dashes and gaps: lines and thresholds.
 *
 * @param <E> the type of the chart element
 * @param <B> the type of the chart (builder)
 */
public interface StrokeDasharraySupport<E extends ChartElement, B extends TypedBuilder<E, B>> extends
        TypedBuilder<E, B>, IsElement<E> {

    /**
     * Sets the pattern of dashes and gaps of the line, for example {@code "3,3"} for a dashed line. Use
     * {@link org.patternfly.chart.LegendData#symbol(String) symbol("dash")} for the matching legend entry. {@code null}
     * restores the default.
     */
    default B strokeDasharray(String dasharray) {
        element().setOrRemoveAttribute("stroke-dasharray", dasharray);
        return that();
    }
}
