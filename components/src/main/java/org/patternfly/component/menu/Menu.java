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
package org.patternfly.component.menu;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

import org.gwtproject.event.shared.HandlerRegistration;
import org.jboss.elemento.Attachable;
import org.jboss.elemento.By;
import org.jboss.elemento.Id;
import org.jboss.elemento.logger.Logger;
import org.patternfly.component.BaseComponent;
import org.patternfly.component.ComponentType;
import org.patternfly.component.SelectionMode;
import org.patternfly.component.textinputgroup.BaseSearchInputGroup;
import org.patternfly.core.Aria;
import org.patternfly.handler.MultiSelectHandler;
import org.patternfly.handler.SelectHandler;
import org.patternfly.style.Classes;
import org.patternfly.style.Modifiers.Plain;

import elemental2.core.JsArray;
import elemental2.dom.Element;
import elemental2.dom.Event;
import elemental2.dom.HTMLDivElement;
import elemental2.dom.HTMLElement;
import elemental2.dom.KeyboardEvent;
import elemental2.dom.MutationRecord;
import elemental2.dom.Node;
import elemental2.dom.NodeList;
import elemental2.promise.Promise;

import static elemental2.dom.DomGlobal.document;
import static elemental2.dom.DomGlobal.window;
import static java.util.Collections.emptyList;
import static java.util.stream.Collectors.toList;
import static org.jboss.elemento.Elements.div;
import static org.jboss.elemento.Elements.failSafeRemoveFromParent;
import static org.jboss.elemento.EventType.bind;
import static org.jboss.elemento.EventType.keydown;
import static org.jboss.elemento.EventType.keyup;
import static org.jboss.elemento.Key.ArrowDown;
import static org.jboss.elemento.Key.ArrowLeft;
import static org.jboss.elemento.Key.ArrowRight;
import static org.jboss.elemento.Key.ArrowUp;
import static org.jboss.elemento.Key.Enter;
import static org.jboss.elemento.Key.Spacebar;
import static org.patternfly.async.AsyncStatus.pending;
import static org.patternfly.component.ComponentMessages.componentMessages;
import static org.patternfly.component.SelectionMode.click;
import static org.patternfly.component.SelectionMode.group;
import static org.patternfly.component.SelectionMode.single;
import static org.patternfly.component.divider.Divider.divider;
import static org.patternfly.component.divider.DividerType.hr;
import static org.patternfly.component.menu.MenuFooter.menuFooter;
import static org.patternfly.component.menu.MenuHeader.menuHeader;
import static org.patternfly.style.Classes.component;
import static org.patternfly.style.Classes.disabled;
import static org.patternfly.style.Classes.divider;
import static org.patternfly.style.Classes.favorited;
import static org.patternfly.style.Classes.filtered;
import static org.patternfly.style.Classes.flyout;
import static org.patternfly.style.Classes.menu;
import static org.patternfly.style.Classes.modifier;
import static org.patternfly.style.Classes.scrollable;
import static org.patternfly.style.Variable.componentVar;
import static org.patternfly.style.Variables.MaxHeight;

/**
 * A menu is a list of options or actions that users can choose from. It can be used in a variety of contexts whenever the user
 * needs to choose between multiple values, options, or actions. A menu is most often paired with a {@link MenuToggle} as its
 * trigger, but can also be used inline or can be attached to other interactable elements to toggle it open and close.
 * <p>
 * {@snippet class = MenuDemo region = menu}
 *
 * @see <a href="https://www.patternfly.org/components/menu">https://www.patternfly.org/components/menu</a>
 */
public class Menu extends BaseComponent<HTMLDivElement, Menu> implements
        Attachable,
        Plain<HTMLDivElement, Menu> {

    // ------------------------------------------------------ factory

    public static Menu menu(MenuType menuType, SelectionMode selectionMode) {
        return new Menu(menuType, selectionMode);
    }

    // ------------------------------------------------------ instance

    private static final Logger logger = Logger.getLogger(Menu.class.getName());

    final String menuName;
    final MenuType menuType;
    final SelectionMode selectionMode;
    final List<MenuActionHandler> actionHandler;
    boolean favorites;
    MenuContent content;
    private final List<SelectHandler<MenuItem>> selectHandler;
    private final List<MultiSelectHandler<Menu, MenuItem>> multiSelectHandler;
    private MenuItem noResultsItem;
    private HandlerRegistration keyHandler;
    private HandlerRegistration keyupHandler;
    // Flag to swallow the keyup event after the menu consumed an Enter/Space keydown for item selection.
    // Without this, the keyup bubbles out of the menu into parent components (e.g., a search input group)
    // and triggers unintended actions there.
    private boolean enterConsumed;

    Menu(MenuType menuType, SelectionMode selectionMode) {
        super(ComponentType.Menu, div().css(component(menu)).element());
        this.menuType = menuType;
        this.selectionMode = selectionMode;
        this.menuName = Id.unique(componentType().id, "name"); // a common name for the checkboxes
        this.actionHandler = new ArrayList<>();
        this.selectHandler = new ArrayList<>();
        this.multiSelectHandler = new ArrayList<>();
        componentVar(component(menu), "TransitionDuration").applyTo(this).set(0);
        storeComponent();
        Attachable.register(this, this);
    }

    @Override
    public void attach(MutationRecord mutationRecord) {
        allowTabFirstItem();
        keyHandler = bind(window, keydown, this::keyHandler);
        keyupHandler = bind(element(), keyup, this::keyupHandler);
    }

    @Override
    public void detach(MutationRecord mutationRecord) {
        if (keyHandler != null) {
            keyHandler.removeHandler();
        }
        if (keyupHandler != null) {
            keyupHandler.removeHandler();
        }
    }

    // ------------------------------------------------------ add

    /**
     * Shortcut for {@code addHeader(menuHeader(text))}
     */
    public Menu addHeader(String text) {
        return addHeader(menuHeader(text));
    }

    public Menu addHeader(MenuHeader header) {
        return add(header);
    }

    public Menu addContent(MenuContent content) {
        return add(content);
    }

    // override to ensure internal wiring
    public Menu add(MenuContent content) {
        this.content = content;
        add(content.element());
        return this;
    }

    /**
     * Shortcut for {@code addFooter(menuFooter(text))}
     */
    public Menu addFooter(String text) {
        return addFooter(menuFooter(text));
    }

    public Menu addFooter(MenuFooter footer) {
        return add(footer);
    }

    public Menu addSearch(MenuSearch search) {
        return add(search);
    }

    public Menu addDivider() {
        return add(divider(hr));
    }

    // ------------------------------------------------------ builder

    public Menu favorites() {
        favorites = true;
        return this;
    }

    public Menu flyout() {
        return css(modifier(flyout));
    }

    /** Sets the {@code --pf-v5-c-menu__content--MaxHeight} variable to the specified value */
    public Menu height(String height) {
        return componentVar(component(menu, Classes.content), MaxHeight).applyTo(this).set(height);
    }

    /**
     * Sets the error indicator supplier for all menu lists. Pass {@code null} to disable the indicator.
     */
    public Menu error(Supplier<MenuItem> error) {
        doForAllMenuLists(list -> list.error(error));
        return this;
    }

    /**
     * Sets the loading indicator supplier for all menu lists. Pass {@code null} to disable the indicator.
     */
    public Menu loading(Supplier<MenuItem> loading) {
        doForAllMenuLists(list -> list.loading(loading));
        return this;
    }

    /**
     * Sets the "no items" indicator supplier for all menu lists. Pass {@code null} to disable the indicator. When disabled, the
     * menu will simply remain empty (and typically collapse) when async items return an empty result.
     */
    public Menu noItems(Supplier<MenuItem> noItems) {
        doForAllMenuLists(list -> list.noItems(noItems));
        return this;
    }

    public Menu scrollable() {
        return css(modifier(scrollable));
    }

    @Override
    public Menu that() {
        return this;
    }

    // ------------------------------------------------------ events

    public Menu onAction(MenuActionHandler actionHandler) {
        this.actionHandler.add(actionHandler);
        return this;
    }

    public Menu onSingleSelect(SelectHandler<MenuItem> selectHandler) {
        this.selectHandler.add(selectHandler);
        return this;
    }

    public Menu onMultiSelect(MultiSelectHandler<Menu, MenuItem> selectHandler) {
        this.multiSelectHandler.add(selectHandler);
        return this;
    }

    // ------------------------------------------------------ api

    /**
     * Sets the `tabIndex` property of the first focusable item within a menu to `0`, allowing it to be reachable via the Tab
     * key. Focusable items are identified as non-disabled `<button>` or `<a>` elements within a `<ul>` container. This method
     * ensures accessibility by enabling keyboard navigation to the first actionable item in the menu. It should be called after
     * the menu items have changed (e.g., after filtering or searching items).
     */
    public void allowTabFirstItem() {
        HTMLElement first = querySelector(By.selector("ul button:not(:disabled), ul a:not(:disabled)"));
        if (first != null) {
            first.tabIndex = 0;
        }
    }

    /**
     * Handles arrow up/down events when focus is <em>outside</em> the menu (e.g., in a {@link MenuToggle} search input or a
     * {@link BaseSearchInputGroup} text field). Moves focus to the first (ArrowDown) or last (ArrowUp) navigable menu item.
     * <p>
     * This method is the entry point into menu keyboard navigation. Once focus has moved inside the menu,
     * {@link #handleArrows(KeyboardEvent, HTMLElement, JsArray)} takes over and cycles through items relative to the current
     * position.
     *
     * @param event the keyboard event triggered when an arrow key is pressed
     */
    public void cursorNavigation(Event event) {
        boolean arrowUp = ArrowUp.match(event);
        boolean arrowDown = ArrowDown.match(event);
        if (arrowUp || arrowDown) {
            event.preventDefault();
            JsArray<HTMLElement> navigableElements = navigableElement(element());
            if (navigableElements.length > 0) {
                HTMLElement target = getFocusableElement(
                        navigableElements.at(arrowDown ? 0 : navigableElements.length - 1));
                if (target != null) {
                    target.focus();
                }
            }
        }
    }

    /** Moves the focus to the first navigable menu item, if there is one. */
    void focusFirstItem() {
        JsArray<HTMLElement> navigableElements = navigableElement(element());
        if (navigableElements.length > 0) {
            HTMLElement target = getFocusableElement(navigableElements.at(0));
            if (target != null) {
                target.focus();
            }
        }
    }

    public MenuItem findItem(String identifier) {
        MenuItem menuItem = null;
        if (content != null) {
            for (Iterator<MenuGroup> iterator = content.groups.iterator(); iterator.hasNext() && menuItem == null; ) {
                MenuGroup group = iterator.next();
                if (group.list != null) {
                    menuItem = group.list.items.get(identifier);
                }
            }
            if (menuItem == null) {
                if (content.list != null) {
                    menuItem = content.list.items.get(identifier);
                }
            }
        }
        return menuItem;
    }

    /**
     * Checks if the menu contains any asynchronous items that are currently in a pending status. This method inspects the
     * {@linkplain MenuList menu lists} to determine if any {@linkplain MenuList#status() status} is
     * {@linkplain org.patternfly.async.AsyncStatus#pending pending}.
     *
     * @return {@code true} if any {@link MenuList} has a {@linkplain MenuList#status() status} of
     * {@linkplain org.patternfly.async.AsyncStatus#pending pending}, otherwise {@code false}.
     */
    public boolean hasAsyncItems() {
        if (content != null) {
            for (MenuGroup group : content.groups) {
                if (group.list != null) {
                    if (group.list.status() == pending) {
                        return true;
                    }
                }
            }
            return content.list != null && content.list.status() == pending;
        }
        return false;
    }

    public List<MenuItem> items() {
        List<MenuItem> items = new ArrayList<>();
        if (content != null) {
            for (MenuGroup group : content.groups) {
                if (group.list != null) {
                    items.addAll(group.list.items.values());
                }
            }
            if (content.list != null) {
                items.addAll(content.list.items.values());
            }
        }
        return items;
    }

    @SuppressWarnings({"unchecked", "RedundantSuppression"})
    public Promise<Void> load() {
        if (content != null) {
            List<Promise<Iterable<MenuItem>>> promises = new ArrayList<>();
            for (MenuGroup group : content.groups) {
                if (group.list != null) {
                    promises.add(group.list.load());
                }
            }
            if (content.list != null) {
                promises.add(content.list.load());
            }
            return Promise.all(promises.toArray(new Promise[0])).then((__) -> Promise.resolve((Void) null));
        }
        return Promise.resolve((Void) null);
    }

    @SuppressWarnings({"unchecked", "RedundantSuppression"})
    public Promise<Void> refresh() {
        if (content != null) {
            List<Promise<Iterable<MenuItem>>> promises = new ArrayList<>();
            for (MenuGroup group : content.groups) {
                if (group.list != null) {
                    promises.add(group.list.refresh());
                }
            }
            if (content.list != null) {
                promises.add(content.list.refresh());
            }
            return Promise.all(promises.toArray(new Promise[0])).then((__) -> Promise.resolve((Void) null));
        }
        return Promise.resolve((Void) null);
    }

    public void reset() {
        doForAllMenuLists(MenuList::reset);
    }

    public void select(String identifier) {
        select(findItem(identifier), true, true);
    }

    public void select(String identifier, boolean selected) {
        select(findItem(identifier), selected, true);
    }

    public void select(String identifier, boolean selected, boolean fireEvent) {
        select(findItem(identifier), selected, fireEvent);
    }

    public void select(MenuItem item) {
        select(item, true, true);
    }

    public void select(MenuItem item, boolean selected) {
        select(item, selected, true);
    }

    public void select(MenuItem item, boolean selected, boolean fireEvent) {
        if (item != null) {
            if (selectionMode == click || selectionMode == single) {
                unselectAllItems();
            } else if (selectionMode == group) {
                unselectAllInGroup(item);
            }
            switch (selectionMode) {
                case click:
                    item.makeCurrent(selected);
                    break;
                case single:
                case group:
                case multi:
                    item.markSelected(selected);
                    break;
            }
            if (fireEvent) {
                fireSingleSelection(item, selected);
                if (!multiSelectHandler.isEmpty()) {
                    fireMultiSelection();
                }
            }
        }
    }

    public List<MenuItem> selectedItems() {
        List<MenuItem> selectedItems = new ArrayList<>();
        for (MenuItem menuItem : items()) {
            if (menuItem.isSelected()) {
                selectedItems.add(menuItem);
            }
        }
        return selectedItems;
    }

    /**
     * Filters the menu items based on the given search value. Each menu item is tested against the search filter; items that
     * don't match are hidden using the {@code filtered} modifier CSS class. If no items match and a {@code noResults} handler
     * is provided, a "no results" item is added to the menu list. If the menu contains asynchronous (pending) items, the search
     * is skipped and an empty list is returned.
     *
     * @param searchFilter the filter used to determine whether a menu item matches the search value
     * @param noResults    the handler that creates a "no results" menu item when no items match; can be {@code null} to skip
     *                     showing a no-results indicator
     * @param value        the search text to filter menu items against
     * @return the list of visible (matching) items after filtering, or an empty list if the search was skipped because the menu
     * contains pending asynchronous items
     */
    public List<MenuItem> search(SearchFilter searchFilter, NoResults noResults, String value) {
        // no search if one of the menu lists is pending
        if (hasAsyncItems()) {
            return emptyList();
        }

        List<MenuItem> visibleItems = new ArrayList<>();
        for (MenuItem menuItem : items()) {
            boolean visible = searchFilter.test(menuItem, value);
            menuItem.classList().toggle(modifier(filtered), !visible);
            if (visible) {
                visibleItems.add(menuItem);
            }
        }
        failSafeRemoveFromParent(noResultsItem);
        if (visibleItems.isEmpty()) {
            if (content != null && content.list != null) {
                if (noResults != null) {
                    noResultsItem = noResults.noResults(content.list, value);
                    // Don't use content.list.addItem(noResultsItem) here
                    // The no-result item should not be part of the item map
                    content.list.add(noResultsItem.element());
                }
            }
        } else {
            allowTabFirstItem();
        }
        return visibleItems;
    }

    /**
     * Clears the current search filtering state within the menu.
     * <p>
     * This method performs the following actions: - Removes the "no results" item from the parent container, if it exists. -
     * Iterates through all menu items and removes the `filtered` CSS modifier class, ensuring that all items are visible again.
     * - Resets keyboard navigation accessibility by enabling the first focusable item to have a `tabIndex` of `0`.
     */
    public void clearSearch() {
        failSafeRemoveFromParent(noResultsItem);
        for (MenuItem menuItem : items()) {
            menuItem.classList().remove(modifier(filtered));
        }
        allowTabFirstItem();
    }

    // ------------------------------------------------------ internal

    // called by regular menu items
    void toggleFavorite(MenuItem item) {
        if (content != null && item.markAsFavorite != null) {
            boolean isFavorite = !item.markAsFavorite.element().classList.contains(modifier(favorited));
            updateFavorite(item, isFavorite);
            if (isFavorite) {
                MenuItem favItem = new MenuItem(this, item);
                content.addToFavorites(favItem);
            } else {
                if (item.favoriteItem != null) {
                    content.removeFromFavorites(item.favoriteItem);
                    item.favoriteItem = null;
                }
            }
        }
    }

    // called by cloned favorite items
    void removeFavorite(MenuItem favoriteItem) {
        if (content != null && favoriteItem.sourceItem != null && favoriteItem.sourceItem.markAsFavorite != null) {
            content.removeFromFavorites(favoriteItem);
            MenuItem sourceItem = favoriteItem.sourceItem;
            updateFavorite(sourceItem, false);
            sourceItem.favoriteItem = null;
        }
    }

    private void updateFavorite(MenuItem item, boolean favorite) {
        HTMLElement element = item.markAsFavorite.element();
        if (favorite) {
            element.classList.add(modifier(favorited));
        } else {
            element.classList.remove(modifier(favorited));
        }
        element.setAttribute(Aria.label,
                favorite ? componentMessages().menuStarred() : componentMessages().menuNotStarred());
    }

    void fireSingleSelection(MenuItem item, boolean selected) {
        selectHandler.forEach(sh -> sh.onSelect(new Event(""), item, selected));
    }

    void fireMultiSelection() {
        List<MenuItem> selection = items()
                .stream()
                .filter(MenuItem::isSelected)
                .collect(toList());
        multiSelectHandler.forEach(msh -> msh.onSelect(new Event(""), this, selection));
    }

    void unselectAllItems() {
        for (MenuItem menuItem : items()) {
            if (selectionMode == click) {
                menuItem.makeCurrent(false);
            } else {
                menuItem.markSelected(false);
            }
        }
    }

    private void unselectAllInGroup(MenuItem item) {
        MenuGroup groupOfItem = null;
        if (content != null) {
            for (MenuGroup group : content.groups) {
                if (group.list != null) {
                    if (group.list.items.containsKey(item.identifier())) {
                        groupOfItem = group;
                        break;
                    }
                }
            }
        }
        if (groupOfItem != null) {
            for (MenuItem menuItem : groupOfItem.list.items.values()) {
                menuItem.markSelected(false);
            }
        }
    }

    private void doForAllMenuLists(Consumer<MenuList> consumer) {
        if (content != null) {
            for (MenuGroup group : content.groups) {
                if (group.list != null) {
                    consumer.accept(group.list);
                }
            }
            if (content.list != null) {
                consumer.accept(content.list);
            }
        }
    }

    // Navigation is split into two phases:
    // 1. cursorNavigation() — called by key handlers in MenuToggleMenu or BaseSearchInput when focus is outside the menu
    //    (e.g., in a search input). Jumps the focus to the first or last navigable item.
    // 2. keyHandler() / handleArrows() — active when focus is inside the menu. Cycles through items
    //    relative to the current position, wrapping at boundaries.
    private void keyHandler(KeyboardEvent event) {
        HTMLElement activeElement = (HTMLElement) document.activeElement;
        if (element().contains(((Node) event.target))) {
            JsArray<HTMLElement> navigableElements = navigableElement(element());
            if (navigableElements.length == 0) {
                logger.warn("Menu %o has no navigable elements. Keyboard navigation will be ignored.", element());
            }

            if (Enter.match(event)) {
                event.preventDefault();
                event.stopImmediatePropagation();
                enterConsumed = true;
                activeElement.click();
            } else if (Spacebar.match(event)) {
                event.preventDefault();
                event.stopImmediatePropagation();
                enterConsumed = true;
                activeElement.click();
            }
            handleArrows(event, activeElement, navigableElements);
        }
    }

    // Swallows the keyup event that follows an Enter/Space keydown consumed by keyHandler().
    // The menu's DOM is inside its parent component (e.g., a SearchInputGroupTypeahead), so without this,
    // the keyup would bubble up and trigger unintended handlers on the parent.
    private void keyupHandler(Event event) {
        if (enterConsumed && (Enter.match(event) || Spacebar.match(event))) {
            event.stopPropagation();
            enterConsumed = false;
        }
    }

    private void handleArrows(KeyboardEvent event, HTMLElement activeElement, JsArray<HTMLElement> navigableElements) {
        HTMLElement moveTarget = null;
        boolean arrowUp = ArrowUp.match(event);
        boolean arrowDown = ArrowDown.match(event);
        boolean arrowLeft = ArrowLeft.match(event);
        boolean arrowRight = ArrowRight.match(event);

        if (arrowUp || arrowDown) {
            event.preventDefault();
            event.stopImmediatePropagation();

            int currentIndex;
            for (int index = 0; index < navigableElements.length; index++) {
                HTMLElement element = navigableElements.at(index);
                if (isActiveElement(element)) {
                    int increment = 0;
                    while (moveTarget == null &&
                            increment < navigableElements.length &&
                            increment * -1 < navigableElements.length) {
                        increment = arrowUp ? increment - 1 : increment + 1;
                        currentIndex = index + increment;
                        if (currentIndex >= navigableElements.length) {
                            currentIndex = 0;
                        }
                        if (currentIndex < 0) {
                            currentIndex = navigableElements.length - 1;
                        }
                        moveTarget = getFocusableElement(navigableElements.at(currentIndex));
                    }
                }
            }

        } else {
            if (arrowLeft || arrowRight) {
                event.preventDefault();
                event.stopImmediatePropagation();

                JsArray<String> validSiblingTags = JsArray.of("BUTTON", "A");
                for (int i = 0; i < navigableElements.length; i++) {
                    HTMLElement element = navigableElements.at(i);
                    if (isActiveElement(element)) {
                        NodeList<Element> activeRow = element.querySelectorAll(validSiblingTags.join(","));
                        if (activeRow.length > 0) {
                            HTMLElement nextSibling = (HTMLElement) document.activeElement;
                            while (nextSibling != null) {
                                boolean isDirectChildOfNavigableElement = nextSibling.parentElement == element;
                                HTMLElement nextSiblingMainElement = isDirectChildOfNavigableElement ? nextSibling :
                                        ((HTMLElement) nextSibling.parentElement);
                                nextSibling = (HTMLElement) (arrowLeft
                                        ? nextSiblingMainElement.previousElementSibling
                                        : nextSiblingMainElement.nextElementSibling);
                                if (nextSibling != null) {
                                    if (validSiblingTags.includes(nextSibling.tagName)) {
                                        moveTarget = nextSibling;
                                        break;
                                    }
                                    // For cases where the validSiblingTag is inside a div wrapper
                                    if (nextSibling.firstElementChild != null && validSiblingTags.includes(
                                            nextSibling.firstElementChild.tagName)) {
                                        moveTarget = (HTMLElement) nextSibling.firstElementChild;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (moveTarget != null) {
            activeElement.tabIndex = -1;
            moveTarget.tabIndex = 0;
            moveTarget.focus();
        }
    }

    private JsArray<HTMLElement> navigableElement(HTMLElement element) {
        JsArray<HTMLElement> elements = JsArray.from(element.querySelectorAll("li").values());
        return elements.filter((e, i) ->
                !e.classList.contains(modifier(filtered)) &&
                        !e.classList.contains(modifier(disabled)) &&
                        !e.classList.contains(component(divider)));
    }

    private HTMLElement getFocusableElement(HTMLElement navigableElement) {
        HTMLElement focusableElement = null;
        if ("DIV".equals(navigableElement.tagName)) {
            focusableElement = (HTMLElement) navigableElement.querySelector("input");
        }

        if (focusableElement == null) {
            HTMLElement firstChild = (HTMLElement) navigableElement.firstChild;
            if (firstChild != null) {
                if ("LABEL".equals(firstChild.tagName)) {
                    focusableElement = (HTMLElement) navigableElement.querySelector("input");
                } else if ("DIV".equals(firstChild.tagName)) {
                    focusableElement = (HTMLElement) navigableElement.querySelector("a, button, input");
                } else {
                    focusableElement = firstChild;
                }
            }
        }
        return focusableElement;
    }

    private boolean isActiveElement(HTMLElement element) {
        return document.activeElement.closest("li") == element ||
                document.activeElement.parentElement == element ||
                document.activeElement.closest(component(menu, Classes.search)) == element ||
                (document.activeElement.closest("ol") != null &&
                        document.activeElement.closest("ol").firstChild == element);
    }
}
