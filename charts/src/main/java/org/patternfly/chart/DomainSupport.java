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
 * Capability interface for charts with configurable domain boundaries.
 *
 * @param <E> the type of the chart element
 * @param <B> the type of the chart (builder)
 */
public interface DomainSupport<E extends ChartElement, B extends TypedBuilder<E, B>> extends TypedBuilder<E, B>, IsElement<E> {

    /** Sets the domain, for example {@code domain(Range.y(0, 9))}. The domain wins over the minimum and maximum domain. */
    default B domain(Range domain) {
        element().domain = domain;
        return that();
    }

    /**
     * Sets the padding in pixels between the axes and the data, for example {@code domainPadding(Range.x(30, 25))} to keep
     * the first and last bar away from the axes.
     */
    default B domainPadding(Range domainPadding) {
        element().domainPadding = domainPadding;
        return that();
    }

    /** Sets the maximum domain values, for example {@code maxDomain(Domain.y(9))}. */
    default B maxDomain(Domain maxDomain) {
        element().maxDomain = maxDomain;
        return that();
    }

    /** Sets the minimum domain values, for example {@code minDomain(Domain.y(0))}. */
    default B minDomain(Domain minDomain) {
        element().minDomain = minDomain;
        return that();
    }
}
