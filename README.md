# Amesio

[![Maven Central](https://img.shields.io/maven-central/v/com.amesio/amesio-sdk)](https://central.sonatype.com/artifact/com.amesio/amesio-sdk)

Official Amesio Java SDK.

📖 **[Documentation](https://amesio.com/business/docs/sdks/java)** · 📦 **[Maven Central](https://central.sonatype.com/artifact/com.amesio/amesio-sdk)** · 🐙 **[Source](https://github.com/amesio/amesio-java)**

## Install

On **Maven Central**: [`com.amesio:amesio-sdk`](https://central.sonatype.com/artifact/com.amesio/amesio-sdk)

```xml
<dependency>
    <groupId>com.amesio</groupId>
    <artifactId>amesio-sdk</artifactId>
    <version>1.0.8</version>
</dependency>
```

## Supported runtimes

Java 11 or later.

## Quick start

```java
import com.amesio.sdk.v1.Client;
import com.amesio.sdk.v1.CommandResult;
import com.amesio.sdk.v1.commands.ClientV1UsersWhoamiCommand;

import java.util.Map;

Client client = Client.builder()
    .apiKey(System.getenv("AMESIO_API_KEY"))
    .build();

CommandResult result = client.send(new ClientV1UsersWhoamiCommand(Map.of(), Map.of(), Map.of()), true);

System.out.println(result.body());
```

The client talks to `https://api.amesio.com` unless you set `endpoint`.

## Authentication

| Option | Sent as | For |
|---|---|---|
| `apiKey` | `X-API-Key: <key>` | Server-side code acting for your own workspace. Never ship a key to a browser or an app. |
| `accessToken` | `Authorization: Bearer <token>` | An app's OAuth access token, for workspaces and people who installed it. |

Set one or the other: `build()` throws an `IllegalArgumentException` when both are set. An API key cannot book, move or cancel a booking, charge, or add a client: those take an app's access token.

To send one request with another credential, pass `Client.RequestOptions` with `apiKey` or `accessToken` to `send`:

```java
CommandResult result = client.send(
    new ClientV1UsersWhoamiCommand(Map.of(), Map.of(), Map.of()),
    Client.RequestOptions.builder().accessToken("<user-access-token>").build()
);
```

A credential given to `send` replaces the client's for that request only.
`send(command, true, options)` also throws on a non-2xx answer.

## Errors

`client.send(command, true)` throws a typed exception on a non-2xx answer (`client.send(command)` returns the result
instead): `ValidationException` (400), `UnauthorizedException` (401), `ForbiddenException` (403),
`NotFoundException` (404), `ConflictException` (409), `RateLimitException` (429) and `ServerException` (5xx), all
nested in and extending `AmesioException`, with `getStatusCode()` and `getBody()`.

```java
import com.amesio.sdk.v1.AmesioException;
import com.amesio.sdk.v1.commands.ClientV1WorkspacesReadWorkspaceBookingCommand;

try {
    client.send(new ClientV1WorkspacesReadWorkspaceBookingCommand(
        Map.of(),
        Map.of("workspaceId", "<workspace-id>", "bookingId", "<booking-id>"),
        Map.of()
    ), true);
} catch (AmesioException.NotFoundException e) {
    System.out.println(e.getMessage());
}
```

## Pagination

A list answers `{ "items": [...], "nextCursor": "..." }`. Send the same command again with `cursor` set to
`nextCursor` until it is absent:

```java
import com.amesio.sdk.v1.commands.ClientV1WorkspacesReadWorkspaceBookingsCommand;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.util.HashMap;

String cursor = null;

do {
    Map<String, Object> query = new HashMap<>();
    query.put("limit", 100);

    if (cursor != null) {
        query.put("cursor", cursor);
    }

    CommandResult result = client.send(new ClientV1WorkspacesReadWorkspaceBookingsCommand(
        Map.of(),
        Map.of("workspaceId", "<workspace-id>"),
        query
    ), true);

    JsonObject page = JsonParser.parseString(result.body()).getAsJsonObject();

    System.out.println(page.getAsJsonArray("items"));

    cursor = page.has("nextCursor") ? page.get("nextCursor").getAsString() : null;
} while (cursor != null);
```

For full usage and API reference, see the [documentation](https://amesio.com/business/docs/sdks/java).

## Telemetry

Every request this SDK sends carries an `X-User-Agent` header naming the SDK and its version, for example
`amesio-java/1.0.0`. Nothing else about the
machine it runs on is collected: never host names, internal IP addresses, directory paths, environment variables,
installed package lists, the language or runtime version, the operating system or the user.

Amesio uses this header only for maintaining API compatibility, debugging, and planning SDK deprecations. It keeps
only aggregate counts per software name and version, never stored with your account, API key or IP address. See the
[Privacy Policy](https://amesio.com/legal/privacy).

To turn it off, call `.telemetryDisabled(true)` on `Client.builder()` when you create the client, or set the
environment variable `AMESIO_TELEMETRY_DISABLED=1`.

```java
Client client = Client.builder()
    .apiKey(System.getenv("AMESIO_API_KEY"))
    .telemetryDisabled(true)
    .build();
```

## License

[Apache 2.0](https://github.com/amesio/amesio-java/blob/main/LICENSE)
