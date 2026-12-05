/*
 * Copyright 2023 Carlos Conyers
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

/**
 * Defines URI builder.
 *
 * @constructor Creates builder initialized to supplied URI.
 */
class UriBuilder(uri: Uri): //
  /** Creates builder. */
  def this() = this(Uri(""))

  private var schemeOption: Option[String]    = uri.schemeOption
  private var authorityOption: Option[String] = uri.authorityOption
  private var pathValue: String               = uri.path
  private var queryValue: QueryString         = uri.query
  private var fragmentOption: Option[String]  = uri.fragmentOption

  /** Sets scheme. */
  def setScheme(value: String): this.type =
    setScheme(Some(value))

  /** Sets scheme. */
  def setScheme(value: Option[String]): this.type =
    schemeOption = value.map(_.trim)
    this

  /** Sets authority. */
  def setAuthority(value: String): this.type =
    setAuthority(Some(value))

  /** Sets authority. */
  def setAuthority(value: Option[String]): this.type =
    authorityOption = value.map(_.trim)
    this

  /** Sets authority. */
  def setAuthority(host: String, port: Int): this.type =
    setAuthority(host, Some(port))

  /** Sets authority. */
  def setAuthority(host: String, port: Option[Int]): this.type =
    host.trim match
      case host => setAuthority(port.map(n => s"$host:$n").getOrElse(host))

  /** Sets path. */
  def setPath(value: String): this.type =
    pathValue = value.trim
    this

  /** Sets query. */
  def setQuery(value: QueryString): this.type =
    queryValue = notNull(value)
    this

  /** Sets query. */
  def setQuery(params: Map[String, Seq[String]]): this.type =
    setQuery(QueryString(params))

  /** Sets query. */
  def setQuery(params: Seq[(String, String)]): this.type =
    setQuery(QueryString(params))

  /** Sets query. */
  def setQuery(param: (String, String), more: (String, String)*): this.type =
    setQuery(param +: more)

  /** Sets fragment. */
  def setFragment(value: String): this.type =
    setFragment(Some(value))

  /** Sets fragment. */
  def setFragment(value: Option[String]): this.type =
    fragmentOption = value.map(_.trim)
    this

  /** Resets builder. */
  def reset(): this.type =
    schemeOption    = None
    authorityOption = None
    pathValue       = ""
    queryValue      = QueryString.empty
    fragmentOption  = None
    this

  /** Creates URI using current settings. */
  def toUri(): Uri =
    val uri = StringBuilder()

    schemeOption.foreach { scheme => uri.append(scheme).append(":") }
    authorityOption.foreach { authority => uri.append("//").append(authority) }

    if pathValue.nonEmpty then
      uri.append('/').append(pathValue.dropWhile(_ == '/'))

    if ! queryValue.isEmpty then
      uri.append('?').append(queryValue)

    fragmentOption.foreach { fragment => uri.append('#').append(fragment) }

    Uri(uri.toString)
