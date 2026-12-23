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
package org.patternfly.chart;

import elemental2.core.JsArray;
import elemental2.dom.HTMLElement;
import jsinterop.annotations.JsOverlay;
import jsinterop.annotations.JsPackage;
import jsinterop.annotations.JsType;

/**
 * Base type of the chart web components. The fields are the properties shared by the chart web components. Each chart
 * only uses the properties supported by its PatternFly React counterpart.
 */
@JsType(isNative = true, namespace = JsPackage.GLOBAL)
public class ChartElement extends HTMLElement {

    public JsArray<String> colorScale;
    public Range domain;
    public Range domainPadding;
    public double height;
    public LabelsFn labels;
    public JsArray<LegendData> legendData;
    public ItemsPerRowFn legendItemsPerRow;
    public String legendOrientation;
    public String legendPosition;
    public Domain maxDomain;
    public Domain minDomain;
    public Padding padding;
    public String subTitle;
    public String subTitlePosition;
    public String themeColor;
    public String title;
    public double width;

    /** Sets the attribute to the given value or removes the attribute if the value is {@code null}. */
    @JsOverlay
    public final void setOrRemoveAttribute(String name, String value) {
        if (value != null) {
            setAttribute(name, value);
        } else {
            removeAttribute(name);
        }
    }
}
