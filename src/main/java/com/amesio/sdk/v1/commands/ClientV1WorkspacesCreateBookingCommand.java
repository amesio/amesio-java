/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Book a service for a client.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.createWorkspaceBooking">API Reference</a>
 */
public class ClientV1WorkspacesCreateBookingCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesCreateBookingCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     * @param body    Request body.
     */
    public ClientV1WorkspacesCreateBookingCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query,
            Object body
    ) {
        super(
                "/v1/workspaces/{workspaceId}/bookings",
                "post",
                headers,
                params,
                query,
                body
        );
    }
}
