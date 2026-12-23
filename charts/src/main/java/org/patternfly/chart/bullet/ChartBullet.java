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
import org.patternfly.chart.ConstrainToVisibleAreaSupport;
import org.patternfly.chart.Domain;
import org.patternfly.chart.InvertSupport;
import org.patternfly.chart.LabelsSupport;
import org.patternfly.chart.LegendData;
import org.patternfly.chart.LegendItemsPerRowSupport;
import org.patternfly.chart.LegendLayoutSupport;
import org.patternfly.chart.PaddingSupport;
import org.patternfly.chart.SizeSupport;
import org.patternfly.chart.ThemeSupport;
import org.patternfly.chart.TitleSupport;
import org.patternfly.chart.cartesian.ChartAxis;

import elemental2.core.JsArray;
import jsinterop.base.Js;

import static org.jboss.elemento.Elements.createHtmlElement;

/**
 * A bullet chart compares a primary measure against qualitative ranges and comparative measures, for example to show
 * progress toward a goal.
 * <p>
 * Add a {@link ChartAxis} to customize the ticks of the bullet chart, for example with {@link ChartAxis#tickValues(double...)}.
 * To group several bullet charts, add them to a {@link org.patternfly.chart.cartesian.ChartContainer} with a fixed height
 * and width, and give each bullet chart a top padding that places it below the previous one. Grouped bullet charts render
 * into the container. Use {@link #groupTitle(String)} on the first one for a title above the group.
 * <p>
 * {@snippet :
 * import static org.patternfly.chart.Domain.y;
 * import static org.patternfly.chart.bullet.BulletData.bulletData;
 * import static org.patternfly.chart.bullet.ChartBullet.chartBullet;
 * import static org.patternfly.chart.cartesian.ChartAxis.chartAxis;
 *
 * ChartBullet chart = chartBullet()
 *         .ariaTitle("Bullet chart example")
 *         .primarySegmentedMeasureData(bulletData("Measure", 60))
 *         .qualitativeRangeData(bulletData("Range", 50), bulletData("Range", 75))
 *         .maxDomain(y(150))
 *         .addAxis(chartAxis().tickValues(0, 75, 150))
 *         .height(150)
 *         .width(600);
 *}
 *
 * @see <a href="https://www.patternfly.org/charts/bullet-chart">PatternFly bullet chart</a>
 */
public class ChartBullet extends BaseChart<ChartBulletElement, ChartBullet> implements
        AriaSupport<ChartBulletElement, ChartBullet>,
        ConstrainToVisibleAreaSupport<ChartBulletElement, ChartBullet>,
        InvertSupport<ChartBulletElement, ChartBullet>,
        LabelsSupport<ChartBulletElement, ChartBullet, BulletData>,
        LegendItemsPerRowSupport<ChartBulletElement, ChartBullet>,
        LegendLayoutSupport<ChartBulletElement, ChartBullet>,
        PaddingSupport<ChartBulletElement, ChartBullet>,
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

    // ------------------------------------------------------ add

    /** Adds an axis to customize the ticks of the bullet chart. Replaces an axis added before. */
    public ChartBullet addAxis(ChartAxis axis) {
        return add(axis);
    }

    /** Adds an axis to customize the ticks of the bullet chart. Replaces an axis added before. */
    public ChartBullet add(ChartAxis axis) {
        replaceChild(axis.element());
        return this;
    }

    // ------------------------------------------------------ builder

    /** Sets the thickness of the bars in pixels, for example the height of the bars of a horizontal bullet chart. */
    public ChartBullet bulletSize(int size) {
        element().setAttribute("bullet-size", size);
        return this;
    }

    /** Sets the data points of the comparative error measures, for example an error limit. */
    public ChartBullet comparativeErrorMeasureData(BulletData... data) {
        element().comparativeErrorMeasureData = bulletData(data);
        return this;
    }

    /** Sets the legend entries of the comparative error measures using the given names. */
    public ChartBullet comparativeErrorMeasureLegendData(String... names) {
        element().comparativeErrorMeasureLegendData = LegendData.legend(names);
        return this;
    }

    /** Sets the legend entries of the comparative error measures. */
    public ChartBullet comparativeErrorMeasureLegendData(LegendData... legend) {
        element().comparativeErrorMeasureLegendData = LegendData.legend(legend);
        return this;
    }

    /** Sets the data points of the comparative warning measures, for example a warning limit. */
    public ChartBullet comparativeWarningMeasureData(BulletData... data) {
        element().comparativeWarningMeasureData = bulletData(data);
        return this;
    }

    /** Sets the legend entries of the comparative warning measures using the given names. */
    public ChartBullet comparativeWarningMeasureLegendData(String... names) {
        element().comparativeWarningMeasureLegendData = LegendData.legend(names);
        return this;
    }

    /** Sets the legend entries of the comparative warning measures. */
    public ChartBullet comparativeWarningMeasureLegendData(LegendData... legend) {
        element().comparativeWarningMeasureLegendData = LegendData.legend(legend);
        return this;
    }

    /** Sets the subtitle of a group of bullet charts, shown below the {@linkplain #groupTitle(String) group title}. */
    public ChartBullet groupSubTitle(String groupSubTitle) {
        element().groupSubTitle = groupSubTitle;
        return this;
    }

    /**
     * Sets the title of a group of bullet charts, shown above the bullet chart. Set it on the first bullet chart of the
     * group.
     */
    public ChartBullet groupTitle(String groupTitle) {
        element().groupTitle = groupTitle;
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

    /** Sets the data points of the primary measures shown as dots. */
    public ChartBullet primaryDotMeasureData(BulletData... data) {
        element().primaryDotMeasureData = bulletData(data);
        return this;
    }

    /** Sets the legend entries of the primary dot measures using the given names. */
    public ChartBullet primaryDotMeasureLegendData(String... names) {
        element().primaryDotMeasureLegendData = LegendData.legend(names);
        return this;
    }

    /** Sets the legend entries of the primary dot measures. */
    public ChartBullet primaryDotMeasureLegendData(LegendData... legend) {
        element().primaryDotMeasureLegendData = LegendData.legend(legend);
        return this;
    }

    /** Sets the data points of the primary measures shown as segmented bars. */
    public ChartBullet primarySegmentedMeasureData(BulletData... data) {
        element().primarySegmentedMeasureData = bulletData(data);
        return this;
    }

    /** Sets the legend entries of the primary segmented measures using the given names. */
    public ChartBullet primarySegmentedMeasureLegendData(String... names) {
        element().primarySegmentedMeasureLegendData = LegendData.legend(names);
        return this;
    }

    /** Sets the legend entries of the primary segmented measures. */
    public ChartBullet primarySegmentedMeasureLegendData(LegendData... legend) {
        element().primarySegmentedMeasureLegendData = LegendData.legend(legend);
        return this;
    }

    /** Sets the data points of the qualitative ranges, shown as bars behind the measures. */
    public ChartBullet qualitativeRangeData(BulletData... data) {
        element().qualitativeRangeData = bulletData(data);
        return this;
    }

    /** Sets the legend entries of the qualitative ranges using the given names. */
    public ChartBullet qualitativeRangeLegendData(String... names) {
        element().qualitativeRangeLegendData = LegendData.legend(names);
        return this;
    }

    /** Sets the legend entries of the qualitative ranges. */
    public ChartBullet qualitativeRangeLegendData(LegendData... legend) {
        element().qualitativeRangeLegendData = LegendData.legend(legend);
        return this;
    }

    /** Sets the position of the {@linkplain #title(String) title}. */
    public ChartBullet titlePosition(TitlePosition position) {
        element().titlePosition = position != null ? position.value : null;
        return this;
    }

    /** Shows the bullet chart vertically instead of horizontally. */
    public ChartBullet vertical() {
        element().setAttribute("horizontal", false);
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
}
