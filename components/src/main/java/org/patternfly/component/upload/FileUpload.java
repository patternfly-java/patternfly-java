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

import java.util.ArrayList;
import java.util.List;

import org.jboss.elemento.HTMLInputElementBuilder;
import org.patternfly.component.BaseComponent;
import org.patternfly.handler.ChangeHandler;
import org.patternfly.style.Classes;

import elemental2.dom.DragEvent;
import elemental2.dom.Event;
import elemental2.dom.File;
import elemental2.dom.FileList;
import elemental2.dom.FileReader;
import elemental2.dom.HTMLElement;
import elemental2.dom.HTMLInputElement;

import static org.jboss.elemento.Elements.input;
import static org.jboss.elemento.EventType.change;
import static org.jboss.elemento.EventType.dragenter;
import static org.jboss.elemento.EventType.dragleave;
import static org.jboss.elemento.EventType.dragover;
import static org.jboss.elemento.EventType.drop;
import static org.jboss.elemento.InputType.file;
import static org.patternfly.style.Classes.modifier;

/**
 * Internal helper that implements the file handling shared by the file upload components: the hidden file input, drag and
 * drop support, validation of the file type and size, reading the file content, and managing the event handlers.
 * <p>
 * Only the first selected or dropped file is processed.
 *
 * @param <T> the type of the file upload component
 */
class FileUpload<T extends BaseComponent<HTMLElement, T>> {

    private static final String FILE_INPUT_STYLE = "border: 0px; clip: rect(0px, 0px, 0px, 0px); clip-path: inset(50%); height: 1px; margin: 0px -1px -1px 0px; overflow: hidden; padding: 0px; position: absolute; width: 1px; white-space: nowrap;";

    final HTMLInputElementBuilder<HTMLInputElement> fileInput;
    private final T component;
    private final List<FileClearHandler<T>> clearHandler;
    private final List<FileReadHandler<T>> readStartHandler;
    private final List<FileReadHandler<T>> readFinishedHandler;
    private final List<FileErrorHandler<T>> readFailedHandler;
    private final List<FileRejectedHandler<T>> rejectedHandler;
    private final List<ChangeHandler<T, File>> fileChangeHandler;
    private final List<ChangeHandler<T, String>> dataChangeHandler;

    int maxFiles;
    long maxSize;
    FileReaderType fileReaderType;
    AcceptedFileTypes acceptedFileTypes;

    private int dragCounter;

    FileUpload(T component, String id) {
        this.component = component;

        this.clearHandler = new ArrayList<>();
        this.readStartHandler = new ArrayList<>();
        this.readFinishedHandler = new ArrayList<>();
        this.readFailedHandler = new ArrayList<>();
        this.rejectedHandler = new ArrayList<>();
        this.fileChangeHandler = new ArrayList<>();
        this.dataChangeHandler = new ArrayList<>();
        this.fileInput = input(file)
                .id(id)
                .hidden(true)
                .tabIndex(-1)
                .style(FileUpload.FILE_INPUT_STYLE)
                .on(change, this::onFileInputChanged);

        this.maxFiles = -1;
        this.maxSize = -1;
        this.dragCounter = 0;
        this.fileReaderType = null;
        this.acceptedFileTypes = AcceptedFileTypes.empty();

        // drag & drop
        component.on(dragenter, this::onDragEnter);
        component.on(dragover, this::onDragOver);
        component.on(dragleave, this::onDragLeave);
        component.on(drop, this::onDrop);

    }

    // ------------------------------------------------------ internal event handlers

    private void onFileInputChanged(Event event) {
        if (fileInput.element().files != null && fileInput.element().files.length > 0) {
            readFile(event, fileInput.element().files.getAt(0), null);
        }
    }

    private void onDragEnter(Event event) {
        event.preventDefault();
        event.stopPropagation();
        dragCounter++;
        component.classList().add(modifier(Classes.dragHover));
    }

    private void onDragOver(Event event) {
        event.preventDefault();
        event.stopPropagation();
    }

    private void onDragLeave(Event event) {
        event.preventDefault();
        event.stopPropagation();
        dragCounter--;
        if (dragCounter == 0) {
            component.classList().remove(modifier(Classes.dragHover));
        }
    }

    private void onDrop(Event event) {
        event.preventDefault();
        event.stopPropagation();
        dragCounter = 0;
        component.classList().remove(modifier(Classes.dragHover));
        DragEvent dragEvent = (DragEvent) event;
        if (dragEvent.dataTransfer != null && dragEvent.dataTransfer.files != null
                && dragEvent.dataTransfer.files.length > 0) {
            readFile(event, dragEvent.dataTransfer.files.getAt(0),
                    () -> fileInput.element().files = dragEvent.dataTransfer.files);
        }
    }

    // ------------------------------------------------------ builder

    T accept(String accept) {
        fileInput.accept(accept);
        acceptedFileTypes = AcceptedFileTypes.parse(accept);
        return component;
    }

    T maxSize(long maxSize) {
        this.maxSize = maxSize;
        return component;
    }

    T type(FileReaderType type) {
        this.fileReaderType = type;
        return component;
    }

    // ------------------------------------------------------ clear

    void clear(Event event) {
        FileList files = fileInput.element().files;
        for (int i = 0; i < files.length; i++) {
            clear(event, files.item(i));
        }
    }

    void clear(Event event, File file) {
        for (FileClearHandler<T> handler : clearHandler) {
            handler.onClear(event, component, file);
        }
    }

    // ------------------------------------------------------ read

    private void readFile(Event event, File file, Runnable onSuccess) {
        if (!rejected(event, file)) {
            fileChangeHandler.forEach(h -> h.onChange(event, component, file));
            if (fileReaderType == FileReaderType.text || fileReaderType == FileReaderType.dataURL) {
                readStartHandler.forEach(h -> h.onRead(event, component, file));

                FileReader reader = new FileReader();
                reader.onerror = e -> {
                    readFailedHandler.forEach(h -> h.onRead(event, component, file, reader.error));
                    return null;
                };
                reader.onload = e -> {
                    if (onSuccess != null) {
                        onSuccess.run();
                    }
                    readFinishedHandler.forEach(h -> h.onRead(event, component, file));
                    dataChangeHandler.forEach(h -> h.onChange(event, component, reader.result.asString()));
                    return null;
                };

                if (fileReaderType == FileReaderType.text) {
                    reader.readAsText(file);
                } else {
                    reader.readAsDataURL(file);
                }
            }
        }
    }

    private boolean rejected(Event event, File file) {
        FileRejectionReason reason = rejectionReason(file);
        if (reason != null) {
            rejectedHandler.forEach(h -> h.onRejected(event, component, file, reason));
            return true;
        }
        return false;
    }

    private FileRejectionReason rejectionReason(File file) {
        if (!acceptedFileTypes.matches(file.name, file.type)) {
            return FileRejectionReason.fileType;
        } else if (maxSize > 0 && file.size > maxSize) {
            return FileRejectionReason.fileSize;
        }
        return null;
    }

    // ------------------------------------------------------ events

    T onFileClear(FileClearHandler<T> handler) {
        clearHandler.add(handler);
        return component;
    }

    T onFileReadStart(FileReadHandler<T> handler) {
        readStartHandler.add(handler);
        return component;
    }

    T onFileReadFinished(FileReadHandler<T> handler) {
        readFinishedHandler.add(handler);
        return component;
    }

    T onFileReadFailed(FileErrorHandler<T> handler) {
        readFailedHandler.add(handler);
        return component;
    }

    T onFileRejected(FileRejectedHandler<T> handler) {
        rejectedHandler.add(handler);
        return component;
    }

    T onFileChange(ChangeHandler<T, File> handler) {
        fileChangeHandler.add(handler);
        return component;
    }

    T onDataChange(ChangeHandler<T, String> handler) {
        dataChangeHandler.add(handler);
        return component;
    }
}
