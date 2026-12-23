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

import org.jboss.elemento.ElementAttributeMethods;
import org.jboss.elemento.IsElement;
import org.jboss.elemento.TypedBuilder;

import static org.patternfly.core.Aria.desc;
import static org.patternfly.core.Aria.title;

/**
 * Capability interface for charts with an accessible title and description.
 *
 * @param <E> the type of the chart element
 * @param <B> the type of the chart (builder)
 */
public interface AriaSupport<E extends ChartElement, B extends TypedBuilder<E, B>> extends
        ElementAttributeMethods<E, B>,
        IsElement<E>,
        TypedBuilder<E, B> {

    /** Sets the accessible title of the chart. */
    default B ariaTitle(String ariaTitle) {
        return aria(title, ariaTitle);
    }

    /** Sets the accessible description of the chart. */
    default B ariaDesc(String ariaDesc) {
        return aria(desc, ariaDesc);
    }
}
