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
package org.patternfly.component.upload;

/**
 * Defines how the content of an uploaded file is read. Without a file reader type, the file is not read at all and only the
 * file change handlers are called.
 */
public enum FileReaderType {

    /** Reads the file content as text. */
    text,

    /** Reads the file content as data URL (base64 encoded). */
    dataURL
}
