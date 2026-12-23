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

import org.jboss.elemento.HTMLElementAttributeMethods;
import org.jboss.elemento.TypedBuilder;

/**
 * Capability interface for charts with a title and subtitle.
 *
 * @param <E> the type of the chart element
 * @param <B> the type of the chart (builder)
 */
public interface TitleSupport<E extends ChartElement, B extends TypedBuilder<E, B>> extends HTMLElementAttributeMethods<E, B> {

    /**
     * Sets the title of the chart. Overrides {@link HTMLElementAttributeMethods#title(String)}, which would set the
     * {@code title} attribute.
     */
    @Override
    default B title(String title) {
        element().title = title;
        return that();
    }

    /** Sets the subtitle of the chart. */
    default B subTitle(String subTitle) {
        element().subTitle = subTitle;
        return that();
    }
}
