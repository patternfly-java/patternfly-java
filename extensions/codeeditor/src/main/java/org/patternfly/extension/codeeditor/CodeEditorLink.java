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
package org.patternfly.extension.codeeditor;

import org.patternfly.component.button.Button;
import org.patternfly.core.Aria;
import org.patternfly.handler.ComponentHandler;

import elemental2.dom.HTMLElement;

import static org.jboss.elemento.EventType.click;
import static org.patternfly.component.button.Button.button;
import static org.patternfly.extension.codeeditor.CodeEditorMessages.codeEditorMessages;
import static org.patternfly.icon.IconSets.patternfly.help;

/** A link button in the {@link CodeEditor} header, such as "View shortcuts". */
public class CodeEditorLink extends CodeEditorSubComponent<HTMLElement, CodeEditorLink> {

    // ------------------------------------------------------ factory

    /**
     * Adds a link. The button should have the modifiers {@link Button#link()}.
     */
    public static CodeEditorLink codeEditorLink(Button button) {
        return new CodeEditorLink(button);
    }

    public static CodeEditorLink codeEditorViewShortcutsLink() {
        String text = codeEditorMessages().codeEditorViewShortcuts();
        return new CodeEditorLink(button().link().iconAndText(help(), text)).ariaLabel(text);
    }

    // ------------------------------------------------------ instance

    public static final String SUB_COMPONENT_ID = "cel";
    public static final String SUB_COMPONENT_NAME = "CodeEditorLink";

    private final HTMLElement buttonElement;

    CodeEditorLink(Button button) {
        super(SUB_COMPONENT_ID, SUB_COMPONENT_NAME, button.element());
        buttonElement = element();
    }

    // ------------------------------------------------------ builder

    public CodeEditorLink ariaLabel(String label) {
        if (buttonElement != null) {
            buttonElement.setAttribute(Aria.label, label);
        }
        return this;
    }

    @Override
    public CodeEditorLink that() {
        return this;
    }

    // ------------------------------------------------------ events

    public CodeEditorLink onClick(ComponentHandler<CodeEditor> handler) {
        buttonElement.addEventListener(click.name, e -> handler.handle(e, lookupComponent()));
        return this;
    }
}
