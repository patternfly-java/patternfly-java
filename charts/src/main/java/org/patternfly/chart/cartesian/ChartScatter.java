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
 * A scatter series: one symbol per data point. Add it to a {@link ChartGroup}. To show the data points of a line or area,
 * add a group of scatter series and a group of lines or areas with the same data to the {@link Chart}.
 *
 * @see <a href="https://www.patternfly.org/charts/scatter-chart">PatternFly scatter chart</a>
 */
public class ChartScatter extends BaseChart<ChartScatterElement, ChartScatter> implements
        SeriesSupport<ChartScatterElement, ChartScatter> {

    // ------------------------------------------------------ factory

    public static ChartScatter chartScatter() {
        return new ChartScatter();
    }

    // ------------------------------------------------------ instance

    ChartScatter() {
        super(ChartType.ChartScatter, Js.uncheckedCast(createHtmlElement("pfj-chart-scatter", ChartScatterElement.class)));
    }

    // ------------------------------------------------------ builder

    @Override
    public ChartScatter that() {
        return this;
    }
}
