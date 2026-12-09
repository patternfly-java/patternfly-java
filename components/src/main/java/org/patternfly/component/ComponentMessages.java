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
package org.patternfly.component;

import org.jboss.elemento.i18n.Message;
import org.jboss.elemento.i18n.MessageBundle;

/**
 * The user-facing texts of the PatternFly Java components.
 * <p>
 * The English texts are compiled in. Applications translate them using the keys {@code pfj.ComponentMessages.<method>} in their
 * message catalogs. Messages must be resolved when they are used, never in static fields or enum constructors: those
 * run before the catalogs are loaded and would stay English.
 */
@MessageBundle(namespace = "pfj")
public interface ComponentMessages {

    static ComponentMessages componentMessages() {
        return ComponentMessagesImpl.INSTANCE;
    }

    // ------------------------------------------------------ shared

    /** The aria-label of the close button in modals, popovers and the notification drawer header. */
    @Message("Close")
    String close();

    /** The text shown after content was copied to the clipboard, e.g. in a code block. */
    @Message("Successfully copied to clipboard!")
    String copiedToClipboard();

    /** The tooltip and aria-label of copy-to-clipboard actions, e.g. in a code block. */
    @Message("Copy to clipboard")
    String copyToClipboard();

    /** The aria-label of toggles that expand details, e.g. in form field groups and expandable table rows. */
    @Message("Details")
    String details();

    /** The visible text of items that indicate a loading error, e.g. in tree views, tables and menus. */
    @Message("Error")
    String error();

    /** The visible text and aria-label of loading indicators, e.g. spinners, empty states, tree views and tables. */
    @Message("Loading...")
    String loading();

    /** The visible text of toggles that collapse content, e.g. in code blocks and label groups. */
    @Message("Show less")
    String showLess();

    /** The visible text of toggles that expand content, e.g. in code blocks. */
    @Message("Show more")
    String showMore();

    // ------------------------------------------------------ components

    /** The visible text of the back to top button. */
    @Message("Back to top")
    String backToTop();

    /** The aria-label of the close button in a drawer panel. */
    @Message("Close drawer panel")
    String drawerClose();

    /** The aria-label of the splitter that resizes a drawer panel. */
    @Message("Resize")
    String drawerResize();

    /** The aria-label of the toggle that expands and collapses jump links. */
    @Message("Toggle jump links")
    String jumpLinksToggle();

    /** The aria-label of the list of labels in a label group with a category. */
    @Message("Label group category")
    String labelGroupCategory();

    /** The aria-label of the button that closes a label group. */
    @Message("Close label group")
    String labelGroupClose();

    /** The aria-label of the masthead button that shows and hides the global navigation. */
    @Message("Global navigation")
    String mastheadToggle();

    /** The title of the group that contains the favorite items of a menu. */
    @Message("Favorites")
    String menuFavorites();

    /** The visible text of the placeholder item while menu items are loading. */
    @Message("Loading items...")
    String menuLoadingItems();

    /** The visible text of the item shown when a menu has no items. */
    @Message("No items found")
    String menuNoItems();

    /** The aria-label of the star action of a menu item that is not a favorite. */
    @Message("not starred")
    String menuNotStarred();

    /** Screen-reader only text of menu items that open a link in a new window. */
    @Message("(opens a new window)")
    String menuOpensNewWindow();

    /** The aria-label of the star action of a menu item that is a favorite. */
    @Message("starred")
    String menuStarred();

    /** The aria-label of the help button in a modal header. */
    @Message("Help")
    String modalHelp();

    /** The aria-label of a horizontal (global) navigation. */
    @Message("Global")
    String navigationGlobal();

    /** The aria-label of a vertical (local) navigation. */
    @Message("Local")
    String navigationLocal();

    /** Screen-reader only text of a notification drawer item that has been read. */
    @Message("read")
    String notificationDrawerRead();

    /** Screen-reader only text of a notification drawer item that hasn't been read. */
    @Message("unread")
    String notificationDrawerUnread();

    /** The aria-label of the button that decreases the value of a number input. */
    @Message("Minus")
    String numberInputMinus();

    /** The aria-label of the button that increases the value of a number input. */
    @Message("Plus")
    String numberInputPlus();

    /** The aria-label of the input that shows the current page of a pagination. */
    @Message("Current page")
    String paginationCurrentPage();

    /** The aria-label of the pagination button that goes to the first page. */
    @Message("Go to first page")
    String paginationFirstPage();

    /** The aria-label of the pagination button that goes to the last page. */
    @Message("Go to last page")
    String paginationLastPage();

    /** The aria-label of the navigation element of a pagination. */
    @Message("Pagination")
    String paginationNavigation();

    /** The aria-label of the pagination button that goes to the next page. */
    @Message("Go to next page")
    String paginationNextPage();

    /** The aria-label of the pagination button that goes to the previous page. */
    @Message("Go to previous page")
    String paginationPreviousPage();

    /** The aria-label of the button that scrolls overflowing tabs or navigation items back. */
    @Message("Scroll back")
    String scrollButtonsBack();

    /** The aria-label of the button that scrolls overflowing tabs or navigation items forward. */
    @Message("Scroll forward")
    String scrollButtonsForward();

    /** The visible text of the button that clears the selected file in a simple file upload. */
    @Message("Clear")
    String simpleFileUploadClear();

    /** The placeholder and aria-label of the filename input in a simple file upload. */
    @Message("Drag a file here or browse to upload")
    String simpleFileUploadPlaceholder();

    /** The visible text of the button that opens the file browser in a simple file upload. */
    @Message("Upload")
    String simpleFileUploadUpload();

    /** The visible text of the skip to content link. */
    @Message("Skip to content")
    String skipToContent();

    /** The aria-label of the thumb of a slider. */
    @Message("Value")
    String sliderValue();

    /** The aria-label of the cell that contains the checkbox to select a table row. */
    @Message("Check row")
    String tableCheckRow();

    /** The aria-label of a selected table row. */
    @Message("Row selected")
    String tableRowSelected();

    /** The aria-label of the header cell that contains the checkbox to select all table rows. */
    @Message("Row selector")
    String tableRowSelector();

    /** The aria-label of the checkbox that selects all table rows. */
    @Message("Select all rows")
    String tableSelectAllRows();

    /** The aria-label of the checkbox that selects a table row. */
    @Message("Select row")
    String tableSelectRow();

    /** The aria-label of the toggle that expands a tree table row. */
    @Message("Show row details")
    String tableShowRowDetails();

    /** The aria-label of the button that adds a new tab. */
    @Message("Add new tab")
    String tabsAdd();

    /** The visible text of the tab that contains the tabs that don't fit (horizontal overflow). */
    @Message("More")
    String tabsMore();

    /** The title of the color scheme group in the theme selector. */
    @Message("Color scheme")
    String themeSelectorColorScheme();

    /** The title of the contrast mode group in the theme selector. */
    @Message("Contrast mode")
    String themeSelectorContrastMode();

    /** The title of the theme group in the theme selector. */
    @Message("Theme")
    String themeSelectorTheme();

    /** The aria-label of the toolbar toggle that shows the filters on small screens. */
    @Message("Show filters")
    String toolbarShowFilters();

    /** The visible text of the wizard button that goes to the previous step. */
    @Message("Back")
    String wizardBack();

    /** The visible text of the wizard button that cancels the wizard. */
    @Message("Cancel")
    String wizardCancel();

    /** The visible text of the wizard button on the last step. */
    @Message("Finish")
    String wizardFinish();

    /** The visible text of the wizard button that goes to the next step. */
    @Message("Next")
    String wizardNext();

    /** The aria-label of the navigation that lists the wizard steps. */
    @Message("Wizard steps")
    String wizardSteps();

    /** The aria-label of the button that shows the wizard steps on small screens. */
    @Message("Wizard toggle")
    String wizardToggle();
}
