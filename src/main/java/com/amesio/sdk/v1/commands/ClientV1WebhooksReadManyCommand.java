/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * List all webhook subscriptions.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.webhooks.listWebhookSubscriptions">API Reference</a>
 */
public class ClientV1WebhooksReadManyCommand extends Command {

    /**
     * Create a new ClientV1WebhooksReadManyCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WebhooksReadManyCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/integrations/webhooks",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
