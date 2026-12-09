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
package org.patternfly.extension.finder;

import org.jboss.elemento.i18n.Message;
import org.jboss.elemento.i18n.MessageBundle;

/**
 * The user-facing texts of the finder extension.
 * <p>
 * The English texts are compiled in. Applications translate them using the keys {@code pfj.FinderMessages.<method>} in their
 * message catalogs. Messages must be resolved when they are used, never in static fields or enum constructors: those
 * run before the catalogs are loaded and would stay English.
 */
@MessageBundle(namespace = "pfj")
public interface FinderMessages {

    static FinderMessages finderMessages() {
        return FinderMessagesImpl.INSTANCE;
    }

    /** The description of the empty state shown in a finder column if loading its items failed. */
    @Message("An error occurred while loading the data.")
    String finderErrorDescription();

    /** The placeholder of the default search input in a finder column. */
    @Message("Filter by name")
    String finderFilterByName();

    /** The aria-label of the finder. */
    @Message("Finder")
    String finderLabel();
}
