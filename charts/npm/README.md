# PatternFly Java Charts

This package contains a subset of the [PatternFly React Charts](https://www.patternfly.org/charts/about-charts) wrapped as web components.

The package is a prerequisite if you want to use charts in [PatternFly Java](https://patternfly-java.github.io/), but can also be used independently.

## Available charts

The following web components are available:

- `<pfj-chart-bullet>` → [`ChartBullet`](https://www.patternfly.org/charts/bullet-chart)
- `<pfj-chart-donut>` → [`ChartDonut`](https://www.patternfly.org/charts/donut-chart)
- `<pfj-chart-donut-threshold>` → [`ChartDonutThreshold`](https://www.patternfly.org/charts/donut-utilization-chart#donut-utilization-threshold-examples)
- `<pfj-chart-donut-utilization>` → [`ChartDonutUtilization`](https://www.patternfly.org/charts/donut-utilization-chart#donut-utilization-examples)
- `<pfj-chart-pie>` → [`ChartPie`](https://www.patternfly.org/charts/pie-chart)

## Installation

Install the package using npm:

```
npm install @patternfly-java/charts
```

Import it in your JavaScript file:

```js
import "@patternfly-java/charts/dist/charts";
```

## How it works

Each web component maps to exactly one PatternFly React chart component. Elements can be nested to mirror the composition of PatternFly React charts. For example, a `<pfj-chart-donut-utilization>` inside a `<pfj-chart-donut-threshold>` corresponds to a `ChartDonutUtilization` inside a `ChartDonutThreshold`.

- **Root:** the outermost chart element mounts the React root and renders the whole tree into its shadow root. Nested chart elements don't render anything themselves.
- **Attributes and properties:** attributes are turned into props, using the camel case name (`sub-title` → `subTitle`). Values are parsed as booleans, numbers, or JSON arrays and objects where possible. Functions such as `labels` and structured data can always be set as properties. Properties take precedence over attributes.
- **Re-rendering:** any change in the tree (attribute, property, or child element) re-renders the tree from the root, at most once per animation frame.
- **Responsive:** without an explicit `width`, a root chart adapts its width to the width of its container. Charts are block elements.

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

## Development

```
pnpm install
pnpm test      # unit tests (vitest)
pnpm build     # build dist/charts.js
pnpm dev       # serve demo.html
```
