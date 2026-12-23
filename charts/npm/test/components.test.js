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
import { ChartArea, ChartContainer, ChartGroup, ChartLabel, ChartVoronoiContainer } from "@patternfly/react-charts/victory";
import { buildReactElement } from "../src/react-wrapper.js";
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
