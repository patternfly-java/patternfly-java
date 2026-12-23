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
package org.patternfly.chart.donut;

import org.patternfly.chart.AriaSupport;
import org.patternfly.chart.BaseChart;
import org.patternfly.chart.ChartType;
import org.patternfly.chart.ColorScaleSupport;
import org.patternfly.chart.ConstrainToVisibleAreaSupport;
import org.patternfly.chart.Data;
import org.patternfly.chart.DataSupport;
import org.patternfly.chart.LabelsSupport;
import org.patternfly.chart.LegendSupport;
import org.patternfly.chart.PaddingSupport;
import org.patternfly.chart.SizeSupport;
import org.patternfly.chart.SubTitlePositionSupport;
import org.patternfly.chart.ThemeSupport;
import org.patternfly.chart.TitleSupport;

import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * A donut chart displays proportional data as segments of a ring, with an optional title and subtitle in the center.
 *
 * @see <a href="https://www.patternfly.org/charts/donut-chart">https://www.patternfly.org/charts/donut-chart</a>
 */
public class ChartDonut extends BaseChart<ChartDonutElement, ChartDonut> implements
        AriaSupport<ChartDonutElement, ChartDonut>,
        ColorScaleSupport<ChartDonutElement, ChartDonut>,
        ConstrainToVisibleAreaSupport<ChartDonutElement, ChartDonut>,
        DataSupport<ChartDonutElement, ChartDonut>,
        LabelsSupport<ChartDonutElement, ChartDonut, Data>,
        LegendSupport<ChartDonutElement, ChartDonut>,
        PaddingSupport<ChartDonutElement, ChartDonut>,
        SizeSupport<ChartDonutElement, ChartDonut>,
        SubTitlePositionSupport<ChartDonutElement, ChartDonut>,
        ThemeSupport<ChartDonutElement, ChartDonut>,
        TitleSupport<ChartDonutElement, ChartDonut> {

    // ------------------------------------------------------ factory

    public static ChartDonut chartDonut() {
        return new ChartDonut();
    }

    // ------------------------------------------------------ instance

    ChartDonut() {
        super(ChartType.ChartDonut, Js.uncheckedCast(createHtmlElement("pfj-chart-donut", ChartDonutElement.class)));
    }

    // ------------------------------------------------------ builder

    @Override
    public ChartDonut that() {
        return this;
    }
}
