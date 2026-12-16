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
 * Provides the PatternFly file upload components for selecting and uploading files by browsing or dragging and dropping.
 *
 * <p>The simple file upload component consists of a filename input, an upload button to browse for a file, a clear button, and
 * an optional textarea that shows the file content. Only the first selected or dropped file is processed. Files can be
 * restricted by type and size; files that don't meet the restrictions are rejected. If a file reader type is set, the content
 * of the file is read either as text or as data URL. The component also supports helper text, a loading state, validation,
 * and a custom preview.
 *
 * <p>The multiple file upload component is a container for uploading several files at once.
 *
 * <h2>Usage</h2>
 *
 * <p>Simple file upload that reads text files:
 * <p>
 * {@snippet :
 * SimpleFileUpload upload = simpleFileUpload("text-file")
 *     .type(text)
 *     .onDataChange((e, c, data) -> console.log("File content: " + data));
 *}
 *
 * <p>File upload with type and size restrictions:
 * <p>
 * {@snippet :
 * SimpleFileUpload upload = simpleFileUpload("csv-file")
 *     .type(text)
 *     .accept(".csv,text/csv")
 *     .maxSize(1024)
 *     .onFileRejected((e, c, file, reason) -> c.addHelperText(helperText("File rejected", error)))
 *     .onFileClear((e, c, file) -> c.resetValidation());
 *}
 *
 * <p>File upload with a custom preview instead of the file details textarea:
 * <p>
 * {@snippet :
 * SimpleFileUpload upload = simpleFileUpload("image-file")
 *     .add(preview)
 *     .onFileChange((e, c, file) -> showPreview(file))
 *     .onFileClear((e, c, file) -> hidePreview());
 *}
 *
 * @see org.patternfly.component.upload.SimpleFileUpload
 * @see org.patternfly.component.upload.MultipleFileUpload
 * @see org.patternfly.component.upload.FileReaderType
 * @see org.patternfly.component.upload.FileRejectionReason
 * @see <a href="https://www.patternfly.org/components/file-upload/simple-file-upload">PatternFly Simple File Upload</a>
 * @see <a href="https://www.patternfly.org/components/file-upload/multiple-file-upload">PatternFly Multiple File Upload</a>
 */
package org.patternfly.component.upload;
