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
package org.patternfly.component.table;

import org.jboss.elemento.Elements;
import org.jboss.elemento.Id;
import org.patternfly.component.ComponentType;
import org.patternfly.component.button.Button;
import org.patternfly.core.Aria;
import org.patternfly.core.Dataset;

import static org.jboss.elemento.Elements.div;
import static org.patternfly.component.ComponentMessages.componentMessages;
import static org.patternfly.component.button.Button.button;
import static org.patternfly.component.form.Checkbox.checkbox;
import static org.patternfly.core.Aria.label;
import static org.patternfly.core.Attributes.role;
import static org.patternfly.core.Attributes.tabindex;
import static org.patternfly.core.Roles.cell;
import static org.patternfly.icon.IconSets.rhMicrons.caretDown;
import static org.patternfly.style.Classes.action;
import static org.patternfly.style.Classes.check;
import static org.patternfly.style.Classes.component;
import static org.patternfly.style.Classes.icon;
import static org.patternfly.style.Classes.modifier;
import static org.patternfly.style.Classes.table;
import static org.patternfly.style.Classes.td;
import static org.patternfly.style.Classes.toggle;

/** A data cell within a table row in a {@link Table} component. */
public class Td extends Cell<Td> {

    // ------------------------------------------------------ factory

    public static Td td() {
        return new Td(Id.unique(ComponentType.Table.id, SUB_COMPONENT_ID), null);
    }

    public static Td td(String column) {
        return new Td(Id.unique(ComponentType.Table.id, SUB_COMPONENT_ID), column);
    }

    public static Td td(String identifier, String column) {
        return new Td(identifier, column);
    }

    public static Td checkboxTd() {
        return new Td(Id.unique(ComponentType.Table.id, SUB_COMPONENT_ID, "checkbox"), null).addCheckbox();
    }

    public static Td expandableTd() {
        return new Td(Id.unique(ComponentType.Table.id, SUB_COMPONENT_ID, "expandable"), null)
                .addToggle();
    }

    // ------------------------------------------------------ instance

    public static final String SUB_COMPONENT_ID = "td";
    public static final String SUB_COMPONENT_NAME = "Td";
    static final String CHECKBOX_DATA_MARKER = "rowCheckbox";

    Td(String identifier, String column) {
        super(SUB_COMPONENT_ID, SUB_COMPONENT_NAME, identifier, Elements.td().css(component(table, td))
                .attr(tabindex, -1)
                .attr(role, cell)
                .element());
        if (column != null) {
            data(Dataset.label, column);
        }
    }

    // ------------------------------------------------------ add

    public Td addExpandableRowContent(ExpandableRowContent expandableRowContent) {
        return add(expandableRowContent);
    }

    // ------------------------------------------------------ builder

    /** Marks the cell to contain a single action */
    public Td action() {
        return css(modifier(action));
    }

    /** Marks the cell to contain multiple actions in a kebab dropdown */
    public Td actions() {
        return css(component(table, action));
    }

    @Override
    public Td that() {
        return this;
    }

    // ------------------------------------------------------ internal

    private Td addCheckbox() {
        String id = Id.unique(ComponentType.Table.id, SUB_COMPONENT_ID, "checkbox");
        css(component(table, check));
        aria(label, componentMessages().tableCheckRow());
        add(checkbox(id, id)
                .standalone()
                .applyTo(input -> {
                    input.aria(label, componentMessages().tableSelectRow());
                    input.data(CHECKBOX_DATA_MARKER);
                })
                .onChange((e, c, value) -> {
                    Table table = lookupComponent();
                    Tr tr = lookupSubComponent(Tr.SUB_COMPONENT_ID);
                    table.select(tr, value);
                })
        );
        return this;
    }

    private Td addToggle() {
        css(component(table, toggle));
        String id = Id.unique(ComponentType.Table.id, SUB_COMPONENT_ID, "checkbox");
        Button button = button();
        button.plain()
                .id(id)
                .aria(Aria.expanded, false)
                .aria(Aria.label, componentMessages().details())
                .icon(div().css(component(table, toggle, icon))
                        .add(caretDown())
                        .element())
                .onClick((e, b) -> {
                    Tr tr = lookupSubComponent(Tr.SUB_COMPONENT_ID);
                    tr.toggle();
                });
        add(button);
        return this;
    }
}
