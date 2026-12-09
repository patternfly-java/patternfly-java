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

import java.util.EnumSet;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.patternfly.component.pagination.PageSize;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.patternfly.component.ComponentMessages.componentMessages;
import static org.patternfly.component.ValidationStatus.default_;
import static org.patternfly.component.ValidationStatus.indeterminate;

/**
 * Tests the parameterized messages of {@link ComponentMessages} with ICU4J. Enums are passed to ICU as {@code name()}, and the
 * processor doesn't check {@code select} keys against the enum constants: a key that doesn't match silently falls through to
 * {@code other}. The tests make sure that every constant has its own branch.
 */
class ComponentMessagesTest {

    private static final String TITLE = "Disk full";

    // ------------------------------------------------------ select

    @ParameterizedTest
    @EnumSource(Severity.class)
    void alertMessagesCoverEverySeverity(Severity severity) {
        assertNotEquals("Alert", componentMessages().alertLabel(severity));
        assertNotEquals("Alert:", componentMessages().alertScreenReader(severity));
        assertNotEquals("Close alert: " + TITLE, componentMessages().alertClose(severity, TITLE));
        assertNotEquals("Alert: " + TITLE + " details", componentMessages().alertDetails(severity, TITLE));
    }

    @ParameterizedTest
    @EnumSource(Severity.class)
    void notificationDrawerSeverityCoversEverySeverity(Severity severity) {
        assertNotEquals("Notification:", componentMessages().notificationDrawerSeverity(severity));
    }

    @ParameterizedTest
    @EnumSource(ValidationStatus.class)
    void helperTextStatusCoversEveryStatus(ValidationStatus status) {
        assertNotEquals(": status;", componentMessages().helperTextStatus(status));
    }

    /** Wizard steps only support success, warning and error (see {@code WizardStep.status(ValidationStatus)}). */
    @ParameterizedTest
    @EnumSource(value = ValidationStatus.class, names = {"success", "warning", "error"})
    void wizardNavItemStatusCoversWizardStatuses(ValidationStatus status) {
        assertEquals(status.name(), componentMessages().wizardNavItemStatus(status));
    }

    @Test
    void wizardNavItemStatusIsEmptyForUnsupportedStatuses() {
        for (ValidationStatus status : EnumSet.of(default_, indeterminate)) {
            assertEquals("", componentMessages().wizardNavItemStatus(status));
        }
    }

    @Test
    void alertMessages() {
        assertEquals("Danger alert", componentMessages().alertLabel(Severity.danger));
        assertEquals("Danger alert:", componentMessages().alertScreenReader(Severity.danger));
        assertEquals("Close danger alert: Disk full", componentMessages().alertClose(Severity.danger, TITLE));
        assertEquals("Danger alert: Disk full details", componentMessages().alertDetails(Severity.danger, TITLE));
    }

    @Test
    void helperTextStatus() {
        assertEquals(": default status;", componentMessages().helperTextStatus(default_));
        assertEquals(": error status;", componentMessages().helperTextStatus(ValidationStatus.error));
    }

    // ------------------------------------------------------ plural

    @Test
    void labelGroupMore() {
        assertEquals("1 more", componentMessages().labelGroupMore(1));
        assertEquals("2 more", componentMessages().labelGroupMore(2));
        assertEquals("1,234 more", componentMessages().labelGroupMore(1234));
    }

    // ------------------------------------------------------ numbers

    @Test
    void numbers() {
        assertEquals("99+", componentMessages().badgeMax(99));
        assertEquals("1,000+", componentMessages().badgeMax(1000));
        assertEquals("1,000 per page", componentMessages().paginationPageSize(1000));
        assertEquals("0%", componentMessages().progressPercentage(0));
        assertEquals("33%", componentMessages().progressPercentage(0.33));
        assertEquals("100%", componentMessages().progressPercentage(1));
    }

    @ParameterizedTest
    @EnumSource(PageSize.class)
    void pageSizeText(PageSize pageSize) {
        assertEquals(pageSize.value + " per page", pageSize.text());
    }

    // ------------------------------------------------------ rich text

    @Test
    void paginationRange() {
        assertEquals("<b>1 - 10</b> of <b>1,234</b>", componentMessages().paginationRange(1, 10, 1234).asString());
        assertEquals("<b>11 - 20</b> of <b>many</b>", componentMessages().paginationRangeUnknown(11, 20).asString());
        assertEquals("of 124", componentMessages().paginationOfPages(124));
    }

    // ------------------------------------------------------ arguments

    @Test
    void quotedArguments() {
        assertEquals("No results found for \"foo\"", componentMessages().menuNoResults("foo"));
        assertEquals("Create new item \"foo\"", componentMessages().menuCreateItem("foo"));
    }
}
