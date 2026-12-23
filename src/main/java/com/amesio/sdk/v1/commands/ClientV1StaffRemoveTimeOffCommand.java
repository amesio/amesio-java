/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Withdraw time off the app wrote.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.staff.removeStaffTimeOff">API Reference</a>
 */
public class ClientV1StaffRemoveTimeOffCommand extends Command {

    /**
     * Create a new ClientV1StaffRemoveTimeOffCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1StaffRemoveTimeOffCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/staff/{memberId}/time-off/{externalRef}",
                "delete",
                headers,
                params,
                query,
                null
        );
    }
}
