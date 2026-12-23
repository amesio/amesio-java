/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * List the delivery history of a webhook subscription (paginated).
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.webhooks.listWebhookDeliveries">API Reference</a>
 */
public class ClientV1WebhooksReadDeliveriesCommand extends Command {

    /**
     * Create a new ClientV1WebhooksReadDeliveriesCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WebhooksReadDeliveriesCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/integrations/webhooks/{webhookId}/deliveries",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
