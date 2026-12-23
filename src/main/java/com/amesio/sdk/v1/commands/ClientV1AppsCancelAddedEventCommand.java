/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Cancel an event the app added.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.apps.cancelAddedEvent">API Reference</a>
 */
public class ClientV1AppsCancelAddedEventCommand extends Command {

    /**
     * Create a new ClientV1AppsCancelAddedEventCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1AppsCancelAddedEventCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/apps/added-events/{externalRef}",
                "delete",
                headers,
                params,
                query,
                null
        );
    }
}
