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

/** Defines the contrast level options (system, default, high contrast, glass) for the {@link ThemeSelector}. */
enum Contrast implements SystemValue {

    SYSTEM("contrast-system") {
        @Override
        public boolean systemValue() {
            return true;
        }
    },
    DEFAULT("contrast-default"),
    HIGH_CONTRAST("contrast-high"),
    GLASS("contrast-glass");

    static Contrast fromIdentifier(String identifier) {
        if (SYSTEM.identifier.equals(identifier)) {
            return SYSTEM;
        } else if (HIGH_CONTRAST.identifier.equals(identifier)) {
            return HIGH_CONTRAST;
        } else if (GLASS.identifier.equals(identifier)) {
            return GLASS;
        } else {
            return DEFAULT;
        }
    }

    final String identifier;

    Contrast(String identifier) {
        this.identifier = identifier;
    }

    String identifier() {
        return identifier;
    }

    String text() {
        return switch (this) {
            case SYSTEM -> componentMessages().themeSelectorContrastSystem();
            case DEFAULT -> componentMessages().themeSelectorContrastDefault();
            case HIGH_CONTRAST -> componentMessages().themeSelectorContrastHigh();
            case GLASS -> componentMessages().themeSelectorContrastGlass();
        };
    }
}
