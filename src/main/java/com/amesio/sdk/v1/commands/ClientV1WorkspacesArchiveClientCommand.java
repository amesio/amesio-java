/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Archive a client.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.archiveClient">API Reference</a>
 */
public class ClientV1WorkspacesArchiveClientCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesArchiveClientCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesArchiveClientCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/clients/{clientId}",
                "delete",
                headers,
                params,
                query,
                null
        );
    }
}
