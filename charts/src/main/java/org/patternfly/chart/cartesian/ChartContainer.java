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

import org.patternfly.chart.BaseChart;
import org.patternfly.chart.ChartElement;
import org.patternfly.chart.ChartType;
import org.patternfly.chart.Data;
import org.patternfly.chart.LabelsSupport;
import org.patternfly.chart.SizeSupport;

import elemental2.dom.Element;
import elemental2.dom.HTMLElement;
import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * A chart container. Added to a chart like {@link ChartGroup}, the container handles the interactions of the chart, for
 * example tooltips with type {@link ChartContainerType#voronoi voronoi}. On its own, a container with type
 * {@link ChartContainerType#container container} renders its children, for example a {@link ChartLabel} used as caption.
 *
 * @see <a href="https://www.patternfly.org/charts/about-charts">PatternFly charts</a>
 */
public class ChartContainer extends BaseChart<ChartElement, ChartContainer> implements
        LabelsSupport<ChartElement, ChartContainer, Data>,
        SizeSupport<ChartElement, ChartContainer> {

    // ------------------------------------------------------ factory

    /** Creates a plain container. */
    public static ChartContainer chartContainer() {
        return new ChartContainer(ChartContainerType.container);
    }

    public static ChartContainer chartContainer(ChartContainerType type) {
        return new ChartContainer(type);
    }

    // ------------------------------------------------------ instance

    static final String TAG = "pfj-chart-container";
    private final ChartContainerType type;

    ChartContainer(ChartContainerType type) {
        super(ChartType.ChartContainer, Js.uncheckedCast(createHtmlElement(TAG, ChartElement.class)));
        this.type = type;
        element().setAttribute("type", type.name());
    }

    // ------------------------------------------------------ add

    public ChartContainer addLabel(ChartLabel label) {
        return add(label);
    }

    public ChartContainer add(ChartLabel label) {
        return add(label.element());
    }

    // ------------------------------------------------------ builder

    /** Keeps tooltips inside the visible area of the chart. */
    public ChartContainer constrainToVisibleArea() {
        element().setAttribute("constrain-to-visible-area", true);
        return this;
    }

    /** Sets the title of the SVG element, which is used by assistive technologies. */
    @Override
    public ChartContainer title(String title) {
        element().title = title;
        return this;
    }

    @Override
    public ChartContainer that() {
        return this;
    }

    // ------------------------------------------------------ api

    public ChartContainerType type() {
        return type;
    }

    // ------------------------------------------------------ internal

    /** Replaces the container of the given chart element, since a chart has at most one container. */
    static void replaceContainer(HTMLElement parent, ChartContainer container) {
        for (Element child = parent.firstElementChild; child != null; ) {
            Element next = child.nextElementSibling;
            if (TAG.equalsIgnoreCase(child.tagName)) {
                parent.removeChild(child);
            }
            child = next;
        }
        parent.appendChild(container.element());
    }
}
