/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * List bookings for a workspace (paginated).
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.listWorkspaceBookings">API Reference</a>
 */
public class ClientV1WorkspacesReadWorkspaceBookingsCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesReadWorkspaceBookingsCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesReadWorkspaceBookingsCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/bookings",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
