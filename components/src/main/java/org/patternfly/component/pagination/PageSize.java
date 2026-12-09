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
package org.patternfly.component.pagination;

import static org.patternfly.component.ComponentMessages.componentMessages;

public enum PageSize {

    _10("10-per-page", 10),
    _20("20-per-page", 20),
    _50("50-per-page", 50),
    _100("100-per-page", 100),
    ;

    public final String identifier;
    public final int value;

    PageSize(String identifier, int value) {
        this.identifier = identifier;
        this.value = value;
    }

    /** Returns the localized text of this page size, e.g. "10 per page". */
    public String text() {
        return componentMessages().paginationPageSize(value);
    }
}
