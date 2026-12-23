/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Read the history of a booking.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.readBookingTimeline">API Reference</a>
 */
public class ClientV1WorkspacesReadBookingTimelineCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesReadBookingTimelineCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesReadBookingTimelineCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/bookings/{bookingId}/timeline",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
