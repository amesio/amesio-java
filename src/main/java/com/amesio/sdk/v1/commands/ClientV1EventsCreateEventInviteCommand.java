/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Invite a user to an event.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.events.createEventInvite">API Reference</a>
 */
public class ClientV1EventsCreateEventInviteCommand extends Command {

    /**
     * Create a new ClientV1EventsCreateEventInviteCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     * @param body    Request body.
     */
    public ClientV1EventsCreateEventInviteCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query,
            Object body
    ) {
        super(
                "/v1/events/{eventId}/invites",
                "post",
                headers,
                params,
                query,
                body
        );
    }
}
