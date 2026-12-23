/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Read one booking of a workspace by ID.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.readWorkspaceBooking">API Reference</a>
 */
public class ClientV1WorkspacesReadWorkspaceBookingCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesReadWorkspaceBookingCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesReadWorkspaceBookingCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/bookings/{bookingId}",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
