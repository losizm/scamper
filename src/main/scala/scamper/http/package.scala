/*
 * Copyright 2026 Carlos Conyers
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package scamper
package http

import java.io.{ File, InputStream, Reader }
import java.time.Instant

/** Defines type alias for entity parameter. */
type EntityParam = String | Array[Byte] | File | InputStream | Reader | BodyWriter | Entity

/** Defines type alias for header value parameter. */
type HeaderValueParam = String | Int | Long | Instant

/** Defines type alias for header parameter. */
type HeaderParam = String | (String, HeaderValueParam) | Header

/** Defines type alias for HTTP version parameter. */
type HttpVersionParam = String | HttpVersion

/** Defines type alias for request method parameter. */
type RequestMethodParam = String | RequestMethod

/** Defines type alias for response status parameter. */
type ResponseStatusParam = Int | (Int, String) | ResponseStatus

/** Defines type alias for URI parameter. */
type UriParam = String | Uri

