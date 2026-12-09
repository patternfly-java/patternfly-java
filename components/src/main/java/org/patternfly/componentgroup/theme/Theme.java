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
package org.patternfly.componentgroup.theme;

import static org.patternfly.component.ComponentMessages.componentMessages;

/** Defines the theme options (default, Project Felt) for the {@link ThemeSelector}. */
enum Theme implements SystemValue {

    DEFAULT("default"),
    FELT("felt");

    static Theme fromIdentifier(String identifier) {
        if (FELT.identifier.equals(identifier)) {
            return FELT;
        } else {
            return DEFAULT;
        }
    }

    final String identifier;

    Theme(String identifier) {
        this.identifier = identifier;
    }

    String identifier() {
        return identifier;
    }

    String text() {
        return switch (this) {
            case DEFAULT -> componentMessages().themeSelectorThemeDefault();
            case FELT -> componentMessages().themeSelectorThemeFelt();
        };
    }
}
