/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * List the time off the calling app wrote.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.staff.listStaffTimeOff">API Reference</a>
 */
public class ClientV1StaffReadTimeOffCommand extends Command {

    /**
     * Create a new ClientV1StaffReadTimeOffCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1StaffReadTimeOffCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/staff/time-off",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
