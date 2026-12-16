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
 * Handler called when a file was rejected because of its type or size.
 *
 * @param <T> the type of the file upload component
 */
@FunctionalInterface
public interface FileRejectedHandler<T extends BaseComponent<HTMLElement, T>> {

    /**
     * Called when a selected or dropped file has been rejected.
     *
     * @param event     the event that triggered the upload (the change event of the file input or the drop event)
     * @param component the file upload component
     * @param file      the rejected file
     * @param reason    the reason why the file has been rejected
     */
    void onRejected(Event event, T component, File file, FileRejectionReason reason);
}
