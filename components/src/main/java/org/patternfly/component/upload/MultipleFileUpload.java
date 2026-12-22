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
import org.patternfly.handler.ChangeHandler;
import org.patternfly.style.Modifiers.Horizontal;

import elemental2.dom.Event;
import elemental2.dom.File;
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

    private final FileUpload<MultipleFileUpload> fileUpload;

    MultipleFileUpload(String id) {
        super(ComponentType.MultiFileUpload, div().css(component(multipleFileUpload)).element());
        this.fileUpload = new FileUpload<>(this, id);
    }

    // ------------------------------------------------------ builder

    /**
     * Restricts the accepted file types. The value is a comma-separated list of file extensions (e.g. {@code .csv}), MIME types
     * (e.g. {@code text/csv}), or wildcard MIME types (e.g. {@code image/*}). The value is used as {@code accept} attribute of
     * the file input and to validate files that are selected or dropped. Files that don't match are rejected and reported to
     * the handlers registered with {@link #onFileRejected(FileRejectedHandler)}.
     */
    public MultipleFileUpload accept(String accept) {
        return fileUpload.accept(accept);
    }

    /**
     * Restricts the maximum file size in bytes. Files that are larger are rejected and reported to the handlers registered with
     * {@link #onFileRejected(FileRejectedHandler)}. A value {@code <= 0} means no restriction.
     */
    public MultipleFileUpload maxSize(long maxSize) {
        return fileUpload.maxSize(maxSize);
    }

    /**
     * Sets how the content of the uploaded file is read and shows the file details textarea, which displays the content.
     * Without a type, the file content is not read: only the {@linkplain #onFileChange(ChangeHandler) file change handlers} are
     * called, but no read or {@linkplain #onDataChange(ChangeHandler) data change handlers}.
     */
    public MultipleFileUpload type(FileReaderType type) {
        return fileUpload.type(type);
    }

    @Override
    public MultipleFileUpload that() {
        return this;
    }

    // ------------------------------------------------------ events

    /**
     * Adds a handler that is called when the file has been cleared, either by clicking the clear button or by calling
     * {@link #clear()}.
     */
    public MultipleFileUpload onFileClear(FileClearHandler<MultipleFileUpload> handler) {
        return fileUpload.onFileClear(handler);
    }

    /**
     * Adds a handler that is called before the content of the file is read. Only called if a
     * {@linkplain #type(FileReaderType) file reader type} has been set.
     */
    public MultipleFileUpload onFileReadStart(FileReadHandler<MultipleFileUpload> handler) {
        return fileUpload.onFileReadStart(handler);
    }

    /**
     * Adds a handler that is called after the content of the file has been read successfully. Only called if a
     * {@linkplain #type(FileReaderType) file reader type} has been set.
     */
    public MultipleFileUpload onFileReadFinished(FileReadHandler<MultipleFileUpload> handler) {
        return fileUpload.onFileReadFinished(handler);
    }

    /**
     * Adds a handler that is called when reading the content of the file failed. Only called if a
     * {@linkplain #type(FileReaderType) file reader type} has been set.
     */
    public MultipleFileUpload onFileReadFailed(FileErrorHandler<MultipleFileUpload> handler) {
        return fileUpload.onFileReadFailed(handler);
    }

    /**
     * Adds a handler that is called when a file was rejected because of its {@linkplain #accept(String) type} or
     * {@linkplain #maxSize(long) size}.
     */
    public MultipleFileUpload onFileRejected(FileRejectedHandler<MultipleFileUpload> handler) {
        return fileUpload.onFileRejected(handler);
    }

    /**
     * Adds a handler that is called when a file has been selected or dropped and was not
     * {@linkplain #onFileRejected(FileRejectedHandler) rejected}. The handler is called whether or not a
     * {@linkplain #type(FileReaderType) file reader type} has been set.
     */
    public MultipleFileUpload onFileChange(ChangeHandler<MultipleFileUpload, File> handler) {
        return fileUpload.onFileChange(handler);
    }

    /**
     * Adds a handler that is called with the content of the file after it has been read. Depending on the
     * {@linkplain #type(FileReaderType) file reader type}, the content is either text or a data URL. Only called if a file
     * reader type has been set. Changes made in the file details textarea don't trigger this handler.
     */
    public MultipleFileUpload onDataChange(ChangeHandler<MultipleFileUpload, String> handler) {
        return fileUpload.onDataChange(handler);
    }

    // ------------------------------------------------------ api

    /** Clears the filename, file content, and resets the file input. */
    public void clear() {
        internalClear(new Event(""));
    }

    // ------------------------------------------------------ internal

    private void internalClear(Event event) {
        fileUpload.clear(event);
    }
}
