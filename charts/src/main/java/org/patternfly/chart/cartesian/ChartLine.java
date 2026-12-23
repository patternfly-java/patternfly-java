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
import org.patternfly.chart.ChartType;

import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * A line series: the data points connected by a line. Add it to a {@link ChartGroup}.
 *
 * @see <a href="https://www.patternfly.org/charts/line-chart">PatternFly line chart</a>
 */
public class ChartLine extends BaseChart<ChartLineElement, ChartLine> implements
        InterpolationSupport<ChartLineElement, ChartLine>,
        SeriesSupport<ChartLineElement, ChartLine>,
        StrokeDasharraySupport<ChartLineElement, ChartLine> {

    // ------------------------------------------------------ factory

    public static ChartLine chartLine() {
        return new ChartLine();
    }

    // ------------------------------------------------------ instance

    ChartLine() {
        super(ChartType.ChartLine, Js.uncheckedCast(createHtmlElement("pfj-chart-line", ChartLineElement.class)));
    }

    // ------------------------------------------------------ builder

    @Override
    public ChartLine that() {
        return this;
    }
}
