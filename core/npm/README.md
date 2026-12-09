# PatternFly Java Core

CSS styles for [PatternFly Java](https://patternfly-java.github.io/).

This package provides the CSS only.

## Installation

Install the package using npm:

```
npm install @patternfly-java/core
```

## Usage

Import the CSS in your stylesheet or JavaScript entry point:

```css
@import "@patternfly-java/core";
```

## Requirements

This package requires [PatternFly 6](https://www.patternfly.org/) CSS ([
`@patternfly/patternfly`](https://www.npmjs.com/package/@patternfly/patternfly)) to be present, as it references PatternFly design tokens for colors, spacing, borders, and typography.

PatternFly Java formats its user-facing texts with [Elemento i18n](https://elemento-java.github.io/), so applications also need [`@elemento-java/i18n`](https://www.npmjs.com/package/@elemento-java/i18n) and its peer dependencies [`intl-messageformat`](https://www.npmjs.com/package/intl-messageformat) and [`dompurify`](https://www.npmjs.com/package/dompurify):

```
npm install @elemento-java/i18n intl-messageformat dompurify
```

Import it in your JavaScript entry point, before the J2CL or GWT application is loaded:

```js
import "@elemento-java/i18n";
```

## License

Apache-2.0
