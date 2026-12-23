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

import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * A text label, for example a caption inside a {@link ChartContainer}.
 *
 * @see <a href="https://www.patternfly.org/charts/about-charts">PatternFly charts</a>
 */
public class ChartLabel extends BaseChart<ChartElement, ChartLabel> {

    // ------------------------------------------------------ factory

    public static ChartLabel chartLabel(String text) {
        return new ChartLabel(text);
    }

    // ------------------------------------------------------ instance

    ChartLabel(String text) {
        super(ChartType.ChartLabel, Js.uncheckedCast(createHtmlElement("pfj-chart-label", ChartElement.class)));
        element().setOrRemoveAttribute("text", text);
    }

    // ------------------------------------------------------ builder

    /** Moves the label horizontally by the given number of pixels. */
    public ChartLabel dx(double dx) {
        element().setAttribute("dx", dx);
        return this;
    }

    /** Moves the label vertically by the given number of pixels. */
    public ChartLabel dy(double dy) {
        element().setAttribute("dy", dy);
        return this;
    }

    @Override
    public ChartLabel that() {
        return this;
    }
}
