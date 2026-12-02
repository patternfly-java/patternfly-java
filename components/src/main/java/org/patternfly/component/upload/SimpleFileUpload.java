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

import java.util.function.Supplier;

import org.jboss.elemento.ElementContainerDelegate;
import org.jboss.elemento.HTMLContainerBuilder;
import org.jboss.elemento.HTMLInputElementBuilder;
import org.jboss.elemento.Id;
import org.patternfly.component.BaseComponent;
import org.patternfly.component.ComponentType;
import org.patternfly.component.Validatable;
import org.patternfly.component.ValidationStatus;
import org.patternfly.component.button.Button;
import org.patternfly.component.form.TextArea;
import org.patternfly.component.form.TextInput;
import org.patternfly.component.help.HelperText;
import org.patternfly.handler.ChangeHandler;
import org.patternfly.style.Classes;
import org.patternfly.style.Modifiers.Required;
import elemental2.dom.Element;
import elemental2.dom.Event;
import elemental2.dom.File;
import elemental2.dom.HTMLDivElement;
import elemental2.dom.HTMLElement;
import elemental2.dom.HTMLInputElement;
import elemental2.dom.Node;

import static elemental2.dom.DomGlobal.clearTimeout;
import static elemental2.dom.DomGlobal.setTimeout;
import static org.jboss.elemento.Elements.div;
import static org.jboss.elemento.Elements.failSafeRemoveFromParent;
import static org.jboss.elemento.Elements.insertAfter;
import static org.jboss.elemento.Elements.setVisible;
import static org.jboss.elemento.EventType.click;
import static org.patternfly.component.ValidationStatus.error;
import static org.patternfly.component.button.Button.button;
import static org.patternfly.component.form.TextArea.textArea;
import static org.patternfly.component.form.TextInput.textInput;
import static org.patternfly.component.form.TextInputType.text;
import static org.patternfly.component.spinner.Spinner.spinner;
import static org.patternfly.core.Aria.describedBy;
import static org.patternfly.core.Aria.label;
import static org.patternfly.core.Timeouts.LOADING_TIMEOUT;
import static org.patternfly.style.Classes.component;
import static org.patternfly.style.Classes.fileDetails;
import static org.patternfly.style.Classes.fileDetailsSpinner;
import static org.patternfly.style.Classes.fileSelect;
import static org.patternfly.style.Classes.fill;
import static org.patternfly.style.Classes.inputGroup;
import static org.patternfly.style.Classes.item;
import static org.patternfly.style.Classes.modifier;
import static org.patternfly.style.Modifiers.toggleModifier;
import static org.patternfly.style.Size.lg;

/**
 * A file upload component allows users to select and upload files by browsing or dragging and dropping.
 *
 * @see <a href=
 * "https://www.patternfly.org/components/file-upload/simple-file-upload">https://www.patternfly.org/components/file-upload/simple-file-upload</a>
 */
public class SimpleFileUpload extends BaseComponent<HTMLElement, SimpleFileUpload> implements
        ElementContainerDelegate<HTMLElement, SimpleFileUpload>,
        Required<HTMLElement, SimpleFileUpload>,
        Validatable<HTMLElement, SimpleFileUpload> {


    // ------------------------------------------------------ factory

    public static SimpleFileUpload simpleFileUpload(String id) {
        return new SimpleFileUpload(id);
    }

    // ------------------------------------------------------ instance

    private static final String DEFAULT_PLACEHOLDER = "Drag a file here or browse to upload";
    private static final String DEFAULT_UPLOAD_TEXT = "Upload";
    private static final String DEFAULT_CLEAR_TEXT = "Clear";

    private final TextInput filenameInput;
    private final Button uploadButton;
    private final Button clearButton;
    private final TextArea detailsTextArea;
    private final FileUpload<SimpleFileUpload> fileUpload;
    private final HTMLContainerBuilder<HTMLDivElement> detailsContainer;
    private final HTMLContainerBuilder<HTMLDivElement> customPreview;

    private double handle;
    private boolean allowEditingUploadedText;
    private AcceptedFileTypes acceptedFileTypes;
    private ValidationStatus status;
    private HTMLElement loadingIndicator;
    private HTMLElement helperTextContainer;

    SimpleFileUpload(String id) {
        super(ComponentType.SimpleFileUpload, div().css(component(Classes.fileUpload)).element());
        this.allowEditingUploadedText = false;
        this.status = ValidationStatus.default_;
        this.fileUpload = new FileUpload<>(this, id);

        String filenameId = Id.build(id, "filename");
        String uploadId = Id.build(id, "upload");
        String clearId = Id.build(id, "clear");
        String detailsId = Id.build(id, "details");

        filenameInput = textInput(text, filenameId)
                .readonly()
                .placeholder(DEFAULT_PLACEHOLDER)
                .aria(label, DEFAULT_PLACEHOLDER)
                .aria(describedBy, uploadId);
        uploadButton = button(DEFAULT_UPLOAD_TEXT).control().id(uploadId)
                .on(click, e -> fileUpload.fileInput.element().click());
        clearButton = button(DEFAULT_CLEAR_TEXT).control().id(clearId).disabled()
                .on(click, this::internalClear);
        detailsContainer = div().css(component(Classes.fileUpload, fileDetails));
        detailsTextArea = textArea(detailsId).onKeyup((e, c, value) -> clearButton.disabled(value.isEmpty()));
        customPreview = div();

        // Don't use add() - this implements ElementContainerDelegate!
        element().appendChild(fileUpload.fileInput.element());
        element().appendChild(div().css(component(Classes.fileUpload, fileSelect))
                .add(div().css(component(inputGroup))
                        .add(div().css(component(inputGroup, item), modifier(fill))
                                .add(filenameInput))
                        .add(div().css(component(inputGroup, item))
                                .add(uploadButton))
                        .add(div().css(component(inputGroup, item))
                                .add(clearButton)))
                .element());
        element().appendChild(detailsContainer.add(detailsTextArea).element());
        element().appendChild(customPreview.element());

        setVisible(detailsContainer, false);
        setVisible(customPreview, false);

        onFileClear((e, c, f) -> {
            clearTimeout(handle);
            loading(false);
            resetValidation();
            fileUpload.fileInput.value("");
            filenameInput.value("");
            detailsTextArea.value("");
            detailsTextArea.textArea().element().readOnly = false;
            clearButton.disabled();
        });

        onFileReadStart((e, c, f) -> {
            resetValidation();
            clearButton.disabled();
            handle = setTimeout(__ -> loading(true), LOADING_TIMEOUT);
        });

        onFileChange((e, c, file) -> {
            clearButton.disabled(false);
            filenameInput.value(file.name);
        });
        onFileReadFinished((e, c, f) -> {
            clearTimeout(handle);
            loading(false);
        });
        onDataChange((e, c, data) -> {
            if (!allowEditingUploadedText) {
                detailsTextArea.textArea().element().readOnly = true;
            }
            details(data);
        });

        onFileRejected((e, c, f, r) -> {
            clearTimeout(handle);
            loading(false);
            fileUpload.fileInput.value("");
            validated(error);
        });

        onFileReadFailed((e, c, f, de) -> {
            clearTimeout(handle);
            loading(false);
            validated(error);
        });
    }

    @Override
    public Element containerDelegate() {
        return customPreview.element();
    }

    // ------------------------------------------------------ add

    @Override
    public SimpleFileUpload add(String text) {
        setVisible(customPreview, true);
        return ElementContainerDelegate.super.add(text);
    }

    @Override
    public SimpleFileUpload add(Node node) {
        setVisible(customPreview, true);
        return ElementContainerDelegate.super.add(node);
    }

    @Override
    public SimpleFileUpload add(Supplier<Node> supplier) {
        setVisible(customPreview, true);
        return ElementContainerDelegate.super.add(supplier);
    }

    /** Adds helper text below the component. */
    public SimpleFileUpload addHelperText(HelperText helperText) {
        return add(helperText);
    }

    /** Adds helper text below the component. */
    public SimpleFileUpload add(HelperText helperText) {
        failSafeHelperTextContainer().appendChild(helperText.element());
        return this;
    }

    // ------------------------------------------------------ builder

    public SimpleFileUpload allowEditingUploadedText() {
        return allowEditingUploadedText(true);
    }

    public SimpleFileUpload allowEditingUploadedText(boolean allowEdit) {
        this.allowEditingUploadedText = allowEdit;
        return this;
    }

    /** Hides the file details textarea below the file select area. */
    public SimpleFileUpload hideDetails() {
        return hideDetails(true);
    }

    /** Shows or hides the file details textarea below the file select area. */
    public SimpleFileUpload hideDetails(boolean hideDetails) {
        setVisible(detailsContainer, !hideDetails);
        return this;
    }

    /** Sets the placeholder text for the filename input. */
    public SimpleFileUpload placeholder(String placeholder) {
        filenameInput.placeholder(placeholder);
        return this;
    }

    /** Sets the text for the clear button. */
    public SimpleFileUpload clearButtonText(String text) {
        clearButton.text(text);
        return this;
    }

    /** Sets the text for the upload button. */
    public SimpleFileUpload uploadButtonText(String text) {
        uploadButton.text(text);
        return this;
    }

    /**
     * Restricts the accepted file types. The value is a comma-separated list of file extensions (e.g. {@code .csv}), MIME types
     * (e.g. {@code text/csv}), or wildcard MIME types (e.g. {@code image/*}). The value is used as {@code accept} attribute of
     * the file input and to validate files that are selected or dropped. Files that don't match are rejected and reported to
     * the handlers registered with {@link #onFileRejected(FileRejectedHandler)}.
     */
    public SimpleFileUpload accept(String accept) {
        return fileUpload.accept(accept);
    }

    /**
     * Restricts the maximum file size in bytes. Files that are larger are rejected and reported to the handlers registered with
     * {@link #onFileRejected(FileRejectedHandler)}. A value {@code <= 0} means no restriction.
     */
    public SimpleFileUpload maxSize(long maxSize) {
        return fileUpload.maxSize(maxSize);
    }

    public SimpleFileUpload type(FileReaderType type) {
        setVisible(detailsContainer, true);
        return fileUpload.type(type);
    }

    /** Same as {@linkplain #loading(boolean) loading(true)} */
    public SimpleFileUpload loading() {
        return loading(true);
    }

    /** Shows or hides the loading spinner. */
    public SimpleFileUpload loading(boolean loading) {
        toggleModifier(that(), element(), Classes.loading, loading);
        uploadButton.disabled(loading);
        if (loading && loadingIndicator == null) {
            insertAfter(failSafeLoadingIndicator(), detailsTextArea.element());
        } else {
            failSafeRemoveFromParent(loadingIndicator);
            loadingIndicator = null;
        }
        return this;
    }

    /** Makes the file details textarea read-only. */
    public SimpleFileUpload readonly() {
        return readonly(true);
    }

    /** Makes or unmakes the file details textarea read-only. */
    public SimpleFileUpload readonly(boolean readonly) {
        detailsTextArea.readonly(readonly);
        return this;
    }

    @Override
    public SimpleFileUpload validated(ValidationStatus status) {
        this.status = status;
        this.detailsTextArea.validated(status);
        return this;
    }

    @Override
    public SimpleFileUpload that() {
        return this;
    }

    // ------------------------------------------------------ events

    public SimpleFileUpload onFileClear(FileClearHandler<SimpleFileUpload> handler) {
        return fileUpload.onFileClear(handler);
    }

    public SimpleFileUpload onFileReadStart(FileReadHandler<SimpleFileUpload> handler) {
        return fileUpload.onFileReadStart(handler);
    }

    public SimpleFileUpload onFileReadFinished(FileReadHandler<SimpleFileUpload> handler) {
        return fileUpload.onFileReadFinished(handler);
    }

    public SimpleFileUpload onFileReadFailed(FileErrorHandler<SimpleFileUpload> handler) {
        return fileUpload.onFileReadFailed(handler);
    }

    /**
     * Adds a handler that is called when a file was rejected because of its {@linkplain #accept(String) type} or
     * {@linkplain #maxSize(long) size}.
     */
    public SimpleFileUpload onFileRejected(FileRejectedHandler<SimpleFileUpload> handler) {
        return fileUpload.onFileRejected(handler);
    }

    public SimpleFileUpload onFileChange(ChangeHandler<SimpleFileUpload, File> handler) {
        return fileUpload.onFileChange(handler);
    }

    public SimpleFileUpload onDataChange(ChangeHandler<SimpleFileUpload, String> handler) {
        return fileUpload.onDataChange(handler);
    }

    // ------------------------------------------------------ api

    /** Clears the filename, file content, and resets the file input. */
    public void clear() {
        internalClear(new Event(""));
    }

    @Override
    public void resetValidation() {
        validated(ValidationStatus.default_);
    }

    public HTMLInputElementBuilder<HTMLInputElement> fileInput() {
        return fileUpload.fileInput;
    }

    /** Returns the file details text content. */
    public String details() {
        return detailsTextArea.value();
    }

    public void details(String details) {
        detailsTextArea.value(details);
    }

    /** Returns the current validation status. */
    public ValidationStatus validationStatus() {
        return status;
    }

    // ------------------------------------------------------ internal

    private HTMLElement failSafeLoadingIndicator() {
        if (loadingIndicator == null) {
            loadingIndicator = div().css(component(Classes.fileUpload, fileDetailsSpinner))
                    .add(spinner(lg))
                    .element();
        }
        return loadingIndicator;
    }

    private HTMLElement failSafeHelperTextContainer() {
        if (helperTextContainer == null) {
            element().appendChild(helperTextContainer = div().css(component(Classes.fileUpload, Classes.helperText)).element());
        }
        return helperTextContainer;
    }

    private void internalClear(Event event) {
        fileUpload.clear(event);
    }
}
