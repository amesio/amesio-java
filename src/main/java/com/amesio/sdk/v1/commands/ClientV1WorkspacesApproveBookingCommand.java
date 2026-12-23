/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Approve a workspace booking.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.approveBooking">API Reference</a>
 */
public class ClientV1WorkspacesApproveBookingCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesApproveBookingCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     * @param body    Request body.
     */
    public ClientV1WorkspacesApproveBookingCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query,
            Object body
    ) {
        super(
                "/v1/workspaces/{workspaceId}/bookings/{bookingId}/approve",
                "post",
                headers,
                params,
                query,
                body
        );
    }
}
