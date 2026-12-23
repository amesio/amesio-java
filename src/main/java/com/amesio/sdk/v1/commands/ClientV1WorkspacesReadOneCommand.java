/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Read a single workspace.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.getWorkspace">API Reference</a>
 */
public class ClientV1WorkspacesReadOneCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesReadOneCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesReadOneCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
