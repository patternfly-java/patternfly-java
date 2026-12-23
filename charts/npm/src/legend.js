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
 * Resolves the number of legend items per row. The value is either a number or a function that receives the width of
 * the chart, for example to show fewer items per row on narrow charts.
 *
 * @param {number|function(number): number} itemsPerRow the number of items per row or a function of the width
 * @param {number|undefined} width the width of the chart
 * @returns {number} the number of items per row
 */
export const resolveItemsPerRow = (itemsPerRow, width) =>
    typeof itemsPerRow === "function" ? itemsPerRow(width) : itemsPerRow;
