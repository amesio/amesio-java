/*
 * Copyright (c) Amesio <support@amesio.com>
 */

package com.amesio.sdk.v1.commands;

import com.amesio.sdk.v1.Command;

import java.util.Map;

/**
 * Get one workspace invoice without the payer.
 *
 * @see <a href="https://amesio.com/business/docs/api/operation/client.v1.finance.getWorkspaceInvoiceSummary">API Reference</a>
 */
public class ClientV1FinanceReadInvoiceSummaryCommand extends Command {

    /**
     * Create a new ClientV1FinanceReadInvoiceSummaryCommand.
     *
     * @param headers Request headers including authorization.
     * @param params  Path parameters.
     * @param query   Query string parameters.
     */
    public ClientV1FinanceReadInvoiceSummaryCommand(
            Map<String, String> headers,
            Map<String, String> params,
            Map<String, Object> query
    ) {
        super(
                "/v1/workspaces/{workspaceId}/invoice-summaries/{invoiceId}",
                "get",
                headers,
                params,
                query,
                null
        );
    }
}
