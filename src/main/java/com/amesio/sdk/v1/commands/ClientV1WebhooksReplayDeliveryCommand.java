/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Send a past delivery to the subscription again.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.webhooks.replayWebhookDelivery">API Reference</a>
 */
public class ClientV1WebhooksReplayDeliveryCommand extends Command {

    /**
     * Create a new ClientV1WebhooksReplayDeliveryCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WebhooksReplayDeliveryCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/integrations/webhooks/{webhookId}/deliveries/{deliveryId}/replay",
                "post",
                headers,
                params,
                query,
                null
        );
    }
}
