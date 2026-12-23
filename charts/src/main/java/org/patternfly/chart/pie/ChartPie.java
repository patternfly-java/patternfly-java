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
package org.patternfly.chart.pie;

import org.patternfly.chart.AriaSupport;
import org.patternfly.chart.BaseChart;
import org.patternfly.chart.ChartType;
import org.patternfly.chart.Data;
import org.patternfly.chart.LabelsSupport;
import org.patternfly.chart.LegendSupport;
import org.patternfly.chart.SizeSupport;
import org.patternfly.chart.ThemeSupport;

import elemental2.core.JsArray;
import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * A pie chart displays proportional data as slices of a circle.
 *
 * @see <a href="https://www.patternfly.org/charts/pie-chart">https://www.patternfly.org/charts/pie-chart</a>
 */
public class ChartPie extends BaseChart<ChartPieElement, ChartPie> implements
        AriaSupport<ChartPieElement, ChartPie>,
        LabelsSupport<ChartPieElement, ChartPie, Data>,
        LegendSupport<ChartPieElement, ChartPie>,
        SizeSupport<ChartPieElement, ChartPie>,
        ThemeSupport<ChartPieElement, ChartPie> {

    // ------------------------------------------------------ factory

    public static ChartPie chartPie() {
        return new ChartPie();
    }

    // ------------------------------------------------------ instance

    ChartPie() {
        super(ChartType.ChartPie, Js.uncheckedCast(createHtmlElement("pfj-chart-pie", ChartPieElement.class)));
    }

    // ------------------------------------------------------ builder

    public ChartPie data(Data... data) {
        element().data = data != null ? JsArray.of(data) : new JsArray<>();
        return this;
    }

    public ChartPie colorScale(String... colors) {
        element().colorScale = colors != null ? JsArray.of(colors) : new JsArray<>();
        return this;
    }

    @Override
    public ChartPie that() {
        return this;
    }

    // ------------------------------------------------------ api

    public JsArray<Data> data() {
        return element().data;
    }
}
