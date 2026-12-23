/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 * Base exception for all Amesio API errors.
 */
public class AmesioException extends RuntimeException {

    private final int statusCode;
    private final Object body;

    public AmesioException(String message, int statusCode, Object body) {
        super(message);
        this.statusCode = statusCode;
        this.body = body;
    }

    public AmesioException(String message, int statusCode) {
        this(message, statusCode, null);
    }

    public int getStatusCode() {
        return statusCode;
    }

    public Object getBody() {
        return body;
    }

    /**
     * A one-line message for an error response: the status, the envelope's
     * {@code code} and {@code details.code}, and its {@code message}, e.g.
     * {@code HTTP 404 NotFound: Not found}. A body that is not the JSON error
     * envelope is quoted, cut to 200 characters.
     *
     * @param statusCode HTTP status code.
     * @param body       Raw response body, or null.
     * @return The message.
     */
    public static String summarize(int statusCode, String body) {
        String prefix = "HTTP " + statusCode;

        if (body == null || body.isBlank()) {
            return prefix;
        }

        try {
            JsonElement parsed = JsonParser.parseString(body);

            if (parsed.isJsonObject()) {
                JsonObject envelope = parsed.getAsJsonObject();
                String code = stringField(envelope, "code");
                String detail = envelope.has("details") && envelope.get("details").isJsonObject()
                    ? stringField(envelope.getAsJsonObject("details"), "code")
                    : null;
                String message = stringField(envelope, "message");
                StringBuilder summary = new StringBuilder(prefix);

                if (code != null) {
                    summary.append(' ').append(code);
                }

                if (detail != null) {
                    summary.append(" (").append(detail).append(')');
                }

                if (message != null) {
                    summary.append(": ").append(message);
                }

                if (code != null || message != null) {
                    return summary.toString();
                }
            }
        } catch (RuntimeException e) {
            // Not JSON (a proxy's HTML page, say): quote it below.
        }

        String trimmed = body.strip();

        return prefix + ": " + (trimmed.length() > 200 ? trimmed.substring(0, 200) + "..." : trimmed);
    }

    private static String stringField(JsonObject object, String name) {
        JsonElement value = object.get(name);

        if (value == null || !value.isJsonPrimitive()) {
            return null;
        }

        return value.getAsString();
    }

    /**
     * Create a typed exception based on the HTTP status code.
     */
    public static AmesioException fromStatus(int statusCode, String message, Object body) {
        switch (statusCode) {
            case 400: return new ValidationException(message, statusCode, body);
            case 401: return new UnauthorizedException(message, statusCode, body);
            case 403: return new ForbiddenException(message, statusCode, body);
            case 404: return new NotFoundException(message, statusCode, body);
            case 409: return new ConflictException(message, statusCode, body);
            case 429: return new RateLimitException(message, statusCode, body);
            default:
                if (statusCode >= 500) {
                    return new ServerException(message, statusCode, body);
                }
                return new AmesioException(message, statusCode, body);
        }
    }

    /**
     * Raised when the request input is invalid (400).
     */
    public static class ValidationException extends AmesioException {
        public ValidationException(String message, int statusCode, Object body) {
            super(message, statusCode, body);
        }
    }

    /**
     * Raised when authentication fails (401).
     */
    public static class UnauthorizedException extends AmesioException {
        public UnauthorizedException(String message, int statusCode, Object body) {
            super(message, statusCode, body);
        }
    }

    /**
     * Raised when the user lacks permission (403).
     */
    public static class ForbiddenException extends AmesioException {
        public ForbiddenException(String message, int statusCode, Object body) {
            super(message, statusCode, body);
        }
    }

    /**
     * Raised when the resource is not found (404).
     */
    public static class NotFoundException extends AmesioException {
        public NotFoundException(String message, int statusCode, Object body) {
            super(message, statusCode, body);
        }
    }

    /**
     * Raised when a resource conflict occurs (409).
     */
    public static class ConflictException extends AmesioException {
        public ConflictException(String message, int statusCode, Object body) {
            super(message, statusCode, body);
        }
    }

    /**
     * Raised when the rate limit is exceeded (429).
     */
    public static class RateLimitException extends AmesioException {
        public RateLimitException(String message, int statusCode, Object body) {
            super(message, statusCode, body);
        }
    }

    /**
     * Raised when the server encounters an error (5xx).
     */
    public static class ServerException extends AmesioException {
        public ServerException(String message, int statusCode, Object body) {
            super(message, statusCode, body);
        }
    }
}
