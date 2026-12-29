package dev.omninet.sdk.crossborder;

import dev.omninet.sdk.OmninetClient;
import dev.omninet.sdk.crossborder.model.*;

public final class CrossBorderService {

    private final OmninetClient client;

    public CrossBorderService(OmninetClient client) {
        this.client = client;
    }

    public CrossBorderPriceCalculateResponse crossBorderProductPriceCalculate(
            CrossBorderPriceCalculateRequest request) {
        request.validate();
        return client.post("/v1/cross-border/product/price/calculate", request,
                CrossBorderPriceCalculateResponse.class);
    }

    public CrossBorderPriceByDateResponse crossBorderProductPriceInfoByDate(
            CrossBorderPriceByDateRequest request) {
        request.validate();
        return client.post("/v1/product/price/info/by-date", request, CrossBorderPriceByDateResponse.class);
    }

    public CrossBorderCustomsCalculateResponse crossBorderCustomsCalculate(
            CrossBorderCustomsCalculateRequest request) {
        request.validate();
        return client.post("/v1/cross-border/customs/calculate", request,
                CrossBorderCustomsCalculateResponse.class);
    }

    public CrossBorderOrderMutationResponse crossBorderOrderCreate(CrossBorderOrderCreateRequest request) {
        request.validate();
        return client.post("/v1/cross-border/order/create", request, CrossBorderOrderMutationResponse.class);
    }

    public CrossBorderOrderMutationResponse crossBorderOrderUpdate(CrossBorderOrderUpdateRequest request) {
        request.validate();
        return client.post("/v1/cross-border/order/update", request, CrossBorderOrderMutationResponse.class);
    }

    public CrossBorderLabelsGetResponse crossBorderOrderLabelsGet(CrossBorderLabelsGetRequest request) {
        request.validate();
        return client.post("/v1/cross-border/order/labels/get", request, CrossBorderLabelsGetResponse.class);
    }

    public CrossBorderTrackingGetResponse crossBorderOrderTrackingGet(CrossBorderTrackingGetRequest request) {
        request.validate();
        return client.post("/v1/cross-border/order/tracking/get", request,
                CrossBorderTrackingGetResponse.class);
    }

    public CrossBorderOrderCancelResponse crossBorderOrderCancel(CrossBorderOrderCancelRequest request) {
        request.validate();
        return client.post("/v1/cross-border/order/cancel", request, CrossBorderOrderCancelResponse.class);
    }

    public CrossBorderPersonalDataCheckStatusResponse crossBorderPersonalDataCheckStatusGet(
            CrossBorderPersonalDataCheckStatusRequest request) {
        request.validate();
        return client.post("/v1/cross-border/personal-data/checkstatus/get", request,
                CrossBorderPersonalDataCheckStatusResponse.class);
    }

    public CrossBorderReportExportCreateResponse crossBorderReportExportCreate(
            CrossBorderReportExportCreateRequest request) {
        request.validate();
        return client.post("/v1/cross-border/report/export/create", request,
                CrossBorderReportExportCreateResponse.class);
    }

    public CrossBorderReportExportInfoResponse crossBorderReportExportInfo(
            CrossBorderReportExportInfoRequest request) {
        request.validate();
        return client.post("/v1/cross-border/report/export/info", request,
                CrossBorderReportExportInfoResponse.class);
    }

    public CrossBorderMerchantInfoGetResponse crossBorderMerchantInfoGet(
            CrossBorderMerchantInfoGetRequest request) {
        request.validate();
        return client.post("/v1/merchant/info/get", request, CrossBorderMerchantInfoGetResponse.class);
    }

}
