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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;

import org.gwtproject.event.shared.HandlerRegistration;
import org.jboss.elemento.By;
import org.jboss.elemento.Elements;
import org.jboss.elemento.HTMLContainerBuilder;
import org.jboss.elemento.Id;
import org.jboss.elemento.logger.Logger;
import org.patternfly.async.AsyncStatus;
import org.patternfly.component.ComponentType;
import org.patternfly.component.Expandable;
import org.patternfly.component.tree.TreeViewItem;
import org.patternfly.core.AddItemHandler;
import org.patternfly.core.Aria;
import org.patternfly.core.AurHandler;
import org.patternfly.core.ComponentContext;
import org.patternfly.core.Dataset;
import org.patternfly.core.HasIdentifier;
import org.patternfly.core.HasItems;
import org.patternfly.core.RemoveItemHandler;
import org.patternfly.core.UpdateItemHandler;
import org.patternfly.handler.ToggleHandler;
import org.patternfly.style.Classes;

import elemental2.dom.Event;
import elemental2.dom.HTMLButtonElement;
import elemental2.dom.HTMLElement;
import elemental2.dom.HTMLInputElement;
import elemental2.dom.HTMLTableRowElement;
import elemental2.promise.Promise;

import static elemental2.dom.DomGlobal.clearTimeout;
import static elemental2.dom.DomGlobal.setTimeout;
import static java.util.Collections.emptyList;
import static org.jboss.elemento.Elements.button;
import static org.jboss.elemento.Elements.failSafeRemoveFromParent;
import static org.jboss.elemento.Elements.insertAfter;
import static org.jboss.elemento.Elements.isAttached;
import static org.jboss.elemento.Elements.removeChildrenFrom;
import static org.jboss.elemento.EventType.bind;
import static org.jboss.elemento.EventType.click;
import static org.jboss.elemento.EventType.keydown;
import static org.jboss.elemento.Key.Enter;
import static org.jboss.elemento.Key.Spacebar;
import static org.patternfly.async.AsyncStatus.pending;
import static org.patternfly.async.AsyncStatus.rejected;
import static org.patternfly.async.AsyncStatus.resolved;
import static org.patternfly.async.AsyncStatus.static_;
import static org.patternfly.component.ComponentMessages.componentMessages;
import static org.patternfly.component.spinner.Spinner.spinner;
import static org.patternfly.component.table.TitleCell.titleCell;
import static org.patternfly.core.Attributes.role;
import static org.patternfly.core.Roles.row;
import static org.patternfly.core.Timeouts.LOADING_TIMEOUT;
import static org.patternfly.icon.IconSets.rhUi.errorFill;
import static org.patternfly.style.Classes.component;
import static org.patternfly.style.Classes.expandable;
import static org.patternfly.style.Classes.expanded;
import static org.patternfly.style.Classes.modifier;
import static org.patternfly.style.Classes.selected;
import static org.patternfly.style.Classes.table;
import static org.patternfly.style.Classes.toggle;
import static org.patternfly.style.Classes.tr;
import static org.patternfly.style.Size.md;

// TODO Add Aria.setsize and Aria.posinset for child rows

/** A table row within a {@link Table} component. */
public class Tr extends TableSubComponent<HTMLTableRowElement, Tr> implements
        ComponentContext<HTMLTableRowElement, Tr>,
        Expandable<HTMLTableRowElement, Tr>,
        HasItems<HTMLTableRowElement, Tr, Cell<?>>,
        HasIdentifier<HTMLTableRowElement, Tr> {

    // ------------------------------------------------------ factory

    /**
     * Factory method to create a new instance of this component.
     */
    public static Tr tr(String identifier) {
        return new Tr(identifier);
    }

    public static Tr expandableTr(String identifier) {
        return new Tr(identifier).css(component(table, expandable, row));
    }

    // ------------------------------------------------------ instance

    public static final String SUB_COMPONENT_ID = "tr";
    public static final String SUB_COMPONENT_NAME = "Tr";
    private static final Logger logger = Logger.getLogger(Tr.class.getName());
    private static final BiFunction<Integer, Integer, Tr> loading = (colspan, level) -> placeholder(tr(
            Id.unique(ComponentType.Table.id, SUB_COMPONENT_ID, "loading"))
            .aria(Aria.level, level)
            .aria(Aria.setsize, 1)
            .aria(Aria.posinset, 1)
            .addTitleCell(titleCell().colSpan(colspan)
                    .icon(spinner(md, componentMessages().loading()).element())
                    .text(componentMessages().loading())));
    private static final BiFunction<Integer, Integer, Tr> error = (colspan, level) -> placeholder(tr(
            Id.unique(ComponentType.TreeView.id, SUB_COMPONENT_ID, "error"))
            .aria(Aria.level, level)
            .aria(Aria.setsize, 1)
            .aria(Aria.posinset, 1)
            .addTitleCell(titleCell().colSpan(colspan)
                    .icon(errorFill())
                    .text(componentMessages().error())));

    Tbody tbody;
    private final String identifier;
    private final Map<String, Cell<?>> items;
    private final Map<String, Object> data;
    private final List<ToggleHandler<Tr>> toggleHandler;
    private final LinkedList<Tr> children;
    private final AurHandler<Tr, Cell<?>> aur;
    private Tr parent;
    private TitleCell titleCell;
    private AsyncStatus status;
    private HandlerRegistration clickHandler;
    private HandlerRegistration keyHandler;
    private Function<Tr, Promise<Iterable<Tr>>> asyncChildren;
    private boolean placeholder;

    Tr(String identifier) {
        super(SUB_COMPONENT_ID, SUB_COMPONENT_NAME, Elements.tr().css(component(table, tr))
                .attr(role, row)
                .data(Dataset.identifier, identifier)
                .element());
        this.identifier = identifier;
        this.items = new LinkedHashMap<>();
        this.aur = new AurHandler<>(this);
        this.data = new HashMap<>();
        this.toggleHandler = new ArrayList<>();
        this.children = new LinkedList<>();
        this.status = static_;
        storeSubComponent();
    }

    // ------------------------------------------------------ add

    @Override
    public Tr add(Cell<?> item) {
        Cell<?> existing = items.get(item.identifier());
        if (existing != null) {
            failSafeRemoveFromParent(existing);
        }
        items.put(item.identifier(), item);
        add(item.element());
        return aur.added(item);
    }

    public Tr addTitleCell(TitleCell titleCell) {
        return add(titleCell);
    }

    public Tr add(TitleCell titleCell) {
        this.titleCell = titleCell;
        this.titleCell.tr = this;
        return add(titleCell.element());
    }

    public Tr addChildren(Function<Tr, Promise<Iterable<Tr>>> children) {
        return add(children);
    }

    public Tr add(Function<Tr, Promise<Iterable<Tr>>> children) {
        status = pending;
        asyncChildren = children;
        return this;
    }

    public <T> Tr addChildren(Iterable<T> items, Function<T, Tr> display) {
        for (T item : items) {
            Tr tr = display.apply(item);
            addChild(tr);
        }
        return that();
    }

    public Tr addChild(Tr child) {
        return add(child);
    }

    public Tr add(Tr child) {
        // compute the anchor before adding the child: new rows go after the subtree of the current last child
        HTMLElement after = lastDescendantElement();
        children.add(child);
        // if the siblings are not yet in the DOM, finishChildren() will insert the child later
        if (isAttached(element()) && isAttached(after)) {
            insertChild(child, after);
            if (titleCell != null) {
                titleCell.addToggle();
            }
        }
        return this;
    }

    // ------------------------------------------------------ builder

    public Tr clickable() {
        return clickable(true);
    }

    public Tr clickable(boolean clickable) {
        if (clickable) {
            element().tabIndex = 0;
            classList().add(modifier(Classes.clickable));
            clickHandler = bind(element(), click, e -> {
                // Leniently, because the event might bubble up from an action in a <td>
                // If that action had removed the <tr>, the lookup would fail.
                Table table = lookupComponent(true);
                if (table != null) {
                    table.select(this);
                }
            });
            keyHandler = bind(element(), keydown, e -> {
                // Only handle keys pressed on the row itself, not on controls inside the row (e.g. the
                // expand toggle). Otherwise preventDefault() would suppress the control's own activation.
                if (e.target == element() && (Enter.match(e) || Spacebar.match(e))) {
                    e.preventDefault();
                    Table table = lookupComponent();
                    table.select(this);
                }
            });
        } else {
            element().tabIndex = -1;
            classList().remove(modifier(Classes.clickable));
            if (clickHandler != null) {
                clickHandler.removeHandler();
            }
            if (keyHandler != null) {
                keyHandler.removeHandler();
            }
        }
        return this;
    }

    @Override
    public <T> Tr store(String key, T value) {
        data.put(key, value);
        return this;
    }

    @Override
    public Tr that() {
        return this;
    }

    // ------------------------------------------------------ events

    @Override
    public Tr onAdd(AddItemHandler<Tr, Cell<?>> onAdd) {
        return aur.onAdd(onAdd);
    }

    @Override
    public Tr onUpdate(UpdateItemHandler<Tr, Cell<?>> onUpdate) {
        return aur.onUpdate(onUpdate);
    }

    @Override
    public Tr onRemove(RemoveItemHandler<Tr, Cell<?>> onRemove) {
        return aur.onRemove(onRemove);
    }

    public Tr onToggle(ToggleHandler<Tr> toggleHandler) {
        this.toggleHandler.add(toggleHandler);
        return this;
    }

    // ------------------------------------------------------ api

    @Override
    public void collapse(boolean fireEvent) {
        if (expanded()) {
            Table table = lookupComponent();
            if (table.type == TableType.expandable) {
                classList().remove(modifier(expanded));
                if (tbody != null) {
                    tbody.classList().remove(modifier(expanded));
                    HTMLElement trElement = tbody.querySelector(
                            By.element("tr").and(By.classname(component(Classes.table, expandable, row))));
                    if (trElement != null) {
                        HTMLContainerBuilder<HTMLTableRowElement> expandableTr = Elements.tr(trElement);
                        expandableTr.classList().remove(modifier(expanded));
                        expandableTr.attr("hidden", true);
                        expandableTr.attr("inert", true);
                    }
                }
                HTMLElement buttonElement = querySelector(By
                        .element("td")
                        .and(By.classname(component(Classes.table, toggle))
                                .child(By.element("button"))));
                if (buttonElement != null) {
                    HTMLContainerBuilder<HTMLButtonElement> button = button(buttonElement);
                    button.aria(Aria.expanded, false);
                    button.classList().remove(modifier(expanded));
                }

            } else if (table.type == TableType.treeTable) {
                Expandable.collapse(element(), element(), null);
                List<Tr> allChildren = new ArrayList<>();
                collectAllChildren(allChildren);
                for (Tr child : allChildren) {
                    child.element().hidden = HTMLElement.HiddenUnionType.of(true);
                }
                if (titleCell != null) {
                    titleCell.collapse();
                }
            }
            if (fireEvent) {
                toggleHandler.forEach(th -> th.onToggle(new Event(""), this, false));
            }
        }
    }

    @Override
    public void expand(boolean fireEvent) {
        if (!expanded()) {
            Table table = lookupComponent();
            if (table.type == TableType.expandable) {
                classList().add(modifier(expanded));
                if (tbody != null) {
                    tbody.classList().add(modifier(expanded));
                    HTMLElement trElement = tbody.querySelector(
                            By.element("tr").and(By.classname(component(Classes.table, expandable, row))));
                    if (trElement != null) {
                        trElement.classList.add(modifier(expanded));
                        trElement.removeAttribute("hidden");
                        trElement.removeAttribute("inert");
                    }
                }
                HTMLElement buttonElement = querySelector(By
                        .element("td")
                        .and(By.classname(component(Classes.table, toggle))
                                .child(By.element("button"))));
                if (buttonElement != null) {
                    HTMLContainerBuilder<HTMLButtonElement> button = button(buttonElement);
                    button.aria(Aria.expanded, true);
                    button.classList().add(modifier(expanded));
                }

            } else if (table.type == TableType.treeTable) {
                Expandable.expand(element(), element(), null);
                List<Tr> allChildren = new ArrayList<>();
                collectAllChildren(allChildren);
                for (Tr child : allChildren) {
                    boolean parentExpanded = child.parent != null && Boolean.parseBoolean(
                            child.parent.element().getAttribute(Aria.expanded));
                    child.element().hidden = HTMLElement.HiddenUnionType.of(!parentExpanded);
                }
                if (titleCell != null) {
                    titleCell.expand();
                }
            }
            if (fireEvent) {
                toggleHandler.forEach(th -> th.onToggle(new Event(""), this, true));
            }
        }
    }

    public Promise<Iterable<TreeViewItem>> load() {
        if (status == pending && asyncChildren != null) {
            // show loading indicator after a given timeout
            Table tbl = lookupComponent();
            Tr[] loadingItem = new Tr[1];
            double handle = setTimeout(__ -> {
                loadingItem[0] = loading.apply(tbl.columns(), currentLevel());
                insertAfter(loadingItem[0].element(), element());
            }, LOADING_TIMEOUT);

            // load items
            this.children.clear();
            return asyncChildren.apply(this)
                    .then(children -> {
                        status = resolved;
                        clearTimeout(handle);
                        failSafeRemoveFromParent(loadingItem[0]);

                        HTMLElement after = element();
                        for (Tr tr : children) {
                            after = insertChild(tr, after);
                            this.children.add(tr);
                        }
                        if (this.children.isEmpty() && titleCell != null) {
                            titleCell.removeToggle();
                            collapse(false);
                        }
                        return Promise.resolve(children);
                    })
                    .catch_(error -> {
                        status = rejected;
                        clearTimeout(handle);
                        failSafeRemoveFromParent(loadingItem[0]);
                        logger.error("Unable to load items for %o - %s: %s", element(), identifier, error);
                        Tr errorItem = Tr.error.apply(tbl.columns(), currentLevel());
                        internalAddChild(errorItem, element());
                        children.add(errorItem);
                        return Promise.reject(error);
                    });
        } else {
            return Promise.resolve(emptyList());
        }
    }

    public void reset() {
        if (status == resolved || status == rejected) {
            status = pending;
            collapse(false);
            for (Tr child : children) {
                failSafeRemoveFromParent(child);
                child.reset();
            }
            children.clear();
            if (titleCell != null) {
                titleCell.addToggle();
            }
        }
    }

    @Override
    public Iterator<Cell<?>> iterator() {
        return items.values().iterator();
    }

    @Override
    public int size() {
        return items.size();
    }

    @Override
    public boolean isEmpty() {
        return items.isEmpty();
    }

    @Override
    public boolean contains(String identifier) {
        return items.containsKey(identifier);
    }

    @Override
    public Cell<?> item(String identifier) {
        return items.get(identifier);
    }

    @Override
    public void updateItem(Cell<?> item) {
        replaceItemElement(item, (oldItem, newItem) -> {
            items.put(newItem.identifier(), newItem);
            aur.updated(oldItem, newItem);
        });
    }

    @Override
    public void removeItem(String identifier) {
        Cell<?> item = items.remove(identifier);
        failSafeRemoveFromParent(item);
        aur.removed(item);
    }

    @Override
    public void clear() {
        removeChildrenFrom(element());
        Iterator<Cell<?>> iterator = items.values().iterator();
        while (iterator.hasNext()) {
            Cell<?> item = iterator.next();
            iterator.remove();
            aur.removed(item);
        }
    }

    @Override
    public String identifier() {
        return identifier;
    }

    @Override
    public boolean has(String key) {
        return data.containsKey(key);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        if (data.containsKey(key)) {
            return (T) data.get(key);
        }
        return null;
    }

    // ------------------------------------------------------ internal

    void markSelected(boolean selected) {
        HTMLInputElement checkbox = querySelector(By.data(Td.CHECKBOX_DATA_MARKER));
        if (checkbox != null) {
            checkbox.checked = selected;
        } else {
            classList().toggle(modifier(Classes.selected), selected);
        }
        if (selected) {
            aria(Aria.label, componentMessages().tableRowSelected());
        } else {
            element().removeAttribute(Aria.label);
        }
    }

    boolean isSelected() {
        HTMLInputElement checkbox = querySelector(By.data(Td.CHECKBOX_DATA_MARKER));
        if (checkbox != null) {
            return checkbox.checked;
        } else {
            return element().classList.contains(modifier(selected));

        }
    }

    void finishChildren() {
        if (!children.isEmpty()) {
            HTMLElement after = element();
            for (Tr child : children) {
                after = insertChild(child, after);
            }
            if (titleCell != null) {
                titleCell.addToggle();
            }
        } else if (status == pending && asyncChildren != null) {
            if (titleCell != null) {
                titleCell.addToggle();
            }
        }
    }

    /**
     * Returns all descendant rows (children, grandchildren, ...) in document order, without the placeholder rows shown
     * while loading or after an error.
     */
    List<Tr> descendants() {
        List<Tr> descendants = new ArrayList<>();
        collectAllChildren(descendants);
        descendants.removeIf(tr -> tr.placeholder);
        return descendants;
    }

    /** Collects all descendant rows in document order (depth-first), including placeholder rows. */
    private void collectAllChildren(List<Tr> allChildren) {
        for (Tr child : children) {
            allChildren.add(child);
            child.collectAllChildren(allChildren);
        }
    }

    private static Tr placeholder(Tr tr) {
        tr.placeholder = true;
        return tr;
    }

    /**
     * Inserts the child and its subtree after the given element.
     *
     * @return the last element of the inserted subtree, to be used as anchor for the next sibling
     */
    private HTMLElement insertChild(Tr child, HTMLElement after) {
        internalAddChild(child, after);
        child.finishChildren();
        return child.lastDescendantElement();
    }

    /** Returns the element of the last row in this row's subtree, or this row's element if it has no children. */
    private HTMLElement lastDescendantElement() {
        return children.isEmpty() ? element() : children.getLast().lastDescendantElement();
    }

    private void internalAddChild(Tr child, HTMLElement after) {
        child.tbody = tbody;
        child.parent = this;
        child.element().hidden =
                HTMLElement.HiddenUnionType.of(!Boolean.parseBoolean(element().getAttribute(Aria.expanded)));
        int currentLevel = currentLevel();
        if (currentLevel > 0) {
            child.aria(Aria.level, currentLevel + 1);
        }
        insertAfter(child.element(), after);
    }

    private int currentLevel() {
        int level = -1;
        String attribute = element().getAttribute("aria-level");
        try {
            level = Integer.parseInt(attribute);
        } catch (NumberFormatException ignored) {}
        return level;
    }
}
