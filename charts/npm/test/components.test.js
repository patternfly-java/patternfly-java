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
import { afterEach, describe, expect, it, vi } from "vite-plus/test";
import React from "react";
import {
    Chart,
    ChartArea,
    ChartAxis,
    ChartBar,
    ChartBoxPlot,
    ChartBullet,
    ChartContainer,
    ChartDonut,
    ChartDonutThreshold,
    ChartDonutUtilization,
    ChartCursorContainer,
    ChartGroup,
    ChartLabel,
    ChartLegend,
    ChartLegendTooltip,
    ChartLine,
    ChartPie,
    ChartScatter,
    ChartStack,
    ChartThreshold,
    ChartTooltip,
    ChartVoronoiContainer,
} from "@patternfly/react-charts/victory";
import { VictoryZoomContainer } from "victory-zoom-container";
import { buildReactElement } from "../src/react-wrapper.js";
import { CONTAINER_TYPES } from "../src/components/pfj-chart-container.js";
import "../src/charts.js";

afterEach(() => {
    document.body.replaceChildren();
    vi.restoreAllMocks();
});

const create = (tag, attributes = {}) => {
    const el = document.createElement(tag);
    for (const [name, value] of Object.entries(attributes)) {
        el.setAttribute(name, value);
    }
    return el;
};

describe("sparkline", () => {
    it("builds a group with a voronoi container and an area", () => {
        const data = [
            { name: "Cats", x: "2015", y: 3 },
            { name: "Cats", x: "2016", y: 4 },
        ];
        const labels = ({ datum }) => `${datum.name}: ${datum.y}`;
        const group = create("pfj-chart-group", { height: "100", width: "400" });
        group.padding = 0;
        group.maxDomain = { y: 9 };
        const container = create("pfj-chart-container", { type: "voronoi", "constrain-to-visible-area": "" });
        container.labels = labels;
        const area = create("pfj-chart-area");
        area.data = data;
        group.append(container, area);

        const tree = buildReactElement(group);

        expect(tree.type).toBe(ChartGroup);
        expect(tree.props).toMatchObject({ height: 100, width: 400, padding: 0, maxDomain: { y: 9 } });
        expect(tree.props.containerComponent.type).toBe(ChartVoronoiContainer);
        expect(tree.props.containerComponent.props).toEqual({ labels, constrainToVisibleArea: true });
        const children = React.Children.toArray(tree.props.children);
        expect(children).toHaveLength(1);
        expect(children[0].type).toBe(ChartArea);
        expect(children[0].props.data).toBe(data);
    });
});

describe("pie and donut charts", () => {
    it("builds a pie chart with a color scale", () => {
        const pie = create("pfj-chart-pie", { "legend-position": "right" });
        pie.data = [{ x: "Cats", y: 35 }];
        pie.colorScale = ["#06c", "#4cb140"];

        const tree = buildReactElement(pie);

        expect(tree.type).toBe(ChartPie);
        expect(tree.props).toMatchObject({ legendPosition: "right", colorScale: ["#06c", "#4cb140"] });
    });

    it("builds a donut chart with title and subtitle", () => {
        const donut = create("pfj-chart-donut", { title: "100", "sub-title": "Pets" });

        const tree = buildReactElement(donut);

        expect(tree.type).toBe(ChartDonut);
        expect(tree.props).toMatchObject({ title: "100", subTitle: "Pets" });
    });

    it("nests a donut utilization inside a donut threshold", () => {
        const threshold = create("pfj-chart-donut-threshold", { "constrain-to-visible-area": "" });
        threshold.data = [{ x: "Warning at 60%", y: 60 }];
        const utilization = create("pfj-chart-donut-utilization", { title: "45%" });
        utilization.data = { x: "Storage capacity", y: 45 };
        utilization.thresholds = [{ value: 60 }];
        threshold.append(utilization);
        document.body.append(threshold);

        const tree = buildReactElement(threshold);

        expect(threshold.isRoot()).toBe(true);
        expect(utilization.isRoot()).toBe(false);
        expect(tree.type).toBe(ChartDonutThreshold);
        expect(tree.props).toMatchObject({ constrainToVisibleArea: true, data: [{ x: "Warning at 60%", y: 60 }] });
        const child = React.Children.only(tree.props.children);
        expect(child.type).toBe(ChartDonutUtilization);
        expect(child.props).toMatchObject({ title: "45%", thresholds: [{ value: 60 }] });
    });

    it("passes the color scale of donut utilization and threshold charts", () => {
        const threshold = create("pfj-chart-donut-threshold");
        threshold.colorScale = ["#06c"];
        const utilization = create("pfj-chart-donut-utilization");
        utilization.colorScale = ["#4cb140", "#f0f0f0"];
        threshold.append(utilization);

        const tree = buildReactElement(threshold);

        expect(tree.props.colorScale).toEqual(["#06c"]);
        expect(React.Children.only(tree.props.children).props.colorScale).toEqual(["#4cb140", "#f0f0f0"]);
    });
});

describe("pfj-chart-container", () => {
    it("defaults to the plain container", () => {
        const tree = buildReactElement(create("pfj-chart-container"));

        expect(tree.type).toBe(ChartContainer);
    });

    it("does not pass the type attribute as prop", () => {
        const tree = buildReactElement(create("pfj-chart-container", { type: "voronoi" }));

        expect(tree.type).toBe(ChartVoronoiContainer);
        expect(tree.props).not.toHaveProperty("type");
    });

    it("falls back to the plain container for unknown types", () => {
        const warn = vi.spyOn(console, "warn").mockImplementation(() => {});

        const tree = buildReactElement(create("pfj-chart-container", { type: "bogus" }));

        expect(tree.type).toBe(ChartContainer);
        expect(warn).toHaveBeenCalledOnce();
    });

    it("uses the observed width as root only if it has a height", () => {
        const container = create("pfj-chart-container");
        document.body.append(container);
        container._onResize(400);
        expect(container.reactProps().width).toBeUndefined();

        container.height = 100;
        expect(container.reactProps().width).toBe(400);
    });

    it("renders a root without dimensions non-responsive to avoid an invalid viewBox", () => {
        const container = create("pfj-chart-container");
        document.body.append(container);
        expect(container.reactProps().responsive).toBe(false);

        container.height = 100;
        expect(container.reactProps().responsive).toBeUndefined();
    });

    it("renders labels as children when used as root", () => {
        const container = create("pfj-chart-container");
        container.title = "CPU utilization";
        container.append(create("pfj-chart-label", { text: "CPU utilization", dy: "15" }));

        const tree = buildReactElement(container);

        expect(tree.type).toBe(ChartContainer);
        expect(tree.props.title).toBe("CPU utilization");
        const label = React.Children.only(tree.props.children);
        expect(label.type).toBe(ChartLabel);
        expect(label.props).toEqual({ text: "CPU utilization", dy: 15 });
    });
});

describe("area chart", () => {
    const legendData = [
        { childName: "cats", name: "Cats" },
        { childName: "dogs", name: "Dogs" },
    ];

    const areaChart = () => {
        const chart = create("pfj-chart", { "legend-position": "bottom", height: "250" });
        chart.legendData = legendData;
        const container = create("pfj-chart-container", {
            type: "voronoiCursor",
            "cursor-dimension": "x",
            "voronoi-dimension": "x",
            "voronoi-padding": "50",
            "mouse-follow-tooltips": "",
            "legend-tooltip": "",
        });
        const xAxis = create("pfj-chart-axis", { label: "Years", "fix-axis-label-height": "" });
        const yAxis = create("pfj-chart-axis", { "dependent-axis": "", "show-grid": "" });
        const group = create("pfj-chart-group");
        const cats = create("pfj-chart-area", { name: "cats", interpolation: "monotoneX" });
        cats.data = [{ x: "2015", y: 3 }];
        group.append(cats);
        chart.append(container, xAxis, yAxis, group);
        return { chart, container, xAxis, yAxis };
    };

    it("builds a chart with axes, a group of areas and a container", () => {
        const { chart } = areaChart();

        const tree = buildReactElement(chart);

        expect(tree.type).toBe(Chart);
        expect(tree.props).toMatchObject({ legendData, legendPosition: "bottom", height: 250 });
        const [xAxis, yAxis, group] = React.Children.toArray(tree.props.children);
        expect(xAxis.type).toBe(ChartAxis);
        expect(xAxis.props).toEqual({ label: "Years", fixAxisLabelHeight: true });
        expect(yAxis.props).toEqual({ dependentAxis: true, showGrid: true });
        expect(group.type).toBe(ChartGroup);
        const area = React.Children.only(group.props.children);
        expect(area.type).toBe(ChartArea);
        expect(area.props).toMatchObject({ name: "cats", interpolation: "monotoneX" });
    });

    it("maps the voronoi cursor container and its dimensions", () => {
        const { chart } = areaChart();

        const container = buildReactElement(chart).props.containerComponent;

        expect(container.type).toBe(CONTAINER_TYPES.voronoiCursor);
        expect(container.props).toMatchObject({
            cursorDimension: "x",
            voronoiDimension: "x",
            voronoiPadding: 50,
            mouseFollowTooltips: true,
        });
        expect(container.props).not.toHaveProperty("legendTooltip");
    });

    it("uses the legend data of the chart for the legend tooltip", () => {
        const { chart } = areaChart();

        const { labelComponent } = buildReactElement(chart).props.containerComponent.props;

        expect(labelComponent.type).toBe(ChartLegendTooltip);
        expect(labelComponent.props.legendData).toBe(legendData);
        expect(labelComponent.props.title({ x: "2016", y: 4 })).toBe("2016");
    });

    it("uses a custom title for the legend tooltip", () => {
        const { chart, container } = areaChart();
        container.legendTooltipTitle = (datum) => `Year ${datum.x}`;

        const { labelComponent } = buildReactElement(chart).props.containerComponent.props;

        expect(labelComponent.props.title({ x: "2016" })).toBe("Year 2016");
        expect(buildReactElement(chart).props.containerComponent.props).not.toHaveProperty("legendTooltipTitle");
    });

    it("maps the cursor container", () => {
        expect(buildReactElement(create("pfj-chart-container", { type: "cursor" })).type).toBe(ChartCursorContainer);
    });

    it("passes tick format and tick values of an axis", () => {
        const { yAxis } = areaChart();
        const tickFormat = (tick) => `${tick}%`;
        yAxis.tickFormat = tickFormat;
        yAxis.tickValues = [0, 5, 10];

        const props = buildReactElement(yAxis).props;

        expect(props.tickFormat).toBe(tickFormat);
        expect(props.tickValues).toEqual([0, 5, 10]);
    });
});

describe("line chart", () => {
    it("builds a group of lines with name and data", () => {
        const group = create("pfj-chart-group");
        const line = create("pfj-chart-line", { name: "cats" });
        line.data = [{ x: "2015", y: 1 }];
        group.append(line);

        const child = React.Children.only(buildReactElement(group).props.children);

        expect(child.type).toBe(ChartLine);
        expect(child.props).toEqual({ name: "cats", data: [{ x: "2015", y: 1 }] });
    });

    it("maps stroke-dasharray to the data style", () => {
        const line = create("pfj-chart-line", { "stroke-dasharray": "3,3" });

        const props = buildReactElement(line).props;

        expect(props.style).toEqual({ data: { strokeDasharray: "3,3" } });
        expect(props).not.toHaveProperty("strokeDasharray");
    });

    it("merges the chart style with stroke-dasharray", () => {
        const line = create("pfj-chart-line", { "stroke-dasharray": "3,3" });
        line.chartStyle = { data: { strokeWidth: 3 }, labels: { fill: "red" } };

        const props = buildReactElement(line).props;

        expect(props.style).toEqual({ data: { strokeWidth: 3, strokeDasharray: "3,3" }, labels: { fill: "red" } });
        expect(props).not.toHaveProperty("chartStyle");
    });

    it("maps the zoom container and its dimension", () => {
        const chart = create("pfj-chart");
        chart.append(create("pfj-chart-container", { type: "zoom", "zoom-dimension": "x" }));

        const container = buildReactElement(chart).props.containerComponent;

        expect(container.type).toBe(VictoryZoomContainer);
        expect(container.props).toMatchObject({ zoomDimension: "x" });
    });
});

describe("bar chart", () => {
    it("passes domain and domain padding of the chart, offset and horizontal of the group", () => {
        const chart = create("pfj-chart");
        chart.domain = { y: [0, 9] };
        chart.domainPadding = { x: [30, 25] };
        const group = create("pfj-chart-group", { offset: "11", horizontal: "" });
        const bar = create("pfj-chart-bar");
        bar.data = [{ x: "2015", y: 1 }];
        group.append(bar);
        chart.append(group);

        const tree = buildReactElement(chart);

        expect(tree.props).toMatchObject({ domain: { y: [0, 9] }, domainPadding: { x: [30, 25] } });
        const groupElement = React.Children.only(tree.props.children);
        expect(groupElement.props).toMatchObject({ offset: 11, horizontal: true });
        expect(React.Children.only(groupElement.props.children).type).toBe(ChartBar);
    });

    it("renders the labels of a bar as tooltip", () => {
        const bar = create("pfj-chart-bar", { tooltip: "", "constrain-to-visible-area": "" });
        const labels = ({ datum }) => `${datum.y}`;
        bar.labels = labels;

        const props = buildReactElement(bar).props;

        expect(props.labels).toBe(labels);
        expect(props.labelComponent.type).toBe(ChartTooltip);
        expect(props.labelComponent.props).toEqual({ constrainToVisibleArea: true });
        expect(props).not.toHaveProperty("tooltip");
        expect(props).not.toHaveProperty("constrainToVisibleArea");
    });

    it("keeps plain labels without the tooltip attribute", () => {
        const bar = create("pfj-chart-bar");
        bar.labels = () => "label";

        expect(buildReactElement(bar).props).not.toHaveProperty("labelComponent");
    });
});

describe("stack chart", () => {
    it("builds a stack of bars inside a chart", () => {
        const chart = create("pfj-chart");
        const stack = create("pfj-chart-stack", { horizontal: "" });
        stack.domainPadding = { x: [10, 2] };
        const bar = create("pfj-chart-bar");
        bar.data = [{ x: "2015", y: 1 }];
        stack.append(bar);
        chart.append(create("pfj-chart-axis", { "fix-label-overlap": "" }), stack);

        const [axis, stackElement] = React.Children.toArray(buildReactElement(chart).props.children);

        expect(axis.props).toEqual({ fixLabelOverlap: true });
        expect(stackElement.type).toBe(ChartStack);
        expect(stackElement.props).toMatchObject({ horizontal: true, domainPadding: { x: [10, 2] } });
        expect(React.Children.only(stackElement.props.children).type).toBe(ChartBar);
    });

    it("stacks areas", () => {
        const stack = create("pfj-chart-stack");
        stack.append(create("pfj-chart-area", { name: "cats" }), create("pfj-chart-area", { name: "dogs" }));

        const children = React.Children.toArray(buildReactElement(stack).props.children);

        expect(children.map((child) => child.type)).toEqual([ChartArea, ChartArea]);
    });
});

describe("scatter chart", () => {
    it("builds a group of scatter series next to a group of lines", () => {
        const chart = create("pfj-chart");
        const scatterGroup = create("pfj-chart-group");
        const scatter = create("pfj-chart-scatter", { name: "scatter-0" });
        scatter.data = [{ x: "2015", y: 1 }];
        scatterGroup.append(scatter);
        const lineGroup = create("pfj-chart-group");
        lineGroup.append(create("pfj-chart-line", { name: "line-0" }));
        chart.append(scatterGroup, lineGroup);

        const [first, second] = React.Children.toArray(buildReactElement(chart).props.children);

        const scatterElement = React.Children.only(first.props.children);
        expect(scatterElement.type).toBe(ChartScatter);
        expect(scatterElement.props).toEqual({ name: "scatter-0", data: [{ x: "2015", y: 1 }] });
        expect(React.Children.only(second.props.children).type).toBe(ChartLine);
    });
});

describe("threshold chart", () => {
    it("maps the stroke of a threshold to the data style", () => {
        const threshold = create("pfj-chart-threshold", { stroke: "var(--blue)" });
        threshold.data = [{ x: 0, y: 4 }];

        const element = buildReactElement(threshold);

        expect(element.type).toBe(ChartThreshold);
        expect(element.props).toEqual({ data: [{ x: 0, y: 4 }], style: { data: { stroke: "var(--blue)" } } });
    });

    it("sets the items per row of the legend", () => {
        const chart = create("pfj-chart");
        chart.legendItemsPerRow = 2;

        const props = buildReactElement(chart).props;

        expect(props.legendComponent.type).toBe(ChartLegend);
        expect(props.legendComponent.props).toEqual({ itemsPerRow: 2 });
        expect(props).not.toHaveProperty("legendItemsPerRow");
    });

    it("calls the items per row function with the width of the chart", () => {
        const chart = create("pfj-chart", { width: "800" });
        chart.legendItemsPerRow = (width) => (width > 650 ? 4 : 2);

        expect(buildReactElement(chart).props.legendComponent.props.itemsPerRow).toBe(4);
        chart.setAttribute("width", "400");
        expect(buildReactElement(chart).props.legendComponent.props.itemsPerRow).toBe(2);
    });
});

describe("box plot chart", () => {
    it("passes data and label attributes of a box plot", () => {
        const chart = create("pfj-chart");
        const boxPlot = create("pfj-chart-box-plot", {
            name: "cats",
            "min-labels": "",
            "max-labels": "",
            "label-orientation": "right",
        });
        boxPlot.data = [{ x: "2015", y: [1, 2, 3, 5] }];
        chart.append(boxPlot);

        const element = React.Children.only(buildReactElement(chart).props.children);

        expect(element.type).toBe(ChartBoxPlot);
        expect(element.props).toEqual({
            name: "cats",
            minLabels: true,
            maxLabels: true,
            labelOrientation: "right",
            data: [{ x: "2015", y: [1, 2, 3, 5] }],
        });
    });
});

describe("wrapped bottom legend without padding", () => {
    it.each([
        ["pfj-chart", 50],
        ["pfj-chart-pie", 20],
        ["pfj-chart-donut", 20],
        ["pfj-chart-donut-utilization", 20],
    ])("%s starts from the theme padding %i", (tag, themePadding) => {
        const chart = create(tag, { "legend-allow-wrap": "", "legend-position": "bottom", height: "200" });
        document.body.append(chart);

        chart.reactProps().legendAllowWrap(40);

        expect(chart.reactProps().padding).toEqual({
            top: themePadding,
            right: themePadding,
            bottom: themePadding + 40,
            left: themePadding,
        });
    });

    it("keeps the padding undefined as long as the legend doesn't wrap", () => {
        const chart = create("pfj-chart", { "legend-allow-wrap": "", "legend-position": "bottom", height: "200" });
        document.body.append(chart);

        chart.reactProps().legendAllowWrap(0);

        expect(chart.reactProps().padding).toBeUndefined();
    });
});

describe("bullet chart", () => {
    it("passes the bullet attributes and resolves the legend items per row", () => {
        const bullet = create("pfj-chart-bullet", { horizontal: "false", "bullet-size": "160", "legend-allow-wrap": "" });
        bullet.legendItemsPerRow = (width) => (width < 500 ? 1 : 3);
        bullet.width = 600;

        const tree = buildReactElement(bullet);

        expect(tree.type).toBe(ChartBullet);
        expect(tree.props).toMatchObject({ horizontal: false, bulletSize: 160, legendAllowWrap: true, legendItemsPerRow: 3 });
    });

    it("keeps group titles as text", () => {
        const bullet = create("pfj-chart-bullet", { "group-title": "2024", "group-sub-title": "007" });
        bullet.groupTitle = "Text label";

        expect(buildReactElement(bullet).props).toMatchObject({ groupTitle: "Text label", groupSubTitle: "007" });
    });

    it("passes the title position and data starting below zero", () => {
        const bullet = create("pfj-chart-bullet");
        bullet.titlePosition = "top-left";
        bullet.qualitativeRangeData = [{ name: "Range", y: 25, y0: -25 }];

        expect(buildReactElement(bullet).props).toMatchObject({
            titlePosition: "top-left",
            qualitativeRangeData: [{ name: "Range", y: 25, y0: -25 }],
        });
    });

    it("maps a nested axis to the axis component", () => {
        const bullet = create("pfj-chart-bullet");
        const axis = create("pfj-chart-axis");
        axis.tickValues = [0, 75, 150];
        bullet.append(axis);

        const tree = buildReactElement(bullet);

        expect(tree.props.axisComponent.type).toBe(ChartAxis);
        expect(tree.props.axisComponent.props.tickValues).toEqual([0, 75, 150]);
        expect(React.Children.toArray(tree.props.children)).toHaveLength(0);
    });

    it("isn't standalone when grouped in a container", () => {
        const container = create("pfj-chart-container", { height: "600", width: "600" });
        const bullet1 = create("pfj-chart-bullet");
        const bullet2 = create("pfj-chart-bullet", { standalone: "true" });
        container.append(bullet1, bullet2);
        document.body.append(container);

        const tree = buildReactElement(container);

        const [first, second] = React.Children.toArray(tree.props.children);
        expect(first.type).toBe(ChartBullet);
        expect(first.props.standalone).toBe(false);
        expect(second.props.standalone).toBe(true);
    });

    it("is standalone on its own", () => {
        const bullet = create("pfj-chart-bullet");
        document.body.append(bullet);

        expect(bullet.reactProps().standalone).toBeUndefined();
    });

    it("grows by the extra height of a wrapped bottom legend, but keeps the padding", () => {
        const bullet = create("pfj-chart-bullet", {
            "legend-allow-wrap": "",
            "legend-position": "bottom",
            height: "200",
            padding: '{"top":50,"right":50,"bottom":100,"left":50}',
        });
        document.body.append(bullet);

        bullet.reactProps().legendAllowWrap(40);

        expect(bullet.reactProps()).toMatchObject({
            height: 240,
            padding: { top: 50, right: 50, bottom: 100, left: 50 },
        });
    });
});

describe("bar chart alerts timeline", () => {
    it("maps fill and stroke functions of a bar to the data style", () => {
        const bar = create("pfj-chart-bar");
        bar.fill = (datum) => (datum.name === "danger" ? "red" : "blue");
        bar.stroke = (datum) => (datum.name === "danger" ? "red" : "blue");

        const { style } = buildReactElement(bar).props;

        expect(style.data.fill({ datum: { name: "danger" } })).toBe("red");
        expect(style.data.stroke({ datum: { name: "info" } })).toBe("blue");
    });

    it("hides the line, ticks and tick labels of an axis and positions its label", () => {
        const axis = create("pfj-chart-axis", { label: "Incidents", "hide-axis": "", "label-angle": "0", "label-dy": "-125" });

        const props = buildReactElement(axis).props;

        expect(props.style).toEqual({
            axis: { stroke: "transparent" },
            ticks: { stroke: "transparent" },
            tickLabels: { fill: "transparent" },
        });
        expect(props.axisLabelComponent.type).toBe(ChartLabel);
        expect(props.axisLabelComponent.props).toEqual({ angle: 0, dy: -125 });
        expect(props).not.toHaveProperty("hideAxis");
        expect(props).not.toHaveProperty("labelAngle");
    });

    it("builds a custom tooltip for the container", () => {
        const container = create("pfj-chart-container", {
            type: "voronoi",
            "tooltip-orientation": "top",
            "tooltip-dy": "-5",
            "tooltip-center-on-range": "",
            "tooltip-label-dx": "-68",
            "tooltip-label-text-anchor": "start",
        });

        const props = buildReactElement(container).props;

        expect(props.labelComponent.type).toBe(ChartTooltip);
        const { orientation, dy, dx, labelComponent } = props.labelComponent.props;
        expect({ orientation, dy }).toEqual({ orientation: "top", dy: -5 });
        expect(dx({ x: 100, x0: 40 })).toBe(-30);
        expect(labelComponent.type).toBe(ChartLabel);
        expect(labelComponent.props).toEqual({ dx: -68, textAnchor: "start" });
        expect(Object.keys(props).filter((key) => key.startsWith("tooltip"))).toEqual([]);
    });
});
