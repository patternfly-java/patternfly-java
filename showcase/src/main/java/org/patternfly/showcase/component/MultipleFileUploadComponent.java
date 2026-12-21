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
package org.patternfly.showcase.component;

import org.jboss.elemento.router.Route;
import org.patternfly.component.upload.FileClearHandler;
import org.patternfly.component.upload.FileErrorHandler;
import org.patternfly.component.upload.FileReadHandler;
import org.patternfly.component.upload.FileReaderType;
import org.patternfly.component.upload.FileRejectedHandler;
import org.patternfly.component.upload.FileRejectionReason;
import org.patternfly.component.upload.MultipleFileUpload;
import org.patternfly.showcase.Snippet;
import org.patternfly.showcase.SnippetPage;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.component.upload.MultipleFileUpload.multipleFileUpload;
import static org.patternfly.showcase.ApiDoc.Type.component;
import static org.patternfly.showcase.ApiDoc.Type.handler;
import static org.patternfly.showcase.ApiDoc.Type.other;
import static org.patternfly.showcase.Code.code;
import static org.patternfly.showcase.Data.components;

@Route(value = "/components/file-upload/multiple-file-upload", title = "Multiple file upload")
public class MultipleFileUploadComponent extends SnippetPage {

    public MultipleFileUploadComponent() {
        super(components.get("multiple-file-upload"));

        startExamples();
        addSnippet(new Snippet("mfu-basic", "Basic",
                code("mfu-basic"), () ->
                // @code-start:mfu-basic
                div()
                        .add(multipleFileUpload("mfu-basic"))
                        .element()
                // @code-end:mfu-basic
        ));

        startApiDocs(MultipleFileUpload.class);
        addApiDoc(FileClearHandler.class, handler);
        addApiDoc(FileErrorHandler.class, handler);
        addApiDoc(FileReaderType.class, other);
        addApiDoc(FileReadHandler.class, handler);
        addApiDoc(FileRejectedHandler.class, handler);
        addApiDoc(FileRejectionReason.class, handler);
        addApiDoc(MultipleFileUpload.class, component);
    }
}
