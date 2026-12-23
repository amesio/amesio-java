/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;

/**
 * HTTP client for communicating with the Amesio API.
 *
 * <p>Every request carries {@code X-User-Agent}: {@code amesio-java/<version>}, behind any
 * products set with {@link Builder#userAgentProducts(List)}, such as
 * {@code my-crm-sync/2.1.0 amesio-java/1.2.3}. The SDK never sets {@code User-Agent}, which
 * stays the JDK's own. A header passed to {@link Builder#headers(Map)} is sent as given, and
 * an {@code X-User-Agent} there replaces the SDK's.
 * {@link Builder#telemetryDisabled(boolean)}, or the environment variable
 * {@code AMESIO_TELEMETRY_DISABLED} set to {@code 1} or {@code true}, sends no
 * {@code X-User-Agent}.
 */
public class Client implements AutoCloseable {

    public static final String VERSION = "1.0.8";

    private static final String DEFAULT_ENDPOINT = "https://api.amesio.com";

    /** The SDK's own product. Each client puts its own products in front of it. */
    private static final String USER_AGENT = "amesio-java/" + VERSION;

    /** One {@code name/version} product, both halves RFC 9110 token characters. */
    private static final Pattern USER_AGENT_PRODUCT = Pattern.compile(
        "[!#$%&'*+.^_`|~0-9A-Za-z-]+/[!#$%&'*+.^_`|~0-9A-Za-z-]+");

    private static final int MAX_USER_AGENT_PRODUCTS = 8;

    private static final int MAX_USER_AGENT_PRODUCT_LENGTH = 64;

    private static final String TELEMETRY_DISABLED_VARIABLE = "AMESIO_TELEMETRY_DISABLED";

    private final String endpoint;
    private final Map<String, String> defaultHeaders;
    private final HttpClient httpClient;
    private final Duration timeout;
    private final int maxRetries;
    private final long retryBaseDelayMs;

    /**
     * Create a new Client with the default endpoint and no credentials.
     */
    public Client() {
        this(builder());
    }

    /**
     * Create a new Client with the given endpoint and workspace API key.
     *
     * @param endpoint Base URL for the API.
     * @param apiKey   Workspace API key, sent in the {@code X-API-Key} header.
     */
    public Client(String endpoint, String apiKey) {
        this(builder().endpoint(endpoint).apiKey(apiKey));
    }

    /**
     * Create a new Client with full configuration.
     *
     * @param endpoint         Base URL for the API.
     * @param apiKey           Workspace API key, sent in the {@code X-API-Key} header.
     * @param headers          Default headers to include in every request.
     * @param timeoutMs        Request timeout in milliseconds.
     * @param maxRetries       Maximum number of retries for retryable errors.
     * @param retryBaseDelayMs Base delay in milliseconds for exponential backoff.
     */
    public Client(String endpoint, String apiKey, Map<String, String> headers, long timeoutMs, int maxRetries, long retryBaseDelayMs) {
        this(builder()
            .endpoint(endpoint)
            .apiKey(apiKey)
            .headers(headers)
            .timeoutMs(timeoutMs)
            .maxRetries(maxRetries)
            .retryBaseDelayMs(retryBaseDelayMs));
    }

    private Client(Builder builder) {
        // Refused before anything is built: which credential the client would send is
        // ambiguous, and the server would reject the request anyway.
        if (isGiven(builder.apiKey) && isGiven(builder.accessToken)) {
            throw new IllegalArgumentException("Pass either apiKey or accessToken to the Amesio client, not both.");
        }

        this.endpoint = builder.endpoint != null ? builder.endpoint : DEFAULT_ENDPOINT;
        this.maxRetries = builder.maxRetries;
        this.retryBaseDelayMs = builder.retryBaseDelayMs;

        this.defaultHeaders = new HashMap<>();

        if (!builder.telemetryDisabled && !isTelemetryDisabledByEnvironment()) {
            this.defaultHeaders.put("X-User-Agent", userAgentWith(builder.userAgentProducts));
        }

        // The caller's own headers win over the SDK's, in whatever case they are
        // spelled: the request builder adds a value per name rather than replacing it.
        if (builder.headers != null) {
            for (Map.Entry<String, String> header : builder.headers.entrySet()) {
                this.defaultHeaders.keySet().removeIf((name) -> name.equalsIgnoreCase(header.getKey()));
                this.defaultHeaders.put(header.getKey(), header.getValue());
            }
        }

        if (isGiven(builder.apiKey)) {
            this.defaultHeaders.put("X-API-Key", builder.apiKey);
        }

        if (isGiven(builder.accessToken)) {
            this.defaultHeaders.put("Authorization", "Bearer " + builder.accessToken);
        }

        this.timeout = Duration.ofMillis(builder.timeoutMs);
        this.httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofMillis(builder.timeoutMs))
            .build();
    }

    // An entry that is not a valid product is dropped rather than thrown on: a library
    // passing an unset version must not break its users' requests.
    private static String userAgentWith(List<String> products) {
        if (products == null || products.isEmpty()) {
            return USER_AGENT;
        }

        StringBuilder userAgent = new StringBuilder();
        int kept = 0;

        for (String product : products) {
            if (kept == MAX_USER_AGENT_PRODUCTS) {
                break;
            }

            if (product == null
                || product.length() > MAX_USER_AGENT_PRODUCT_LENGTH
                || !USER_AGENT_PRODUCT.matcher(product).matches()) {
                continue;
            }

            userAgent.append(product).append(' ');
            kept++;
        }

        return userAgent.append(USER_AGENT).toString();
    }

    private static boolean isTelemetryDisabledByEnvironment() {
        String value;

        // A security manager may refuse the read; telemetry then stays as configured.
        try {
            value = System.getenv(TELEMETRY_DISABLED_VARIABLE);
        } catch (SecurityException e) {
            return false;
        }

        if (value == null) {
            return false;
        }

        String flag = value.trim().toLowerCase(Locale.ROOT);

        return flag.equals("1") || flag.equals("true");
    }

    /**
     * Start configuring a Client.
     *
     * @return A Builder with the default endpoint, a 30 s timeout and 3 retries.
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Configures a {@link Client}. Set {@code apiKey} for a workspace API key or
     * {@code accessToken} for an app's OAuth access token, not both: {@link #build()}
     * refuses both. An empty or {@code null} value counts as not set.
     */
    public static final class Builder {

        private String endpoint = DEFAULT_ENDPOINT;
        private String apiKey;
        private String accessToken;
        private Map<String, String> headers;
        private List<String> userAgentProducts;
        private boolean telemetryDisabled;
        private long timeoutMs = 30000;
        private int maxRetries = 3;
        private long retryBaseDelayMs = 500;

        private Builder() {
        }

        /**
         * @param endpoint Base URL for the API.
         * @return this Builder.
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;

            return this;
        }

        /**
         * @param apiKey Workspace API key, sent in the {@code X-API-Key} header.
         * @return this Builder.
         */
        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;

            return this;
        }

        /**
         * @param accessToken OAuth access token, sent as {@code Authorization: Bearer <token>}.
         * @return this Builder.
         */
        public Builder accessToken(String accessToken) {
            this.accessToken = accessToken;

            return this;
        }

        /**
         * @param headers Default headers to include in every request.
         * @return this Builder.
         */
        public Builder headers(Map<String, String> headers) {
            this.headers = headers;

            return this;
        }

        /**
         * Name what is built on this SDK, in front of {@code amesio-java/<version>} in
         * {@code X-User-Agent}, in the order given: for example
         * {@code List.of("my-crm-sync/2.1.0")}. Each entry is one {@code name/version}
         * product of RFC 9110 token characters, at most 64 characters long; any other
         * entry is ignored, and only the first 8 valid entries are kept.
         *
         * @param userAgentProducts Products to name in front of the SDK's own.
         * @return this Builder.
         */
        public Builder userAgentProducts(List<String> userAgentProducts) {
            this.userAgentProducts = userAgentProducts == null ? null : new ArrayList<>(userAgentProducts);

            return this;
        }

        /**
         * Send no {@code X-User-Agent}, and ignore
         * {@link #userAgentProducts(List)}. Headers passed to {@link #headers(Map)} still go
         * out untouched. Setting the environment variable {@code AMESIO_TELEMETRY_DISABLED}
         * to {@code 1} or {@code true} (any case) has the same effect.
         *
         * @param telemetryDisabled {@code true} to send no SDK identification.
         * @return this Builder.
         */
        public Builder telemetryDisabled(boolean telemetryDisabled) {
            this.telemetryDisabled = telemetryDisabled;

            return this;
        }

        /**
         * @param timeoutMs Request timeout in milliseconds.
         * @return this Builder.
         */
        public Builder timeoutMs(long timeoutMs) {
            this.timeoutMs = timeoutMs;

            return this;
        }

        /**
         * @param maxRetries Maximum number of retries for retryable errors.
         * @return this Builder.
         */
        public Builder maxRetries(int maxRetries) {
            this.maxRetries = maxRetries;

            return this;
        }

        /**
         * @param retryBaseDelayMs Base delay in milliseconds for exponential backoff.
         * @return this Builder.
         */
        public Builder retryBaseDelayMs(long retryBaseDelayMs) {
            this.retryBaseDelayMs = retryBaseDelayMs;

            return this;
        }

        /**
         * @return A Client with this configuration.
         * @throws IllegalArgumentException When both an API key and an access token are set.
         */
        public Client build() {
            return new Client(this);
        }
    }

    /**
     * Check if a status code is retryable.
     */
    private boolean isRetryable(int statusCode) {
        return statusCode == 429 || statusCode >= 500;
    }

    private static boolean isGiven(String credential) {
        return credential != null && !credential.isEmpty();
    }

    /**
     * The client's headers for one call. A credential in {@code options} replaces every
     * credential header the client would send, however it was spelled in
     * {@link Builder#headers(Map)}. Built on a copy, so the client and concurrent calls
     * never see another call's credential.
     */
    private Map<String, String> headersFor(RequestOptions options) {
        if (options == null) {
            return this.defaultHeaders;
        }

        boolean hasApiKey = isGiven(options.apiKey);
        boolean hasAccessToken = isGiven(options.accessToken);

        if (hasApiKey && hasAccessToken) {
            throw new IllegalArgumentException("Pass either apiKey or accessToken to send, not both.");
        }

        if (!hasApiKey && !hasAccessToken) {
            return this.defaultHeaders;
        }

        Map<String, String> headers = new HashMap<>(this.defaultHeaders);

        headers.keySet().removeIf((name) -> name.equalsIgnoreCase("X-API-Key") || name.equalsIgnoreCase("Authorization"));

        if (hasApiKey) {
            headers.put("X-API-Key", options.apiKey);
        } else {
            headers.put("Authorization", "Bearer " + options.accessToken);
        }

        return headers;
    }

    /**
     * Options for one {@link Client#send(Command, RequestOptions)} call. Set {@code apiKey}
     * or {@code accessToken}, not both, to authenticate that request with a credential
     * other than the client's.
     */
    public static final class RequestOptions {

        private final String apiKey;
        private final String accessToken;

        private RequestOptions(Builder builder) {
            this.apiKey = builder.apiKey;
            this.accessToken = builder.accessToken;
        }

        /**
         * Start configuring the options of one request.
         *
         * @return A builder with no credential set.
         */
        public static Builder builder() {
            return new Builder();
        }

        /**
         * Configures {@link RequestOptions}.
         */
        public static final class Builder {

            private String apiKey;
            private String accessToken;

            private Builder() {
            }

            /**
             * @param apiKey Workspace API key for this request only, sent in the
             *               {@code X-API-Key} header instead of the client's credential.
             * @return this builder.
             */
            public Builder apiKey(String apiKey) {
                this.apiKey = apiKey;

                return this;
            }

            /**
             * @param accessToken OAuth access token for this request only, sent as
             *                    {@code Authorization: Bearer <token>} instead of the
             *                    client's credential.
             * @return this builder.
             */
            public Builder accessToken(String accessToken) {
                this.accessToken = accessToken;

                return this;
            }

            /**
             * @return The options of one request.
             */
            public RequestOptions build() {
                return new RequestOptions(this);
            }
        }
    }

    /**
     * Send a command to the API with automatic retries.
     *
     * @param command The command instance to execute against the API.
     * @return A CommandResult with success flag, status code, headers, and body.
     */
    public CommandResult send(Command command) {
        return send(command, false, null);
    }

    /**
     * Send a command to the API with automatic retries, authenticated with the
     * credential in {@code options} instead of the client's.
     *
     * @param command The command instance to execute against the API.
     * @param options The credential for this request only; see
     *                {@link #send(Command, boolean, RequestOptions)}.
     * @return A CommandResult with success flag, status code, headers, and body.
     * @throws IllegalArgumentException When {@code options} sets both an API key and an
     *                                  access token.
     */
    public CommandResult send(Command command, RequestOptions options) {
        return send(command, false, options);
    }

    /**
     * Send a command to the API with automatic retries.
     *
     * @param command      The command instance to execute against the API.
     * @param raiseOnError If true, throws typed exceptions on non-2xx responses.
     * @return A CommandResult with success flag, status code, headers, and body.
     * @throws AmesioException On non-2xx responses (when raiseOnError is true).
     */
    public CommandResult send(Command command, boolean raiseOnError) {
        return send(command, raiseOnError, null);
    }

    /**
     * Send a command to the API with automatic retries.
     *
     * <p>An {@code apiKey} or {@code accessToken} in {@code options} authenticates this
     * request, and every retry of it, instead of the client's credential: the client's
     * {@code X-API-Key} and {@code Authorization} headers, from its credential or its
     * {@code headers}, are left out. Headers set on the command still win. The client
     * itself is unchanged.
     *
     * @param command      The command instance to execute against the API.
     * @param raiseOnError If true, throws typed exceptions on non-2xx responses.
     * @param options      The credential for this request only, or {@code null} for the
     *                     client's.
     * @return A CommandResult with success flag, status code, headers, and body.
     * @throws AmesioException          On non-2xx responses (when raiseOnError is true).
     * @throws IllegalArgumentException When {@code options} sets both an API key and an
     *                                  access token; no request is sent.
     */
    public CommandResult send(Command command, boolean raiseOnError, RequestOptions options) {
        CommandResult lastResult = null;
        Map<String, String> requestHeaders = headersFor(options);

        // A retried POST that reached the server the first time would create the
        // record twice. One key per logical call, minted before the loop, lets the
        // server recognise every attempt as the same request. Added to a copy of
        // the defaults so the caller's command is left as it was built.
        if (command.needsIdempotencyKey()) {
            requestHeaders = new HashMap<>(requestHeaders);
            requestHeaders.put("Idempotency-Key", UUID.randomUUID().toString());
        }

        for (int attempt = 0; attempt <= this.maxRetries; attempt++) {
            CommandResult result = command.send(this.httpClient, this.endpoint, requestHeaders, this.timeout);
            lastResult = result;

            if (result.success()) {
                return result;
            }

            int status = result.statusCode();

            if (!isRetryable(status) || attempt == this.maxRetries) {
                break;
            }

            long delay = this.retryBaseDelayMs * (long) Math.pow(2, attempt);
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        if (raiseOnError && lastResult != null && !lastResult.success()) {
            int status = lastResult.statusCode();
            String body = lastResult.body();

            throw AmesioException.fromStatus(status, AmesioException.summarize(status, body), body);
        }

        return lastResult;
    }

    @Override
    public void close() {
        // HttpClient does not require explicit close in Java 11+
    }
}
