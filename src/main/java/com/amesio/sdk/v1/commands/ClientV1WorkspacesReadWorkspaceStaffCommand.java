/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * List the members of a workspace.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.listWorkspaceStaff">API Reference</a>
 */
public class ClientV1WorkspacesReadWorkspaceStaffCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesReadWorkspaceStaffCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesReadWorkspaceStaffCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/staff",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
