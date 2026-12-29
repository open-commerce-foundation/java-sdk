package dev.omninet.sdk.fbo;

import dev.omninet.sdk.OmninetClient;
import dev.omninet.sdk.fbo.model.*;

public final class FboService {

    private final OmninetClient client;

    public FboService(OmninetClient client) {
        this.client = client;
    }

    public LocationMarketListResponse locationMarketList(LocationMarketListRequest request) {
        request.validate();
        return client.post("/v1/location/market/list", request, LocationMarketListResponse.class);
    }

    public PricesProductPriceUpdateResponse productPriceUpdate(PricesProductPriceUpdateRequest request) {
        request.validate();
        return client.post("/v1/product/price/update", request, PricesProductPriceUpdateResponse.class);
    }

    public PricesProductPriceListResponse productPriceList(PricesProductPriceListRequest request) {
        request.validate();
        return client.post("/v1/product/price/info", request, PricesProductPriceListResponse.class);
    }

    public StocksFboProductStockListResponse fboProductStockList(StocksFboProductStockListRequest request) {
        request.validate();
        return client.post("/v1/product/fbo/stock/info", request, StocksFboProductStockListResponse.class);
    }

    public ShipmentFboCreateResponse fboShipmentCreate(ShipmentFboCreateRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/create", request, ShipmentFboCreateResponse.class);
    }

    public ShipmentFboUpdateResponse fboShipmentUpdate(ShipmentFboUpdateRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/update", request, ShipmentFboUpdateResponse.class);
    }

    public ShipmentFboConfirmResponse fboShipmentConfirm(ShipmentFboConfirmRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/confirm", request, ShipmentFboConfirmResponse.class);
    }

    public ShipmentFboCancelResponse fboShipmentCancel(ShipmentFboCancelRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/cancel", request, ShipmentFboCancelResponse.class);
    }

    public ShipmentFboGetResponse fboShipmentGet(ShipmentFboGetRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/get", request, ShipmentFboGetResponse.class);
    }

    public ShipmentFboListResponse fboShipmentList(ShipmentFboListRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/list", request, ShipmentFboListResponse.class);
    }

    public ShipmentFboTimeslotListResponse fboShipmentTimeslotList(ShipmentFboTimeslotListRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/timeslot-list", request, ShipmentFboTimeslotListResponse.class);
    }

    public ShipmentFboPackageUpdateResponse fboShipmentPackageUpdate(
            ShipmentFboPackageUpdateRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/package/update", request,
                ShipmentFboPackageUpdateResponse.class);
    }

    public ShipmentFboPackageAddResponse fboShipmentPackageAdd(ShipmentFboPackageAddRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/package/add", request, ShipmentFboPackageAddResponse.class);
    }

    public ShipmentFboPackageRemoveResponse fboShipmentPackageRemove(
            ShipmentFboPackageRemoveRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/package/remove", request,
                ShipmentFboPackageRemoveResponse.class);
    }

    public LabelFboItemsGetResponse fboLabelItemsGet(LabelFboItemsGetRequest request) {
        request.validate();
        return client.post("/v1/label/fbo/items/get", request, LabelFboItemsGetResponse.class);
    }

    public LabelFboPackagesGetResponse fboLabelPackagesGet(LabelFboPackagesGetRequest request) {
        request.validate();
        return client.post("/v1/label/fbo/packages/get", request, LabelFboPackagesGetResponse.class);
    }

    public ShipmentFboDocumentListResponse fboShipmentDocumentList(ShipmentFboDocumentListRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/document/list", request, ShipmentFboDocumentListResponse.class);
    }

    public ShipmentFboDocumentGetResponse fboShipmentDocumentGet(ShipmentFboDocumentGetRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/document/get", request, ShipmentFboDocumentGetResponse.class);
    }

    public OrdersFboOrderListResponse fboOrderList(OrdersFboOrderListRequest request) {
        request.validate();
        return client.post("/v1/order/fbo/list", request, OrdersFboOrderListResponse.class);
    }

    public OrdersFboOrderUpdatesListResponse fboOrderUpdatesList(OrdersFboOrderUpdatesListRequest request) {
        request.validate();
        return client.post("/v1/order/fbo/status/list", request, OrdersFboOrderUpdatesListResponse.class);
    }

    public ProductMappingListResponse productMappingList(ProductMappingListRequest request) {
        request.validate();
        return client.post("/v1/product/mapping/list", request, ProductMappingListResponse.class);
    }

    public ProductArchiveUpdateResponse productArchiveUpdate(ProductArchiveUpdateRequest request) {
        request.validate();
        return client.post("/v1/product/archive/update", request, ProductArchiveUpdateResponse.class);
    }

    public ShipmentSlotReserveResponse fboShipmentSlotReserve(ShipmentSlotReserveRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/slot/reserve", request, ShipmentSlotReserveResponse.class);
    }

    public ShipmentSlotCancelResponse fboShipmentSlotCancel(ShipmentSlotCancelRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/slot/cancel", request, ShipmentSlotCancelResponse.class);
    }

    public ShipmentPassUpdateResponse fboShipmentPassUpdate(ShipmentPassUpdateRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/pass/update", request, ShipmentPassUpdateResponse.class);
    }

    public ShipmentFboLocationCheckResponse fboShipmentLocationCheck(
            ShipmentFboLocationCheckRequest request) {
        request.validate();
        return client.post("/v1/shipment/fbo/location/check", request,
                ShipmentFboLocationCheckResponse.class);
    }

}
