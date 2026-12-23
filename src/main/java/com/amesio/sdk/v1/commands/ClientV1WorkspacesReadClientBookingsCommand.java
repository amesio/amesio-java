/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * List a client's bookings.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.listWorkspaceClientBookings">API Reference</a>
 */
public class ClientV1WorkspacesReadClientBookingsCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesReadClientBookingsCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesReadClientBookingsCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/clients/{clientId}/bookings",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
