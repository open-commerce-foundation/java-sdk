package dev.omninet.sdk.dbs;

import dev.omninet.sdk.OmninetClient;
import dev.omninet.sdk.dbs.model.*;

public final class DbsService {

    private final OmninetClient client;

    public DbsService(OmninetClient client) {
        this.client = client;
    }

    public LocationCreateResponse locationCreate(LocationCreateRequest request) {
        request.validate();
        return client.post("/v1/location/create", request, LocationCreateResponse.class);
    }

    public LocationUpdateResponse locationUpdate(LocationUpdateRequest request) {
        request.validate();
        return client.post("/v1/location/update", request, LocationUpdateResponse.class);
    }

    public LocationArchiveResponse locationArchive(LocationArchiveRequest request) {
        request.validate();
        return client.post("/v1/location/archive", request, LocationArchiveResponse.class);
    }

    public LocationListResponse locationList(LocationListRequest request) {
        request.validate();
        return client.post("/v1/location/list", request, LocationListResponse.class);
    }

    public PolygonAdditionalOptionsListResponse polygonAdditionalOptionsList(
            PolygonAdditionalOptionsListRequest request) {
        request.validate();
        return client.post("/v1/polygon/additional-options/list", request,
                PolygonAdditionalOptionsListResponse.class);
    }

    public PolygonCreateResponse polygonCreate(PolygonCreateRequest request) {
        request.validate();
        return client.post("/v1/polygon/create", request, PolygonCreateResponse.class);
    }

    public PolygonCoordinatesUpdateResponse polygonCoordinatesUpdate(
            PolygonCoordinatesUpdateRequest request) {
        request.validate();
        return client.post("/v1/polygon/coordinates/update", request, PolygonCoordinatesUpdateResponse.class);
    }

    public PolygonDeliveryOptionsUpdateResponse polygonDeliveryOptionsUpdate(
            PolygonDeliveryOptionsUpdateRequest request) {
        request.validate();
        return client.post("/v1/polygon/delivery-options/update", request,
                PolygonDeliveryOptionsUpdateResponse.class);
    }

    public PolygonDeleteResponse polygonDelete(PolygonDeleteRequest request) {
        request.validate();
        return client.post("/v1/polygon/delete", request, PolygonDeleteResponse.class);
    }

    public PolygonListResponse polygonList(PolygonListRequest request) {
        request.validate();
        return client.post("/v1/polygon/list", request, PolygonListResponse.class);
    }

    public PolygonBindResponse polygonBind(PolygonBindRequest request) {
        request.validate();
        return client.post("/v1/polygon/bind", request, PolygonBindResponse.class);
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

    public OrderListResponse orderList(OrderListRequest request) {
        request.validate();
        return client.post("/v1/order/dbs/list", request, OrderListResponse.class);
    }

    public OrderUpdatesListResponse orderUpdatesList(OrderUpdatesListRequest request) {
        request.validate();
        return client.post("/v1/order/dbs/status/list", request, OrderUpdatesListResponse.class);
    }

    public OrderExemplarUpdateResponse orderExemplarUpdate(OrderExemplarUpdateRequest request) {
        request.validate();
        return client.post("/v1/order/dbs/exemplar/set", request, OrderExemplarUpdateResponse.class);
    }

    public CancelReasonListResponse dbsCancelReasonList() {
        return client.post("/v1/order/dbs/cancel/reason/list", null, CancelReasonListResponse.class);
    }

    public OrderStatusUpdateResponse orderStatusUpdate(OrderStatusUpdateRequest request) {
        request.validate();
        return client.post("/v1/order/dbs/status/update", request, OrderStatusUpdateResponse.class);
    }

    public OrderTimeslotUpdateResponse orderTimeslotUpdate(OrderTimeslotUpdateRequest request) {
        request.validate();
        return client.post("/v1/order/dbs/timeslot/set", request, OrderTimeslotUpdateResponse.class);
    }

    public OrderDeliveryAddressUpdateResponse orderDeliveryAddressUpdate(
            OrderDeliveryAddressUpdateRequest request) {
        request.validate();
        return client.post("/v1/order/dbs/delivery-address/set", request,
                OrderDeliveryAddressUpdateResponse.class);
    }

    public OrderDeliveryProviderUpdateResponse orderDeliveryProviderUpdate(
            OrderDeliveryProviderUpdateRequest request) {
        request.validate();
        return client.post("/v1/order/dbs/delivery-provider/update", request,
                OrderDeliveryProviderUpdateResponse.class);
    }

    public OrderDeliveryCostGetResponse orderDeliveryCostGet(OrderDeliveryCostGetRequest request) {
        request.validate();
        return client.post("/v1/order/dbs/delivery-cost/get", request, OrderDeliveryCostGetResponse.class);
    }

    public OrderHandoverCodeUpdateResponse orderHandoverCodeUpdate(OrderHandoverCodeUpdateRequest request) {
        request.validate();
        return client.post("/v1/order/dbs/handover-code/set", request, OrderHandoverCodeUpdateResponse.class);
    }

    public OrderUpdGetResponse orderUpdGet(OrderUpdGetRequest request) {
        request.validate();
        return client.post("/v1/order/dbs/upd/get", request, OrderUpdGetResponse.class);
    }

    public CancellationListResponse cancellationList(CancellationListRequest request) {
        request.validate();
        return client.post("/v1/cancellation/list", request, CancellationListResponse.class);
    }

    public CancellationUpdateResponse cancellationUpdate(CancellationUpdateRequest request) {
        request.validate();
        return client.post("/v1/cancellation/update", request, CancellationUpdateResponse.class);
    }

    public ReturnListResponse returnList(ReturnListRequest request) {
        request.validate();
        return client.post("/v1/return/list", request, ReturnListResponse.class);
    }

    public ReturnGetResponse returnGet(ReturnGetRequest request) {
        request.validate();
        return client.post("/v1/return/get", request, ReturnGetResponse.class);
    }

    public ReturnStatusUpdateResponse returnStatusUpdate(ReturnStatusUpdateRequest request) {
        request.validate();
        return client.post("/v1/return/dbs/status/set", request, ReturnStatusUpdateResponse.class);
    }

    public ReturnTimeslotUpdateResponse returnTimeslotUpdate(ReturnTimeslotUpdateRequest request) {
        request.validate();
        return client.post("/v1/return/dbs/timeslot/set", request, ReturnTimeslotUpdateResponse.class);
    }

    public ProductMappingListResponse productMappingList(ProductMappingListRequest request) {
        request.validate();
        return client.post("/v1/product/mapping/list", request, ProductMappingListResponse.class);
    }

    public ProductArchiveUpdateResponse productArchiveUpdate(ProductArchiveUpdateRequest request) {
        request.validate();
        return client.post("/v1/product/archive/update", request, ProductArchiveUpdateResponse.class);
    }

    public PolygonDeliveryOptionsCalculateResponse polygonDeliveryOptionsCalculate(
            PolygonDeliveryOptionsCalculateRequest request) {
        request.validate();
        return client.post("/v1/polygon/delivery-options/calculate", request,
                PolygonDeliveryOptionsCalculateResponse.class);
    }

    public DbsTrackingGetResponse dbsTrackingGet(DbsTrackingGetRequest request) {
        request.validate();
        return client.post("/v1/dbs/tracking/get", request, DbsTrackingGetResponse.class);
    }

    public ProviderListResponse providerList(ProviderListRequest request) {
        request.validate();
        return client.post("/v1/provider/list", request, ProviderListResponse.class);
    }

    public ProviderApplyResponse providerApply(ProviderApplyRequest request) {
        request.validate();
        return client.post("/v1/provider/apply", request, ProviderApplyResponse.class);
    }

    public ProviderApplicationListResponse providerApplicationList(ProviderApplicationListRequest request) {
        request.validate();
        return client.post("/v1/provider/application/list", request, ProviderApplicationListResponse.class);
    }

}
