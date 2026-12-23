/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Change an event the app added.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.apps.updateAddedEvent">API Reference</a>
 */
public class ClientV1AppsUpdateAddedEventCommand extends Command {

    /**
     * Create a new ClientV1AppsUpdateAddedEventCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     * @param body    Request body.
     */
    public ClientV1AppsUpdateAddedEventCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query,
            Object body
    ) {
        super(
                "/v1/apps/added-events/{externalRef}",
                "patch",
                headers,
                params,
                query,
                body
        );
    }
}
