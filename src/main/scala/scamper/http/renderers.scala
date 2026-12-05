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

import auth.*
import types.*
import websocket.{ WebSocketExtension, WebSocketExtensionParam }

////////////////////////////////////////////////////////////////////////////////
// scamper.http
////////////////////////////////////////////////////////////////////////////////
private def renderEntity: PartialFunction[EntityParam, Entity] =
  case value: Entity => value
  case value: String => Entity(value)
  case value: Array[Byte] => Entity(value)
  case value: File        => Entity(value)
  case value: InputStream => Entity(value)
  case value: Reader      => Entity(value)
  case value: BodyWriter  => Entity(value)

private def renderHeaderValue: PartialFunction[HeaderValueParam, String] =
  case value: String  => value
  case value: Int     => value.toString
  case value: Long    => value.toString
  case value: Instant => DateValue.format(value)

private def renderHeader: PartialFunction[HeaderParam, Header] =
  case value: Header => value
  case value: String => Header(value)
  case (name: String, value: HeaderValueParam) => Header(name, value)

private def renderHttpVersion: PartialFunction[HttpVersionParam, HttpVersion] =
  case value: HttpVersion => value
  case value: String      => HttpVersion(value)

private def renderRequestMethod: PartialFunction[RequestMethodParam, RequestMethod] =
  case value: RequestMethod => value
  case value: String        => RequestMethod(value)

private def renderResponseStatus: PartialFunction[ResponseStatusParam, ResponseStatus] =
  case value: ResponseStatus => value
  case value: Int            => ResponseStatus(value)
  case (code: Int, reason: String) => ResponseStatus(code, reason)

private def renderUri: PartialFunction[UriParam, Uri] =
  case value: Uri    => value
  case value: String => Uri(value)

////////////////////////////////////////////////////////////////////////////////
// scamper.http.auth
////////////////////////////////////////////////////////////////////////////////
private def renderChallenge: PartialFunction[ChallengeParam, Challenge] =
  case value: Challenge => value
  case value: String => Challenge.parse(value)

private def renderCredentials: PartialFunction[CredentialsParam, Credentials] =
  case value: Credentials => value
  case value: String => Credentials.parse(value)

////////////////////////////////////////////////////////////////////////////////
// scamper.http.types
////////////////////////////////////////////////////////////////////////////////
private def renderByteRange: PartialFunction[ByteRangeParam, ByteRange] =
  case value: ByteRange => value
  case value: String => ByteRange.parse(value)

private def renderByteContentRange: PartialFunction[ByteContentRangeParam, ByteContentRange] =
  case value: ByteContentRange => value
  case value: String => ByteContentRange.parse(value)

private def renderCacheDirective: PartialFunction[CacheDirectiveParam, CacheDirective] =
  case value: CacheDirective => value
  case value: String => CacheDirective.parse(value)

private def renderCharsetRange: PartialFunction[CharsetRangeParam, CharsetRange] =
  case value: CharsetRange => value
  case value: String => CharsetRange.parse(value)

private def renderContentCoding: PartialFunction[ContentCodingParam, ContentCoding] =
  case value: ContentCoding => value
  case value: String => ContentCoding(value)

private def renderContentCodingRange: PartialFunction[ContentCodingRangeParam, ContentCodingRange] =
  case value: ContentCodingRange => value
  case value: String => ContentCodingRange.parse(value)

private def renderDispositionType: PartialFunction[DispositionTypeParam, DispositionType] =
  case value: DispositionType => value
  case value: String => DispositionType.parse(value)

private def renderEntityTag: PartialFunction[EntityTagParam, EntityTag] =
  case value: EntityTag => value
  case value: String => EntityTag.parse(value)

private def renderKeepAliveParameters: PartialFunction[KeepAliveParametersParam, KeepAliveParameters] =
  case value: KeepAliveParameters => value
  case value: String => KeepAliveParameters.parse(value)

private def renderLanguageTag: PartialFunction[LanguageTagParam, LanguageTag] =
  case value: LanguageTag => value
  case value: String => LanguageTag.parse(value)

private def renderLanguageRange: PartialFunction[LanguageRangeParam, LanguageRange] =
  case value: LanguageRange => value
  case value: String => LanguageRange.parse(value)

private def renderLinkType: PartialFunction[LinkTypeParam, LinkType] =
  case value: LinkType => value
  case value: String => LinkType.parse(value)

private def renderMediaType: PartialFunction[MediaTypeParam, MediaType] =
  case value: MediaType => value
  case value: String => MediaType(value)

private def renderMediaRange: PartialFunction[MediaRangeParam, MediaRange] =
  case value: MediaRange => value
  case value: String => MediaRange(value)

private def renderPragmaDirective: PartialFunction[PragmaDirectiveParam, PragmaDirective] =
  case value: PragmaDirective => value
  case value: String => PragmaDirective.parse(value)

private def renderPreference: PartialFunction[PreferenceParam, Preference] =
  case value: Preference => value
  case value: String => Preference.parse(value)

private def renderProductType: PartialFunction[ProductTypeParam, ProductType] =
  case value: ProductType => value
  case value: String => ProductType.parse(value)

private def renderProtocol: PartialFunction[ProtocolParam, Protocol] =
  case value: Protocol => value
  case value: String => Protocol.parse(value)

private def renderTransferCoding: PartialFunction[TransferCodingParam, TransferCoding] =
  case value: TransferCoding => value
  case value: String => TransferCoding.parse(value)

private def renderTransferCodingRange: PartialFunction[TransferCodingRangeParam, TransferCodingRange] =
  case value: TransferCodingRange => value
  case value: String => TransferCodingRange.parse(value)

private def renderViaType: PartialFunction[ViaTypeParam, ViaType] =
  case value: ViaType => value
  case value: String => ViaType.parse(value)

private def renderWarningType: PartialFunction[WarningTypeParam, WarningType] =
  case value: WarningType => value
  case value: String => WarningType.parse(value)

////////////////////////////////////////////////////////////////////////////////
// scamper.http.websocket
////////////////////////////////////////////////////////////////////////////////
private def renderWebSocketExtension: PartialFunction[WebSocketExtensionParam, WebSocketExtension] =
  case value: WebSocketExtension => value
  case value: String => WebSocketExtension.parse(value)
