/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Get the authenticated user identity.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.users.whoAmI">API Reference</a>
 */
public class ClientV1UsersWhoamiCommand extends Command {

    /**
     * Create a new ClientV1UsersWhoamiCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1UsersWhoamiCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/auth/whoami",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
