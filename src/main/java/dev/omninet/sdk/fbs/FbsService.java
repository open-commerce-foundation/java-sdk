package dev.omninet.sdk.fbs;

import dev.omninet.sdk.OmninetClient;
import dev.omninet.sdk.fbs.model.*;

public final class FbsService {

    private final OmninetClient client;

    public FbsService(OmninetClient client) {
        this.client = client;
    }

    public LocationCreateResponse merchantLocationCreate(LocationCreateRequest request) {
        request.validate();
        return client.post("/v1/merchant/location/create", request, LocationCreateResponse.class);
    }

    public LocationUpdateResponse merchantLocationUpdate(LocationUpdateRequest request) {
        request.validate();
        return client.post("/v1/merchant/location/update", request, LocationUpdateResponse.class);
    }

    public LocationArchiveResponse merchantLocationArchive(LocationArchiveRequest request) {
        request.validate();
        return client.post("/v1/merchant/location/archive", request, LocationArchiveResponse.class);
    }

    public LocationListResponse merchantLocationList(LocationListRequest request) {
        request.validate();
        return client.post("/v1/merchant/location/list", request, LocationListResponse.class);
    }

    public MarketLocationListResponse marketLocationList(MarketLocationListRequest request) {
        request.validate();
        return client.post("/v1/market/location/list", request, MarketLocationListResponse.class);
    }

    public PricesProductPriceUpdateResponse productPriceUpdate(PricesProductPriceUpdateRequest request) {
        request.validate();
        return client.post("/v1/product/price/update", request, PricesProductPriceUpdateResponse.class);
    }

    public PricesProductPriceListResponse productPriceList(PricesProductPriceListRequest request) {
        request.validate();
        return client.post("/v1/product/price/info", request, PricesProductPriceListResponse.class);
    }

    public StocksProductStockUpdateResponse productStockUpdate(StocksProductStockUpdateRequest request) {
        request.validate();
        return client.post("/v1/product/stock/update", request, StocksProductStockUpdateResponse.class);
    }

    public StocksProductStockListResponse productStockList(StocksProductStockListRequest request) {
        request.validate();
        return client.post("/v1/product/stock/info", request, StocksProductStockListResponse.class);
    }

    public OrdersFbsOrderListResponse fbsOrderList(OrdersFbsOrderListRequest request) {
        request.validate();
        return client.post("/v1/order/fbs/list", request, OrdersFbsOrderListResponse.class);
    }

    public OrdersFbsOrderUpdatesListResponse fbsOrderUpdatesList(OrdersFbsOrderUpdatesListRequest request) {
        request.validate();
        return client.post("/v1/order/fbs/status/list", request, OrdersFbsOrderUpdatesListResponse.class);
    }

    public OrdersFbsOrderStatusUpdateResponse fbsOrderStatusUpdate(
            OrdersFbsOrderStatusUpdateRequest request) {
        request.validate();
        return client.post("/v1/order/fbs/status/update", request, OrdersFbsOrderStatusUpdateResponse.class);
    }

    public CancelReasonListResponse fbsCancelReasonList() {
        return client.post("/v1/order/fbs/cancel/reason/list", null, CancelReasonListResponse.class);
    }

    public OrdersFbsOrderCancelResponse fbsOrderCancel(OrdersFbsOrderCancelRequest request) {
        request.validate();
        return client.post("/v1/order/fbs/cancel", request, OrdersFbsOrderCancelResponse.class);
    }

    public OrdersFbsCourierHandoverCodeGetResponse fbsOrderCourierHandoverCodeGet(
            OrdersFbsCourierHandoverCodeGetRequest request) {
        request.validate();
        return client.post("/v1/order/fbs/courier-handover-code/get", request,
                OrdersFbsCourierHandoverCodeGetResponse.class);
    }

    public OrdersFbsOrderExemplarUpdateResponse fbsOrderExemplarUpdate(
            OrdersFbsOrderExemplarUpdateRequest request) {
        request.validate();
        return client.post("/v1/order/fbs/exemplar/set", request, OrdersFbsOrderExemplarUpdateResponse.class);
    }

    public OrdersFbsShipmentCreateResponse fbsShipmentCreate(OrdersFbsShipmentCreateRequest request) {
        request.validate();
        return client.post("/v1/shipment/create", request, OrdersFbsShipmentCreateResponse.class);
    }

    public OrdersFbsShipmentListResponse fbsShipmentList(OrdersFbsShipmentListRequest request) {
        request.validate();
        return client.post("/v1/shipment/list", request, OrdersFbsShipmentListResponse.class);
    }

    public OrdersFbsShipmentGetResponse fbsShipmentGet(OrdersFbsShipmentGetRequest request) {
        request.validate();
        return client.post("/v1/shipment/get", request, OrdersFbsShipmentGetResponse.class);
    }

    public OrdersFbsShipmentUpdateResponse fboShipmentUpdate(OrdersFbsShipmentUpdateRequest request) {
        request.validate();
        return client.post("/v1/shipment/update", request, OrdersFbsShipmentUpdateResponse.class);
    }

    public OrdersFbsShipmentPackageAddResponse fbsShipmentPackageAdd(
            OrdersFbsShipmentPackageAddRequest request) {
        request.validate();
        return client.post("/v1/shipment/package/add", request, OrdersFbsShipmentPackageAddResponse.class);
    }

    public OrdersFbsShipmentPackageRemoveResponse fbsShipmentPackageRemove(
            OrdersFbsShipmentPackageRemoveRequest request) {
        request.validate();
        return client.post("/v1/shipment/package/remove", request,
                OrdersFbsShipmentPackageRemoveResponse.class);
    }

    public OrdersFbsShipmentCancelResponse fbsShipmentCancel(OrdersFbsShipmentCancelRequest request) {
        request.validate();
        return client.post("/v1/shipment/cancel", request, OrdersFbsShipmentCancelResponse.class);
    }

    public OrdersFbsShipmentFbsStatusUpdateResponse fbsShipmentFbsStatusUpdate(
            OrdersFbsShipmentFbsStatusUpdateRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbs/status/update", request,
                OrdersFbsShipmentFbsStatusUpdateResponse.class);
    }

    public OrdersFbsWarehousePassUpdateResponse fbsShipmentPassUpdate(
            OrdersFbsWarehousePassUpdateRequest request) {
        request.validate();
        return client.post("/v1/shipment/pass/update", request, OrdersFbsWarehousePassUpdateResponse.class);
    }

    public OrdersFbsOrderLabelsGetResponse fbsOrderLabelsGet(OrdersFbsOrderLabelsGetRequest request) {
        request.validate();
        return client.post("/v1/order/fbs/labels/get", request, OrdersFbsOrderLabelsGetResponse.class);
    }

    public OrdersFbsShipmentPackageLabelsGetResponse fbsLabelFbsPackagesGet(
            OrdersFbsShipmentPackageLabelsGetRequest request) {
        request.validate();
        return client.post("/v1/label/fbs/packages/get", request,
                OrdersFbsShipmentPackageLabelsGetResponse.class);
    }

    public OrdersFbsShipmentLabelGetResponse fbsLabelFbsShipmentGet(
            OrdersFbsShipmentLabelsGetRequest request) {
        request.validate();
        return client.post("/v1/label/fbs/shipment/get", request, OrdersFbsShipmentLabelGetResponse.class);
    }

    public ProductMappingListResponse productMappingList(ProductMappingListRequest request) {
        request.validate();
        return client.post("/v1/product/mapping/list", request, ProductMappingListResponse.class);
    }

    public ProductArchiveUpdateResponse productArchiveUpdate(ProductArchiveUpdateRequest request) {
        request.validate();
        return client.post("/v1/product/archive/update", request, ProductArchiveUpdateResponse.class);
    }

    public OrdersFbsPackageDetails fbsPackageGet(OrdersFbsPackageGetRequest request) {
        request.validate();
        return client.post("/v1/package/get", request, OrdersFbsPackageDetails.class);
    }

    public OrdersFbsPackageListResponse fbsPackageList(OrdersFbsPackageListRequest request) {
        request.validate();
        return client.post("/v1/package/list", request, OrdersFbsPackageListResponse.class);
    }

    public OrdersFbsPackageCreateResponse fbsPackageCreate(OrdersFbsPackageCreateRequest request) {
        request.validate();
        return client.post("/v1/package/create", request, OrdersFbsPackageCreateResponse.class);
    }

    public OrdersFbsPackageDetails fbsPackageUpdate(OrdersFbsPackageUpdateRequest request) {
        request.validate();
        return client.post("/v1/package/update", request, OrdersFbsPackageDetails.class);
    }

}
