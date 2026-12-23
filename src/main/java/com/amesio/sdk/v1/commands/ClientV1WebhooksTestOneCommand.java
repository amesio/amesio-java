/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Send a test delivery to a webhook subscription.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.webhooks.testWebhookSubscription">API Reference</a>
 */
public class ClientV1WebhooksTestOneCommand extends Command {

    /**
     * Create a new ClientV1WebhooksTestOneCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WebhooksTestOneCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/integrations/webhooks/{webhookId}/test",
                "post",
                headers,
                params,
                query,
                null
        );
    }
}
