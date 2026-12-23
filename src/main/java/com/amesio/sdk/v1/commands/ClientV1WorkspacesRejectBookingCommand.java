/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Reject a workspace booking.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.rejectBooking">API Reference</a>
 */
public class ClientV1WorkspacesRejectBookingCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesRejectBookingCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     * @param body    Request body.
     */
    public ClientV1WorkspacesRejectBookingCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query,
            Object body
    ) {
        super(
                "/v1/workspaces/{workspaceId}/bookings/{bookingId}/reject",
                "post",
                headers,
                params,
                query,
                body
        );
    }
}
