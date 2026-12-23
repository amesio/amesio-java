/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Write a staff member's time off under the app's own reference.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.staff.upsertStaffTimeOff">API Reference</a>
 */
public class ClientV1StaffUpsertTimeOffCommand extends Command {

    /**
     * Create a new ClientV1StaffUpsertTimeOffCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     * @param body    Request body.
     */
    public ClientV1StaffUpsertTimeOffCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query,
            Object body
    ) {
        super(
                "/v1/workspaces/{workspaceId}/staff/{memberId}/time-off/{externalRef}",
                "put",
                headers,
                params,
                query,
                body
        );
    }
}
