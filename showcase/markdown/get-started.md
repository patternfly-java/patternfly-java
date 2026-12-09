---
id: get-started
title: Get started
---

# Get started

PatternFly Java is available on [Maven Central](https://central.sonatype.com/search?q=g%3Aorg.patternfly). The easiest way is to import its BOM and add a dependency for your compilation target.

## Maven Setup

Import the BOM in your `pom.xml`. Replace `${patternfly-java.version}` with the [latest version](https://central.sonatype.com/search?q=g%3Aorg.patternfly) from Maven Central:

```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.patternfly</groupId>
            <artifactId>patternfly-java-bom</artifactId>
            <version>${patternfly-java.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>
```

Then add a dependency on the components you need:

```xml
<dependency>
    <groupId>org.patternfly</groupId>
    <artifactId>patternfly-java-components</artifactId>
</dependency>
<dependency>
    <groupId>org.patternfly</groupId>
    <artifactId>patternfly-java-layouts</artifactId>
</dependency>
```

## JavaScript Dependencies

PatternFly Java components are written in Java. The only JavaScript dependency every application needs is Elemento i18n, which formats the user-facing texts. In addition, the charts and code editor packages wrap third-party libraries as web components so they can be used from Java.

### @elemento-java/i18n

Formats the user-facing texts of PatternFly Java, even if your application only uses English. See [internationalization](https://patternfly-java.github.io/concepts/i18n) for how to translate them.

```
npm install @elemento-java/i18n intl-messageformat dompurify
```

Import it before the J2CL or GWT application is loaded:

```js
import "@elemento-java/i18n";
```

### @patternfly-java/charts

Wraps PatternFly React Chart components as web components. Only needed if you use chart components.

```
npm install @patternfly-java/charts
```

```js
import "@patternfly-java/charts/dist/charts";
```

### @patternfly-java/codeeditor

Wraps [CodeMirror 6](https://codemirror.net/) as a web component with PatternFly theming and syntax highlighting for 22+ languages. Only needed if you use the code editor extension.

```
npm install @patternfly-java/codeeditor
```

```js
import "@patternfly-java/codeeditor/dist/codeeditor";
```

## Stylesheets

PatternFly Java does **not** come with PatternFly styles. You have to provide them yourself. Please follow the PatternFly [getting started guide](https://www.patternfly.org/get-started/develop/#develop-with-htmlcss).

In addition, PatternFly Java defines a set of its own styles in the `core` and `extensions/finder` packages. Unlike other components that map to existing PatternFly components, the finder extension has no related PatternFly component and relies entirely on its own styles.

All NPM packages are published under the [`@patternfly-java`](https://www.npmjs.com/org/patternfly-java) scope and share the same version number as the Maven artifacts.

### @patternfly-java/core

Bundles the PatternFly Java CSS stylesheets required by PatternFly Java components and layouts.

```
npm install @patternfly-java/core
```

```js
import "@patternfly-java/core";
```

### @patternfly-java/finder

Provides the CSS for the [finder](https://patternfly-java.github.io/extensions/finder) extension. Only needed if you use the finder component.

```
npm install @patternfly-java/finder
```

```js
import "@patternfly-java/finder";
```

# Modules

PatternFly Java consists of these Maven modules (a-z):

| Module                     | Description           |
| -------------------------- | --------------------- |
| patternfly-java-bom        | Bill of materials     |
| patternfly-java-charts     | Charts                |
| patternfly-java-codeeditor | Code editor extension |
| patternfly-java-components | Components            |
| patternfly-java-core       | Core classes          |
| patternfly-java-finder     | Finder extension      |
| patternfly-java-icons      | Icons                 |
| patternfly-java-layouts    | Layouts               |
| patternfly-java-tokens     | Tokens                |

Here's the dependency graph of these maven modules and their external dependencies:

![Dependency graph](https://raw.githubusercontent.com/patternfly-java/patternfly-java/main/dependency-graph.png)
