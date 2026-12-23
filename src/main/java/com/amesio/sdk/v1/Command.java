/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Base command class for API requests.
 *
 * <p>Encapsulates an API request with typed input and HTTP transport logic.</p>
 */
public abstract class Command {

    private static final Pattern PATH_PARAM_RE = Pattern.compile("\\{([a-zA-Z0-9]+)\\}");

    private final String path;
    private final String method;
    private final Map<String, String> headers;
    private final Map<String, String> params;
    private final Map<String, Object> query;
    private final Object body;

    /**
     * Create a new Command.
     *
     * @param path    URL path template with optional {param} placeholders.
     * @param method  HTTP method (GET, POST, PUT, DELETE, PATCH).
     * @param headers Request headers including authorization.
     * @param params  Path parameters to substitute into the path template.
     * @param query   Query string parameters.
     * @param body    Request body object (serialized to JSON).
     */
    protected Command(String path, String method, Map<String, String> headers,
                      Map<String, String> params, Map<String, Object> query, Object body) {
        this.path = path;
        this.method = method;
        this.headers = headers != null ? headers : Map.of();
        this.params = params;
        this.query = query;
        this.body = body;
    }

    /**
     * Replace path parameter placeholders with actual values.
     */
    private String compilePath() {
        if (params == null || params.isEmpty()) {
            return path;
        }

        Matcher matcher = PATH_PARAM_RE.matcher(path);
        StringBuilder result = new StringBuilder();
        while (matcher.find()) {
            String key = matcher.group(1);
            String raw = params.get(key);
            // A value is one path segment: `/`, `?` or `#` in it would otherwise
            // change the route, start the query or cut the URL short.
            // URLEncoder is a form encoder, so a space comes out as `+`; a path wants `%20`.
            String value = raw == null
                    ? matcher.group(0)
                    : URLEncoder.encode(raw, StandardCharsets.UTF_8).replace("+", "%20");
            matcher.appendReplacement(result, Matcher.quoteReplacement(value));
        }
        matcher.appendTail(result);
        return result.toString();
    }

    /**
     * Build the query string from the query map.
     */
    private String buildQueryString() {
        if (query == null || query.isEmpty()) {
            return "";
        }

        String qs = query.entrySet().stream()
                .filter(e -> e.getValue() != null)
                // Encoded like the path: a raw `&`, `=` or `#` in a value would
                // add a parameter or cut the query short.
                .map(e -> URLEncoder.encode(e.getKey(), StandardCharsets.UTF_8)
                        + "=" + URLEncoder.encode(e.getValue().toString(), StandardCharsets.UTF_8))
                .collect(Collectors.joining("&"));

        return qs.isEmpty() ? "" : "?" + qs;
    }

    /**
     * Whether a retry of this command could apply it twice and the caller has
     * not already named the logical call with an Idempotency-Key.
     */
    boolean needsIdempotencyKey() {
        String upper = method.toUpperCase();

        if (!upper.equals("POST") && !upper.equals("PATCH")) {
            return false;
        }

        return headers.keySet().stream().noneMatch((name) -> name.equalsIgnoreCase("Idempotency-Key"));
    }

    /**
     * Execute the command against the API client.
     *
     * @param httpClient     The HttpClient to use for sending the request.
     * @param endpoint       The base URL of the API.
     * @param defaultHeaders Default headers from the client.
     * @return A CommandResult with success flag, status code, headers, and body.
     */
    public CommandResult send(HttpClient httpClient, String endpoint, Map<String, String> defaultHeaders) {
        return send(httpClient, endpoint, defaultHeaders, null);
    }

    /**
     * Execute the command against the API client.
     *
     * @param httpClient     The HttpClient to use for sending the request.
     * @param endpoint       The base URL of the API.
     * @param defaultHeaders Default headers from the client.
     * @param timeout        Bound on the whole request, or null for none.
     * @return A CommandResult with success flag, status code, headers, and body.
     */
    public CommandResult send(HttpClient httpClient, String endpoint, Map<String, String> defaultHeaders, Duration timeout) {
        try {
            String compiledPath = compilePath();
            String queryString = buildQueryString();
            String url = endpoint + compiledPath + queryString;

            HttpRequest.Builder requestBuilder = HttpRequest.newBuilder()
                    .uri(URI.create(url));

            // The client's connectTimeout bounds only the TCP connect; without this a
            // server that accepts and never answers holds the caller forever.
            if (timeout != null) {
                requestBuilder.timeout(timeout);
            }

            // A command header replaces the client's of the same name, in any case:
            // header() adds a value rather than replacing one, so both would go out.
            for (Map.Entry<String, String> entry : defaultHeaders.entrySet()) {
                boolean isOverridden = headers.keySet().stream().anyMatch((name) -> name.equalsIgnoreCase(entry.getKey()));

                if (!isOverridden) {
                    requestBuilder.header(entry.getKey(), entry.getValue());
                }
            }

            for (Map.Entry<String, String> entry : headers.entrySet()) {
                requestBuilder.header(entry.getKey(), entry.getValue());
            }

            // Set method and body
            if (body != null) {
                String jsonBody = new com.google.gson.Gson().toJson(body);
                requestBuilder.header("Content-Type", "application/json");
                requestBuilder.method(method.toUpperCase(), HttpRequest.BodyPublishers.ofString(jsonBody));
            } else {
                requestBuilder.method(method.toUpperCase(), HttpRequest.BodyPublishers.noBody());
            }

            HttpResponse<String> response = httpClient.send(
                    requestBuilder.build(),
                    HttpResponse.BodyHandlers.ofString()
            );

            boolean success = response.statusCode() >= 200 && response.statusCode() < 300;

            Map<String, String> responseHeaders = new HashMap<>();
            response.headers().map().forEach((key, values) -> {
                if (!values.isEmpty()) {
                    responseHeaders.put(key, values.get(0));
                }
            });

            return new CommandResult(
                    success,
                    response.statusCode(),
                    responseHeaders,
                    response.body()
            );
        } catch (Exception e) {
            throw new RuntimeException("Failed to execute command", e);
        }
    }
}
