/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Cancel a booking of the workspace.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.cancelWorkspaceBooking">API Reference</a>
 */
public class ClientV1WorkspacesCancelBookingCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesCancelBookingCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesCancelBookingCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/bookings/{bookingId}/cancel",
                "post",
                headers,
                params,
                query,
                null
        );
    }
}
