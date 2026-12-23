/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * List a workspace's payments (paginated).
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.finance.listWorkspacePayments">API Reference</a>
 */
public class ClientV1FinanceReadWorkspacePaymentsCommand extends Command {

    /**
     * Create a new ClientV1FinanceReadWorkspacePaymentsCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1FinanceReadWorkspacePaymentsCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/payments",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
