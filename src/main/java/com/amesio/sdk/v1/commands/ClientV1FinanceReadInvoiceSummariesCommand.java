/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * List a workspace's invoices without the payer (paginated).
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.finance.listWorkspaceInvoiceSummaries">API Reference</a>
 */
public class ClientV1FinanceReadInvoiceSummariesCommand extends Command {

    /**
     * Create a new ClientV1FinanceReadInvoiceSummariesCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1FinanceReadInvoiceSummariesCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/invoice-summaries",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
