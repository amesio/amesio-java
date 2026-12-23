/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Get a webhook subscription by ID.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.webhooks.getWebhookSubscription">API Reference</a>
 */
public class ClientV1WebhooksReadOneCommand extends Command {

    /**
     * Create a new ClientV1WebhooksReadOneCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WebhooksReadOneCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/integrations/webhooks/{webhookId}",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
