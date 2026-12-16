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
package org.patternfly.component.upload;

import org.patternfly.component.BaseComponent;

import elemental2.dom.Event;
import elemental2.dom.File;
import elemental2.dom.HTMLElement;

/**
 * Handler called when a file upload component is cleared, either by clicking the clear button or by calling the clear API of
 * the component.
 *
 * @param <T> the type of the file upload component
 */
@FunctionalInterface
public interface FileClearHandler<T extends BaseComponent<HTMLElement, T>> {

    /**
     * Called for each file that is cleared.
     *
     * @param event     the event that triggered the clear operation
     * @param component the file upload component
     * @param file      the file that has been cleared
     */
    void onClear(Event event, T component, File file);
}
