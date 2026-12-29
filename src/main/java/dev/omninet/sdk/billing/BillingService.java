package dev.omninet.sdk.billing;

import dev.omninet.sdk.OmninetClient;
import dev.omninet.sdk.billing.model.*;

public final class BillingService {

    private final OmninetClient client;

    public BillingService(OmninetClient client) {
        this.client = client;
    }

    public PeriodListResponse billingPeriodList(PeriodListRequest request) {
        request.validate();
        return client.post("/v1/billing/period/list", request, PeriodListResponse.class);
    }

    public ReportGetResponse billingReportGet(ReportGetRequest request) {
        request.validate();
        return client.post("/v1/billing/report/get", request, ReportGetResponse.class);
    }

    public ReportOperationListResponse billingReportOperationList(ReportOperationListRequest request) {
        request.validate();
        return client.post("/v1/billing/report/operation/list", request, ReportOperationListResponse.class);
    }

    public ReportBalanceResponse billingReportBalance(ReportBalanceRequest request) {
        request.validate();
        return client.post("/v1/billing/report/balance", request, ReportBalanceResponse.class);
    }

    public ReportUpdateResponse billingReportUpdate(ReportUpdateRequest request) {
        request.validate();
        return client.post("/v1/billing/report/update", request, ReportUpdateResponse.class);
    }

    public OrderGetResponse billingOrderGet(OrderGetRequest request) {
        request.validate();
        return client.post("/v1/billing/order/get", request, OrderGetResponse.class);
    }

    public ReturnGetResponse billingReturnGet(ReturnGetRequest request) {
        request.validate();
        return client.post("/v1/billing/return/get", request, ReturnGetResponse.class);
    }

    public AccrualTypesResponse billingAccrualTypes(AccrualTypesRequest request) {
        request.validate();
        return client.post("/v1/billing/accrual/types", request, AccrualTypesResponse.class);
    }

    public AccrualListResponse billingAccrualList(AccrualListRequest request) {
        request.validate();
        return client.post("/v1/billing/accrual/list", request, AccrualListResponse.class);
    }

    public ReportExportCreateResponse billingReportExportCreate(ReportExportCreateRequest request) {
        request.validate();
        return client.post("/v1/billing/report/export/create", request, ReportExportCreateResponse.class);
    }

    public ReportExportInfoResponse billingReportExportInfo(ReportExportInfoRequest request) {
        request.validate();
        return client.post("/v1/billing/report/export/info", request, ReportExportInfoResponse.class);
    }

    public ReportExportListResponse billingReportExportList(ReportExportListRequest request) {
        request.validate();
        return client.post("/v1/billing/report/export/list", request, ReportExportListResponse.class);
    }

}
