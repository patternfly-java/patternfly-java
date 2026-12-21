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
import org.patternfly.component.ComponentType;
import org.patternfly.style.Modifiers.Horizontal;

import elemental2.dom.HTMLElement;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.style.Classes.component;
import static org.patternfly.style.Classes.multipleFileUpload;

/**
 * A multiple file upload component allows users to select and upload multiple files to a specific location.
 *
 * @see <a href=
 * "https://www.patternfly.org/components/file-upload/multiple-file-upload">https://www.patternfly.org/components/file-upload/multiple-file-upload</a>
 */
public class MultipleFileUpload extends BaseComponent<HTMLElement, MultipleFileUpload> implements
        Horizontal<HTMLElement, MultipleFileUpload> {

    // ------------------------------------------------------ factory

    /**
     * Creates a new multiple file upload component.
     *
     * @param id the ID of the component
     */
    public static MultipleFileUpload multipleFileUpload(String id) {
        return new MultipleFileUpload(id);
    }

    // ------------------------------------------------------ instance

    MultipleFileUpload(String id) {
        super(ComponentType.MultiFileUpload, div().css(component(multipleFileUpload)).element());
    }

    // ------------------------------------------------------ builder

    @Override
    public MultipleFileUpload that() {
        return this;
    }
}
