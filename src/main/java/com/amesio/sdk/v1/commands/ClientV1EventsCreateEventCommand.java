/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Create a new calendar event.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.events.createEvent">API Reference</a>
 */
public class ClientV1EventsCreateEventCommand extends Command {

    /**
     * Create a new ClientV1EventsCreateEventCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     * @param body    Request body.
     */
    public ClientV1EventsCreateEventCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query,
            Object body
    ) {
        super(
                "/v1/events",
                "post",
                headers,
                params,
                query,
                body
        );
    }
}
