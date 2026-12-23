/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Find a client by email, phone or external reference, and fill it or create it.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.upsertWorkspaceClient">API Reference</a>
 */
public class ClientV1WorkspacesUpsertClientCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesUpsertClientCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     * @param body    Request body.
     */
    public ClientV1WorkspacesUpsertClientCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query,
            Object body
    ) {
        super(
                "/v1/workspaces/{workspaceId}/clients/upsert",
                "post",
                headers,
                params,
                query,
                body
        );
    }
}
