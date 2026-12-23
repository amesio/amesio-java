/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1;

import java.util.Map;

/**
 * Result of an API command execution.
 */
public class CommandResult {

    private final boolean success;
    private final int statusCode;
    private final Map<String, String> headers;
    private final String body;

    /**
     * Create a new CommandResult.
     *
     * @param success    Whether the request was successful (2xx status).
     * @param statusCode HTTP status code.
     * @param headers    Response headers.
     * @param body       Response body as a string.
     */
    public CommandResult(boolean success, int statusCode, Map<String, String> headers, String body) {
        this.success = success;
        this.statusCode = statusCode;
        this.headers = headers;
        this.body = body;
    }

    /**
     * Whether the request was successful (2xx status).
     *
     * @return true if the status code is in the 2xx range.
     */
    public boolean success() {
        return success;
    }

    /**
     * HTTP status code of the response.
     *
     * @return the status code.
     */
    public int statusCode() {
        return statusCode;
    }

    /**
     * Response headers.
     *
     * @return map of header names to values.
     */
    public Map<String, String> headers() {
        return headers;
    }

    /**
     * Response body as a string.
     *
     * @return the response body.
     */
    public String body() {
        return body;
    }
}
