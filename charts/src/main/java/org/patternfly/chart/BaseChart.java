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
import org.jboss.elemento.ElementClassListMethods;
import org.jboss.elemento.ElementConsumerMethods;
import org.jboss.elemento.ElementContainerMethods;
import org.jboss.elemento.ElementEventMethods;
import org.jboss.elemento.ElementIdMethods;
import org.jboss.elemento.ElementQueryMethods;
import org.jboss.elemento.HTMLElementAttributeMethods;
import org.jboss.elemento.HTMLElementDataMethods;
import org.jboss.elemento.HTMLElementStyleMethods;
import org.jboss.elemento.HTMLElementVisibilityMethods;
import org.jboss.elemento.TypedBuilder;
import org.patternfly.core.OuiaSupport;

import elemental2.dom.Element;
import elemental2.dom.HTMLElement;
import jsinterop.base.Js;

import static java.util.Objects.requireNonNull;

/**
 * Base class for all charts. It only provides the element plumbing and OUIA support. Chart specific features like size,
 * legend, theme, title, labels, and ARIA are provided by capability interfaces such as {@link SizeSupport},
 * {@link LegendSupport}, {@link ThemeSupport}, {@link TitleSupport}, {@link LabelsSupport}, and {@link AriaSupport}. Each
 * chart implements only the interfaces supported by its PatternFly React counterpart.
 * <p>
 * Without an explicit {@linkplain SizeSupport#width(int) width}, a chart adapts its width to the width of its container.
 *
 * @param <E> the type of the chart element
 * @param <B> the type of the chart (builder)
 */
public abstract class BaseChart<E extends ChartElement, B extends TypedBuilder<E, B>> implements
        ChartComponent,
        OuiaSupport<E, B>,
        ElementAttributeMethods<E, B>,
        ElementClassListMethods<E, B>,
        ElementConsumerMethods<E, B>,
        ElementContainerMethods<E, B>,
        ElementEventMethods<E, B>,
        ElementIdMethods<E, B>,
        ElementQueryMethods<E>,
        HTMLElementAttributeMethods<E, B>,
        HTMLElementDataMethods<E, B>,
        HTMLElementStyleMethods<E, B>,
        HTMLElementVisibilityMethods<E, B> {

    // ------------------------------------------------------ instance

    private final ChartType chartType;
    private final E element;

    protected BaseChart(ChartType chartType, E element) {
        this.chartType = requireNonNull(chartType, "chart type required");
        this.element = Js.uncheckedCast(requireNonNull(element, "element required"));
        initOuia();
    }

    @Override
    public String ouiaComponentType() {
        return chartType.chartName;
    }

    @Override
    public ChartType chartType() {
        return chartType;
    }

    @Override
    public E element() {
        return element;
    }

    // ------------------------------------------------------ internal

    /**
     * Removes the children with the same tag as the given element and appends the element. Used for children that a chart
     * has at most once, like a container or a custom axis.
     */
    protected void replaceChild(HTMLElement child) {
        for (Element current = element.firstElementChild; current != null; ) {
            Element next = current.nextElementSibling;
            if (child.tagName.equalsIgnoreCase(current.tagName)) {
                element.removeChild(current);
            }
            current = next;
        }
        element.appendChild(child);
    }
}
