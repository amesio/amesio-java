/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * List workspace clients.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.listWorkspaceClients">API Reference</a>
 */
public class ClientV1WorkspacesListClientsCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesListClientsCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesListClientsCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/clients",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
