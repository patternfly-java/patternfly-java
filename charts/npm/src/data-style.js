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

/**
 * Builds the Victory style prop from the property chartStyle and the given data style props, for example stroke or
 * strokeDasharray set as attributes. A data style prop can also be a function of the datum, for example a fill color per
 * data point. Returns the props without these keys and with the merged style. The data style props
 * win over chartStyle.data.
 *
 * @param {Object} props the React props of a series
 * @param {string[]} keys the names of the data style props
 * @returns {Object} the props with the style prop
 */
// Victory calls style functions with the props of the data point. The functions set from Java only want the datum.
const styleValue = (value) => (typeof value === "function" ? ({ datum }) => value(datum) : String(value));

export const withDataStyle = (props, keys) => {
    const { chartStyle, ...rest } = props;
    const dataStyle = Object.fromEntries(
        keys.filter((key) => rest[key] !== undefined).map((key) => [key, styleValue(rest[key])]),
    );
    const others = Object.fromEntries(Object.entries(rest).filter(([key]) => !keys.includes(key)));
    if (chartStyle === undefined && Object.keys(dataStyle).length === 0) {
        return others;
    }
    const style = { ...chartStyle, ...(Object.keys(dataStyle).length > 0 && { data: { ...chartStyle?.data, ...dataStyle } }) };
    return { ...others, style };
};
