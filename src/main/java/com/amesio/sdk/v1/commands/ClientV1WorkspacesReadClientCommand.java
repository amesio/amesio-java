/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Read a workspace client by ID.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.readWorkspaceClient">API Reference</a>
 */
public class ClientV1WorkspacesReadClientCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesReadClientCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesReadClientCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/clients/{clientId}",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
