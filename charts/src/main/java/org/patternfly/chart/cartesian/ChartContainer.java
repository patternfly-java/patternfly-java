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

import java.util.function.Function;

import org.patternfly.chart.BaseChart;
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
 * <p>
 * A container with type {@link ChartContainerType#voronoiCursor voronoiCursor} and {@link #legendTooltip()} shows the
 * values of all series at the hovered x value in a tooltip that uses the legend of the chart.
 *
 * @see <a href="https://www.patternfly.org/charts/about-charts">PatternFly charts</a>
 */
public class ChartContainer extends BaseChart<ChartContainerElement, ChartContainer> implements
        LabelsSupport<ChartContainerElement, ChartContainer, Data>,
        SizeSupport<ChartContainerElement, ChartContainer> {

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
        super(ChartType.ChartContainer, Js.uncheckedCast(createHtmlElement(TAG, ChartContainerElement.class)));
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

    /** Sets the dimension of the cursor line. Used by the types {@code cursor} and {@code voronoiCursor}. */
    public ChartContainer cursorDimension(Dimension dimension) {
        element().setAttribute("cursor-dimension", dimension.name());
        return this;
    }

    /**
     * Shows the tooltip as legend tooltip: a tooltip with the legend entries of the chart and the values returned by the
     * labels function. The title of the tooltip is the x value of the hovered data point. Link the legend entries to the
     * series using {@link org.patternfly.chart.LegendData#legendData(String, String)} and
     * {@link ChartArea#name(String)}.
     */
    public ChartContainer legendTooltip() {
        element().setAttribute("legend-tooltip", true);
        return this;
    }

    /** Shows the tooltip as legend tooltip with a title returned by the given function. */
    public ChartContainer legendTooltip(Function<Data, String> title) {
        element().legendTooltipTitle = datum -> title.apply(Js.cast(datum));
        return legendTooltip();
    }

    /** Lets the tooltips follow the mouse. */
    public ChartContainer mouseFollowTooltips() {
        element().setAttribute("mouse-follow-tooltips", true);
        return this;
    }

    /** Sets the dimension used to find the data points nearest to the mouse. Used by the types with voronoi. */
    public ChartContainer voronoiDimension(Dimension dimension) {
        element().setAttribute("voronoi-dimension", dimension.name());
        return this;
    }

    /**
     * Moves the tooltip to the center of a range bar, a bar from {@code y0} to {@code y}, so that the pointer appears
     * centered.
     */
    public ChartContainer tooltipCenterOnRange() {
        element().setAttribute("tooltip-center-on-range", true);
        return this;
    }

    /** Moves the tooltip vertically by the given number of pixels. */
    public ChartContainer tooltipDy(double dy) {
        element().setAttribute("tooltip-dy", dy);
        return this;
    }

    /** Moves the text of the tooltip horizontally by the given number of pixels, for example to left-align the text. */
    public ChartContainer tooltipLabelDx(double dx) {
        element().setAttribute("tooltip-label-dx", dx);
        return this;
    }

    /** Sets the alignment of the text of the tooltip, for example {@link TextAnchor#start start} for left-aligned text. */
    public ChartContainer tooltipLabelTextAnchor(TextAnchor textAnchor) {
        element().setAttribute("tooltip-label-text-anchor", textAnchor.name());
        return this;
    }

    /** Sets the position of the tooltip relative to the data point. */
    public ChartContainer tooltipOrientation(LabelOrientation orientation) {
        element().setAttribute("tooltip-orientation", orientation.name());
        return this;
    }

    /** Sets the dimension in which the user can zoom and pan. Used by the type {@code zoom}. */
    public ChartContainer zoomDimension(Dimension dimension) {
        element().setAttribute("zoom-dimension", dimension.name());
        return this;
    }

    /** Sets the padding in pixels around the data area in which the mouse still activates the tooltips. */
    public ChartContainer voronoiPadding(double padding) {
        element().setAttribute("voronoi-padding", padding);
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
