/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * List workspace service types.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.workspaces.listServiceTypes">API Reference</a>
 */
public class ClientV1WorkspacesListServiceTypesCommand extends Command {

    /**
     * Create a new ClientV1WorkspacesListServiceTypesCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1WorkspacesListServiceTypesCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/service-types",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
