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
 * Capability interface for charts with a configurable legend orientation and position.
 */
public interface LegendLayoutSupport<E extends ChartElement, B extends TypedBuilder<E, B>>
        extends TypedBuilder<E, B>, IsElement<E> {

    /** Sets the orientation of the legend. */
    default B legendOrientation(LegendOrientation orientation) {
        element().legendOrientation = orientation.name().toLowerCase();
        return that();
    }

    /** Sets the position of the legend relative to the chart. */
    default B legendPosition(LegendPosition position) {
        element().legendPosition = position.name().toLowerCase();
        return that();
    }
}
