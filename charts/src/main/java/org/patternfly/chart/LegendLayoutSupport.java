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
 * Capability interface for charts with a configurable legend orientation, position, and wrapping.
 *
 * @param <E> the type of the chart element
 * @param <B> the type of the chart (builder)
 */
public interface LegendLayoutSupport<E extends ChartElement, B extends TypedBuilder<E, B>>
        extends TypedBuilder<E, B>, IsElement<E> {

    /**
     * Lets the legend wrap to several rows if it's too wide for the chart. A chart with an explicit
     * {@linkplain SizeSupport#height(int) height} grows by the height of the additional rows.
     */
    default B legendAllowWrap() {
        element().setAttribute("legend-allow-wrap", true);
        return that();
    }

    /** Sets the orientation of the legend. */
    default B legendOrientation(LegendOrientation orientation) {
        element().legendOrientation = orientation != null ? orientation.name() : null;
        return that();
    }

    /** Sets the position of the legend relative to the chart. */
    default B legendPosition(LegendPosition position) {
        element().legendPosition = position != null ? position.value : null;
        return that();
    }
}
