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
package org.patternfly.chart.bullet;

import org.patternfly.chart.AriaSupport;
import org.patternfly.chart.BaseChart;
import org.patternfly.chart.ChartType;
import org.patternfly.chart.Domain;
import org.patternfly.chart.LabelsSupport;
import org.patternfly.chart.LegendData;
import org.patternfly.chart.LegendLayoutSupport;
import org.patternfly.chart.SizeSupport;
import org.patternfly.chart.ThemeSupport;
import org.patternfly.chart.TitleSupport;

import elemental2.core.JsArray;
import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;
import static org.patternfly.chart.LegendData.legendData;

/**
 * A bullet chart compares a primary measure against qualitative ranges and comparative measures, for example to show
 * progress toward a goal.
 *
 * @see <a href="https://www.patternfly.org/charts/bullet-chart">https://www.patternfly.org/charts/bullet-chart</a>
 */
public class ChartBullet extends BaseChart<ChartBulletElement, ChartBullet> implements
        AriaSupport<ChartBulletElement, ChartBullet>,
        LabelsSupport<ChartBulletElement, ChartBullet, BulletData>,
        LegendLayoutSupport<ChartBulletElement, ChartBullet>,
        SizeSupport<ChartBulletElement, ChartBullet>,
        ThemeSupport<ChartBulletElement, ChartBullet>,
        TitleSupport<ChartBulletElement, ChartBullet> {

    // ------------------------------------------------------ factory

    public static ChartBullet chartBullet() {
        return new ChartBullet();
    }

    // ------------------------------------------------------ instance

    ChartBullet() {
        super(ChartType.ChartBullet, Js.uncheckedCast(createHtmlElement("pfj-chart-bullet", ChartBulletElement.class)));
    }

    // ------------------------------------------------------ builder

    public ChartBullet comparativeErrorMeasureData(BulletData... data) {
        element().comparativeErrorMeasureData = bulletData(data);
        return this;
    }

    public ChartBullet comparativeErrorMeasureLegendData(String... names) {
        element().comparativeErrorMeasureLegendData = legend(names);
        return this;
    }

    public ChartBullet comparativeErrorMeasureLegendData(LegendData... legend) {
        element().comparativeErrorMeasureLegendData = legend(legend);
        return this;
    }

    public ChartBullet comparativeWarningMeasureData(BulletData... data) {
        element().comparativeWarningMeasureData = bulletData(data);
        return this;
    }

    public ChartBullet comparativeWarningMeasureLegendData(String... names) {
        element().comparativeWarningMeasureLegendData = legend(names);
        return this;
    }

    public ChartBullet comparativeWarningMeasureLegendData(LegendData... legend) {
        element().comparativeWarningMeasureLegendData = legend(legend);
        return this;
    }

    public ChartBullet invert() {
        element().setAttribute("invert", true);
        return this;
    }

    /**
     * Sets the maximum value of the bullet chart, for example {@code maxDomain(Domain.y(100))}. Only the y value is used,
     * since the bullet chart sets the x domain itself.
     */
    public ChartBullet maxDomain(Domain maxDomain) {
        element().maxDomain = maxDomain;
        return this;
    }

    /**
     * Sets the minimum value of the bullet chart, for example {@code minDomain(Domain.y(0))}. Only the y value is used,
     * since the bullet chart sets the x domain itself.
     */
    public ChartBullet minDomain(Domain minDomain) {
        element().minDomain = minDomain;
        return this;
    }

    public ChartBullet primaryDotMeasureData(BulletData... data) {
        element().primaryDotMeasureData = bulletData(data);
        return this;
    }

    public ChartBullet primaryDotMeasureLegendData(String... names) {
        element().primaryDotMeasureLegendData = legend(names);
        return this;
    }

    public ChartBullet primaryDotMeasureLegendData(LegendData... legend) {
        element().primaryDotMeasureLegendData = legend(legend);
        return this;
    }

    public ChartBullet primarySegmentedMeasureData(BulletData... data) {
        element().primarySegmentedMeasureData = bulletData(data);
        return this;
    }

    public ChartBullet primarySegmentedMeasureLegendData(String... names) {
        element().primarySegmentedMeasureLegendData = legend(names);
        return this;
    }

    public ChartBullet primarySegmentedMeasureLegendData(LegendData... legend) {
        element().primarySegmentedMeasureLegendData = legend(legend);
        return this;
    }

    public ChartBullet qualitativeRangeData(BulletData... data) {
        element().qualitativeRangeData = bulletData(data);
        return this;
    }

    public ChartBullet qualitativeRangeLegendData(String... names) {
        element().qualitativeRangeLegendData = legend(names);
        return this;
    }

    public ChartBullet qualitativeRangeLegendData(LegendData... legend) {
        element().qualitativeRangeLegendData = legend(legend);
        return this;
    }

    @Override
    public ChartBullet that() {
        return this;
    }

    // ------------------------------------------------------ internal

    private static JsArray<BulletData> bulletData(BulletData... data) {
        return data != null ? JsArray.of(data) : new JsArray<>();
    }

    private static JsArray<LegendData> legend(String... names) {
        JsArray<LegendData> array = new JsArray<>();
        if (names != null) {
            for (String name : names) {
                array.push(legendData(name));
            }
        }
        return array;
    }

    private static JsArray<LegendData> legend(LegendData... legend) {
        return legend != null ? JsArray.of(legend) : new JsArray<>();
    }
}
