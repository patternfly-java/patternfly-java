# PatternFly Java Charts

This package contains a subset of the [PatternFly React Charts](https://www.patternfly.org/charts/about-charts) wrapped as web components.

The package is a prerequisite if you want to use charts in [PatternFly Java](https://patternfly-java.github.io/), but can also be used independently.

## Available charts

The following web components are available:

- `<pfj-chart>` → [`Chart`](https://www.patternfly.org/charts/area-chart): the root of axis-based charts. The property `legendItemsPerRow` sets the legend items per row: a number or a function of the chart width
- `<pfj-chart-area>` → [`ChartArea`](https://www.patternfly.org/charts/area-chart)
- `<pfj-chart-axis>` → `ChartAxis`. The attribute `hide-axis` hides the axis line, ticks and tick labels but keeps the axis label; `label-angle` and `label-dy` rotate and move the axis label
- `<pfj-chart-bar>` → [`ChartBar`](https://www.patternfly.org/charts/bar-chart). With the attribute `tooltip`, the labels are shown as `ChartTooltip` on hover. The properties `fill` and `stroke` accept a function of the datum, for example a color per data point, and the property `chartStyle` sets the Victory `style` prop
- `<pfj-chart-box-plot>` → [`ChartBoxPlot`](https://www.patternfly.org/charts/box-plot-chart)
- `<pfj-chart-bullet>` → [`ChartBullet`](https://www.patternfly.org/charts/bullet-chart). A nested `<pfj-chart-axis>` becomes the `axisComponent`, for example for custom ticks. Several bullet charts nested in a `<pfj-chart-container>` form a group: they aren't standalone and render into the container. The property `legendItemsPerRow` is a number or a function of the chart width
- `<pfj-chart-container>` → `ChartContainer`, `ChartCursorContainer`, `ChartVoronoiContainer`, a combined voronoi and cursor container or `VictoryZoomContainer`, depending on the `type` attribute (`container` (default), `cursor`, `voronoi`, `voronoiCursor` or `zoom`). With the attribute `legend-tooltip`, the tooltip is a `ChartLegendTooltip` that uses the legend data of the chart. The attributes `tooltip-orientation`, `tooltip-dy`, `tooltip-label-dx`, `tooltip-label-text-anchor` and `tooltip-center-on-range` customize the `ChartTooltip` of the container; `tooltip-center-on-range` centers the tooltip on range bars from `y0` to `y`
- `<pfj-chart-donut>` → [`ChartDonut`](https://www.patternfly.org/charts/donut-chart)
- `<pfj-chart-donut-threshold>` → [`ChartDonutThreshold`](https://www.patternfly.org/charts/donut-utilization-chart#donut-utilization-threshold-examples)
- `<pfj-chart-donut-utilization>` → [`ChartDonutUtilization`](https://www.patternfly.org/charts/donut-utilization-chart#donut-utilization-examples)
- `<pfj-chart-group>` → `ChartGroup`
- `<pfj-chart-label>` → `ChartLabel`
- `<pfj-chart-line>` → [`ChartLine`](https://www.patternfly.org/charts/line-chart). The attribute `stroke-dasharray` (for example `3,3`) draws a dashed line, the property `chartStyle` sets the Victory `style` prop
- `<pfj-chart-pie>` → [`ChartPie`](https://www.patternfly.org/charts/pie-chart)
- `<pfj-chart-scatter>` → [`ChartScatter`](https://www.patternfly.org/charts/scatter-chart)
- `<pfj-chart-stack>` → [`ChartStack`](https://www.patternfly.org/charts/stack-chart): stacks bars or areas
- `<pfj-chart-threshold>` → [`ChartThreshold`](https://www.patternfly.org/charts/threshold-chart). The attribute `stroke` sets the color of the line and `stroke-dasharray` its dash pattern, the property `chartStyle` sets the Victory `style` prop

## Installation

Install the package using npm:

```
npm install @patternfly-java/charts
```

Import it in your JavaScript file:

```js
import "@patternfly-java/charts";
```

## How it works

Each web component maps to one PatternFly React chart component (`<pfj-chart-container>` to one of several containers, depending on its `type`). Elements can be nested to mirror the composition of PatternFly React charts. For example, a `<pfj-chart-donut-utilization>` inside a `<pfj-chart-donut-threshold>` corresponds to a `ChartDonutUtilization` inside a `ChartDonutThreshold`.

- **Root:** the outermost chart element mounts the React root and renders the whole tree into its shadow root. Nested chart elements don't render anything themselves. Nest chart elements directly inside each other: a chart element behind a plain element like a `<div>` is ignored, and a warning is logged.
- **Attributes and properties:** attributes are turned into props, using the camel case name (`sub-title` → `subTitle`). Values are parsed as booleans, numbers, or JSON arrays and objects where possible. Text attributes (`aria-desc`, `aria-title`, `group-sub-title`, `group-title`, `label`, `name`, `sub-title`, `text`, `title`) always stay strings, so a series named `2024` doesn't become a number. Functions such as `labels` and structured data can always be set as properties. Properties take precedence over attributes.
- **Re-rendering:** any change in the tree (attribute, property, or child element) re-renders the tree from the root, at most once per animation frame.
- **Containers:** a `<pfj-chart-container>` nested inside another chart element becomes its `containerComponent`, for example a voronoi container for tooltips. On its own, it renders its children, for example a `<pfj-chart-label>` as caption or a group of bullet charts.
- **Component props:** some nested elements become a prop of their parent instead of a child, for example a `<pfj-chart-axis>` inside a `<pfj-chart-bullet>` becomes its `axisComponent`.
- **Responsive:** without an explicit `width`, a root chart adapts its width to the width of its container. A root `<pfj-chart-container>` only does so if it has a `height`, since Victory needs both dimensions. With the attribute `legend-allow-wrap` and a `height`, the chart grows by the height of the wrapped legend rows. A legend at the bottom also gets that height as bottom padding (starting from the default padding of the theme if no `padding` is set), so that the data area keeps its size. Bullet charts keep their padding, since their data area has a fixed size. Without an explicit `padding`, the default padding of the theme leaves little or no room for a bottom legend, so set the bottom padding as in the PatternFly examples. Charts are block elements.
- **Overflow:** set the CSS custom property `--pfj-chart-svg-overflow: visible` on a chart to let tooltips overflow the chart.

The HTML attribute `title` also shows a native browser tooltip. Set the title as a property to avoid that.

## Usage

```html
<pfj-chart-donut id="chart-donut-0" height="230" sub-title="Pets"></pfj-chart-donut>

<pfj-chart-donut-threshold
    aria-desc="Storage capacity"
    aria-title="Donut utilization chart with static threshold example"
    constrain-to-visible-area
    data='[{"x":"Warning at 60%","y":60},{"x":"Danger at 90%","y":90}]'
    width="300"
    height="300"
>
    <pfj-chart-donut-utilization
        id="chart-donut-utilization-0"
        sub-title="of 100 GBps"
        thresholds='[{"value": 60}, {"value": 90}]'
    ></pfj-chart-donut-utilization>
</pfj-chart-donut-threshold>

<script type="module">
    const cd = document.getElementById("chart-donut-0");
    cd.title = "100";
    cd.data = [
        { x: "Cats", y: 25 },
        { x: "Dogs", y: 55 },
        { x: "Birds", y: 20 },
    ];
    cd.labels = ({ datum }) => `${datum.x}: ${datum.y}%`;

    const cdu = document.getElementById("chart-donut-utilization-0");
    cdu.data = { x: "Storage capacity", y: 0 };
    setInterval(() => {
        const current = (cdu.data.y + 10) % 100;
        cdu.data = { x: "Storage capacity", y: current };
        cdu.title = `${current}%`;
    }, 1000);
</script>
```

### Sparkline

A sparkline is a group with an area and a voronoi container, without axes:

```html
<pfj-chart-group id="sparkline" aria-title="Sparkline chart example" height="100" width="400" padding="0">
    <pfj-chart-container type="voronoi" constrain-to-visible-area></pfj-chart-container>
    <pfj-chart-area
        data='[{"name":"Cats","x":"2015","y":3},{"name":"Cats","x":"2016","y":4},{"name":"Cats","x":"2017","y":8}]'
    ></pfj-chart-area>
</pfj-chart-group>

<script type="module">
    const sparkline = document.getElementById("sparkline");
    sparkline.maxDomain = { y: 9 };
    sparkline.querySelector("pfj-chart-container").labels = ({ datum }) => `${datum.name}: ${datum.y}`;
</script>
```

### Area chart

An area chart combines axes, a group of areas and a container. The legend tooltip shows the values of all areas at the hovered x value and links the legend entries to the areas by `childName` and `name`:

```html
<pfj-chart id="area" aria-title="Area chart example" height="250" width="650" legend-position="bottom" theme-color="teal">
    <pfj-chart-container
        type="voronoiCursor"
        cursor-dimension="x"
        voronoi-dimension="x"
        voronoi-padding="50"
        mouse-follow-tooltips
        legend-tooltip
    ></pfj-chart-container>
    <pfj-chart-axis label="Years" fix-axis-label-height></pfj-chart-axis>
    <pfj-chart-axis dependent-axis show-grid></pfj-chart-axis>
    <pfj-chart-group>
        <pfj-chart-area name="cats" interpolation="monotoneX" data='[{"x":"2015","y":3},{"x":"2016","y":4}]'></pfj-chart-area>
        <pfj-chart-area name="dogs" interpolation="monotoneX" data='[{"x":"2015","y":2},{"x":"2016","y":3}]'></pfj-chart-area>
    </pfj-chart-group>
</pfj-chart>

<script type="module">
    const area = document.getElementById("area");
    area.legendData = [
        { childName: "cats", name: "Cats" },
        { childName: "dogs", name: "Dogs" },
    ];
    area.querySelector("pfj-chart-container").labels = ({ datum }) => `${datum.y}`;
</script>
```

### Line chart

A line chart has the same structure with `<pfj-chart-line>` as series. This one uses a zoom container for the x-axis and a dashed line:

```html
<pfj-chart id="line" aria-title="Line chart example" height="275" legend-position="bottom-left">
    <pfj-chart-container type="zoom" zoom-dimension="x"></pfj-chart-container>
    <pfj-chart-axis></pfj-chart-axis>
    <pfj-chart-axis dependent-axis show-grid></pfj-chart-axis>
    <pfj-chart-group>
        <pfj-chart-line data='[{"x":"2015","y":1},{"x":"2016","y":2},{"x":"2017","y":5}]'></pfj-chart-line>
        <pfj-chart-line
            stroke-dasharray="3,3"
            data='[{"x":"2015","y":2},{"x":"2016","y":1},{"x":"2017","y":7}]'
        ></pfj-chart-line>
    </pfj-chart-group>
</pfj-chart>

<script type="module">
    document.getElementById("line").legendData = [{ name: "Cats" }, { name: "Dogs", symbol: { type: "dash" } }];
</script>
```

### Bar chart

Bars are separate shapes, so they can show their own tooltips without a container. `offset` places the bars of a group side by side:

```html
<pfj-chart id="bar" aria-title="Bar chart example" height="275" width="450" legend-position="bottom">
    <pfj-chart-axis></pfj-chart-axis>
    <pfj-chart-axis dependent-axis show-grid></pfj-chart-axis>
    <pfj-chart-group offset="11">
        <pfj-chart-bar
            tooltip
            constrain-to-visible-area
            data='[{"name":"Cats","x":"2015","y":1},{"name":"Cats","x":"2016","y":2}]'
        ></pfj-chart-bar>
        <pfj-chart-bar
            tooltip
            constrain-to-visible-area
            data='[{"name":"Dogs","x":"2015","y":2},{"name":"Dogs","x":"2016","y":1}]'
        ></pfj-chart-bar>
    </pfj-chart-group>
</pfj-chart>

<script type="module">
    const bar = document.getElementById("bar");
    bar.legendData = [{ name: "Cats" }, { name: "Dogs" }];
    bar.domainPadding = { x: [30, 25] };
    bar.querySelectorAll("pfj-chart-bar").forEach((b) => (b.labels = ({ datum }) => `${datum.name}: ${datum.y}`));
</script>
```

Range bars with `y0` and `y` build a timeline, for example of alerts. `fill` and `stroke` color each bar by its data:

```html
<pfj-chart id="timeline" height="400" width="450" domain-padding='{"x":[20,20],"y":[20,20]}'>
    <pfj-chart-container
        type="voronoi"
        constrain-to-visible-area
        tooltip-center-on-range
        tooltip-orientation="top"
        tooltip-dy="-5"
        tooltip-label-dx="-68"
        tooltip-label-text-anchor="start"
    ></pfj-chart-container>
    <pfj-chart-axis label="Incidents" hide-axis label-angle="0" label-dy="-125"></pfj-chart-axis>
    <pfj-chart-axis dependent-axis show-grid></pfj-chart-axis>
    <pfj-chart-group horizontal>
        <pfj-chart-bar></pfj-chart-bar>
    </pfj-chart-group>
</pfj-chart>

<script type="module">
    const timeline = document.getElementById("timeline");
    const color = (datum) =>
        datum.name === "danger"
            ? "var(--pf-t--global--color--status--danger--100)"
            : "var(--pf-t--global--color--status--warning--100)";
    const bar = timeline.querySelector("pfj-chart-bar");
    bar.data = [
        { x: 2, y0: new Date("2024-08-06T01:30"), y: new Date("2024-08-09T02:30"), name: "danger" },
        { x: 1, y0: new Date("2024-08-10T05:30"), y: new Date("2024-08-10T20:00"), name: "warn" },
    ];
    bar.fill = color;
    bar.stroke = color;
    timeline.querySelector("pfj-chart-container").labels = ({ datum }) =>
        `Severity: ${datum.name}\nStart: ${datum.y0.toLocaleString()}\nEnd: ${datum.y.toLocaleString()}`;
</script>
```

### Stack chart

A stack chart replaces the group with `<pfj-chart-stack>`. Use `horizontal` for horizontal bars:

```html
<pfj-chart id="stack" aria-title="Stack chart example" height="275" width="450" legend-position="bottom-left">
    <pfj-chart-axis></pfj-chart-axis>
    <pfj-chart-axis dependent-axis show-grid></pfj-chart-axis>
    <pfj-chart-stack horizontal>
        <pfj-chart-bar tooltip data='[{"name":"Cats","x":"2015","y":1},{"name":"Cats","x":"2016","y":2}]'></pfj-chart-bar>
        <pfj-chart-bar tooltip data='[{"name":"Dogs","x":"2015","y":2},{"name":"Dogs","x":"2016","y":1}]'></pfj-chart-bar>
    </pfj-chart-stack>
</pfj-chart>

<script type="module">
    const stack = document.getElementById("stack");
    stack.legendData = [{ name: "Cats" }, { name: "Dogs" }];
    stack.querySelectorAll("pfj-chart-bar").forEach((b) => (b.labels = ({ datum }) => `${datum.name}: ${datum.y}`));
</script>
```

### Scatter chart

To add interactive data points to a line or area chart, add a group of scatter series and a group of lines with the same data. The labels function can use `datum.childName` to show tooltips for the lines only:

```html
<pfj-chart id="scatter" aria-title="Scatter chart with line example" height="275">
    <pfj-chart-container type="voronoi" constrain-to-visible-area></pfj-chart-container>
    <pfj-chart-axis></pfj-chart-axis>
    <pfj-chart-axis dependent-axis show-grid></pfj-chart-axis>
    <pfj-chart-group>
        <pfj-chart-scatter name="scatter-0"></pfj-chart-scatter>
    </pfj-chart-group>
    <pfj-chart-group>
        <pfj-chart-line name="line-0"></pfj-chart-line>
    </pfj-chart-group>
</pfj-chart>

<script type="module">
    const chart = document.getElementById("scatter");
    const data = [
        { name: "Cats", x: "2015", y: 1 },
        { name: "Cats", x: "2016", y: 2 },
    ];
    chart.querySelectorAll("pfj-chart-scatter, pfj-chart-line").forEach((series) => (series.data = data));
    chart.querySelector("pfj-chart-container").labels = ({ datum }) =>
        datum.childName.startsWith("line-") ? `${datum.name}: ${datum.y}` : null;
</script>
```

### Threshold chart

Thresholds are added to the chart next to the group. The legend entries use the `threshold` symbol, and `legendItemsPerRow` adapts the legend to the width of the chart:

```html
<pfj-chart id="threshold" aria-title="Threshold chart example" height="250" legend-position="bottom-left">
    <pfj-chart-axis></pfj-chart-axis>
    <pfj-chart-axis dependent-axis show-grid></pfj-chart-axis>
    <pfj-chart-group>
        <pfj-chart-area interpolation="monotoneX" data='[{"x":1,"y":3},{"x":2,"y":4},{"x":3,"y":8}]'></pfj-chart-area>
    </pfj-chart-group>
    <pfj-chart-threshold
        stroke="var(--pf-t--chart--color--blue--300)"
        data='[{"x":0,"y":4},{"x":2,"y":4},{"x":2,"y":6},{"x":3,"y":6}]'
    ></pfj-chart-threshold>
</pfj-chart>

<script type="module">
    const chart = document.getElementById("threshold");
    chart.legendData = [
        { name: "Cats" },
        { name: "Cats Threshold", symbol: { fill: "var(--pf-t--chart--color--blue--300)", type: "threshold" } },
    ];
    chart.legendItemsPerRow = (width) => (width > 650 ? 4 : 2);
</script>
```

### Box plot chart

The y value of each data point of a box plot is an array of values. Victory adds the statistics (`_min`, `_q1`, `_median`, `_q3`, `_max`) to the data points passed to labels functions:

```html
<pfj-chart id="box-plot" aria-title="Box plot example" height="300" width="600" legend-position="bottom">
    <pfj-chart-axis></pfj-chart-axis>
    <pfj-chart-axis dependent-axis show-grid></pfj-chart-axis>
    <pfj-chart-box-plot
        min-labels
        max-labels
        label-orientation="right"
        data='[{"name":"Cats","x":"2015","y":[1,2,3,5]},{"name":"Cats","x":"2016","y":[3,2,8,10]}]'
    ></pfj-chart-box-plot>
</pfj-chart>

<script type="module">
    const chart = document.getElementById("box-plot");
    chart.legendData = [{ name: "Cats" }];
    chart.domain = { y: [0, 12] };
    chart.domainPadding = { x: [30, 25] };
</script>
```

## Development

```
pnpm install
pnpm test      # unit tests (vitest)
pnpm build     # build dist/charts.js
pnpm dev       # serve demo.html
```
