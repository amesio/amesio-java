/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Create a webhook subscription.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.webhooks.createWebhookSubscription">API Reference</a>
 */
public class ClientV1WebhooksCreateOneCommand extends Command {

    /**
     * Create a new ClientV1WebhooksCreateOneCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     * @param body    Request body.
     */
    public ClientV1WebhooksCreateOneCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query,
            Object body
    ) {
        super(
                "/v1/integrations/webhooks",
                "post",
                headers,
                params,
                query,
                body
        );
    }
}
