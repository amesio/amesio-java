/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Check a booking in at the front desk.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.checkInBooking">API Reference</a>
 */
public class ClientV1WorkspacesCheckInBookingCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesCheckInBookingCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesCheckInBookingCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/bookings/{bookingId}/check-in",
                "post",
                headers,
                params,
                query,
                null
        );
    }
}
