# dbs

## cancellationList

`POST /v1/cancellation/list`

Список заявок на отмену заказа.

**Request body:** `CancellationListRequest`

**Response:** `CancellationListResponse`

```java
var request = CancellationListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().cancellationList(request);
```

## cancellationUpdate

`POST /v1/cancellation/update`

Обновление статуса заявки на отмену заказа.

**Request body:** `CancellationUpdateRequest`

**Response:** `CancellationUpdateResponse`

```java
var request = CancellationUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().cancellationUpdate(request);
```

## dbsTrackingGet

`POST /v1/dbs/tracking/get`

Получение данных Express-tracking по заказу.

**Request body:** `DbsTrackingGetRequest`

**Response:** `DbsTrackingGetResponse`

```java
var request = DbsTrackingGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().dbsTrackingGet(request);
```

## locationArchive

`POST /v1/location/archive`

Архивирование и разархивирование локации.

**Request body:** `LocationArchiveRequest`

**Response:** `LocationArchiveResponse`

```java
var request = LocationArchiveRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().locationArchive(request);
```

## locationCreate

`POST /v1/location/create`

Создание локаций.

**Request body:** `LocationCreateRequest`

**Response:** `LocationCreateResponse`

```java
var request = LocationCreateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().locationCreate(request);
```

## locationList

`POST /v1/location/list`

Список локаций с фильтрами и пагинацией.

**Request body:** `LocationListRequest`

**Response:** `LocationListResponse`

```java
var request = LocationListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().locationList(request);
```

## locationUpdate

`POST /v1/location/update`

Обновление локации.

**Request body:** `LocationUpdateRequest`

**Response:** `LocationUpdateResponse`

```java
var request = LocationUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().locationUpdate(request);
```

## dbsCancelReasonList

`POST /v1/order/dbs/cancel/reason/list`

Справочник причин отмены DBS.

**Response:** `CancelReasonListResponse`

```java
var response = client.dbs().dbsCancelReasonList();
```

## orderDeliveryAddressUpdate

`POST /v1/order/dbs/delivery-address/set`

Обновление адреса доставки.

**Request body:** `OrderDeliveryAddressUpdateRequest`

**Response:** `OrderDeliveryAddressUpdateResponse`

```java
var request = OrderDeliveryAddressUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().orderDeliveryAddressUpdate(request);
```

## orderDeliveryCostGet

`POST /v1/order/dbs/delivery-cost/get`

Получение стоимости доставки по `client_order_ids` и/или списку `merchant_order_ids`.

**Request body:** `OrderDeliveryCostGetRequest`

**Response:** `OrderDeliveryCostGetResponse`

```java
var request = OrderDeliveryCostGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().orderDeliveryCostGet(request);
```

## orderDeliveryProviderUpdate

`POST /v1/order/dbs/delivery-provider/update`

Передача внешнего трек-номера (от СД).

**Request body:** `OrderDeliveryProviderUpdateRequest`

**Response:** `OrderDeliveryProviderUpdateResponse`

```java
var request = OrderDeliveryProviderUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().orderDeliveryProviderUpdate(request);
```

## orderExemplarUpdate

`POST /v1/order/dbs/exemplar/set`

Передача сведений об экземплярах товаров.

**Request body:** `OrderExemplarUpdateRequest`

**Response:** `OrderExemplarUpdateResponse`

```java
var request = OrderExemplarUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().orderExemplarUpdate(request);
```

## orderHandoverCodeUpdate

`POST /v1/order/dbs/handover-code/set`

Передача кода вручения по заказам продавца.

**Request body:** `OrderHandoverCodeUpdateRequest`

**Response:** `OrderHandoverCodeUpdateResponse`

```java
var request = OrderHandoverCodeUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().orderHandoverCodeUpdate(request);
```

## orderList

`POST /v1/order/dbs/list`

Получение списка заказов.

**Request body:** `OrderListRequest`

**Response:** `OrderListResponse`

```java
var request = OrderListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().orderList(request);
```

## orderUpdatesList

`POST /v1/order/dbs/status/list`

Получение обновлений статусов заказов.

**Request body:** `OrderUpdatesListRequest`

**Response:** `OrderUpdatesListResponse`

```java
var request = OrderUpdatesListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().orderUpdatesList(request);
```

## orderStatusUpdate

`POST /v1/order/dbs/status/update`

Обновление статуса заказа.

**Request body:** `OrderStatusUpdateRequest`

**Response:** `OrderStatusUpdateResponse`

```java
var request = OrderStatusUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().orderStatusUpdate(request);
```

## orderTimeslotUpdate

`POST /v1/order/dbs/timeslot/set`

Установить слот доставки.

**Request body:** `OrderTimeslotUpdateRequest`

**Response:** `OrderTimeslotUpdateResponse`

```java
var request = OrderTimeslotUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().orderTimeslotUpdate(request);
```

## orderUpdGet

`POST /v1/order/dbs/upd/get`

Получение данных УПД по `client_order_ids` и/или списку `merchant_order_ids`.

**Request body:** `OrderUpdGetRequest`

**Response:** `OrderUpdGetResponse`

```java
var request = OrderUpdGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().orderUpdGet(request);
```

## polygonAdditionalOptionsList

`POST /v1/polygon/additional-options/list`

Справочник дополнительных опций доставки.

**Request body:** `PolygonAdditionalOptionsListRequest`

**Response:** `PolygonAdditionalOptionsListResponse`

```java
var request = PolygonAdditionalOptionsListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().polygonAdditionalOptionsList(request);
```

## polygonBind

`POST /v1/polygon/bind`

Привязка полигона к складу.

**Request body:** `PolygonBindRequest`

**Response:** `PolygonBindResponse`

```java
var request = PolygonBindRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().polygonBind(request);
```

## polygonCoordinatesUpdate

`POST /v1/polygon/coordinates/update`

Обновление координат полигона.

**Request body:** `PolygonCoordinatesUpdateRequest`

**Response:** `PolygonCoordinatesUpdateResponse`

```java
var request = PolygonCoordinatesUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().polygonCoordinatesUpdate(request);
```

## polygonCreate

`POST /v1/polygon/create`

Создание полигонов доставки.

**Request body:** `PolygonCreateRequest`

**Response:** `PolygonCreateResponse`

```java
var request = PolygonCreateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().polygonCreate(request);
```

## polygonDelete

`POST /v1/polygon/delete`

Удаление полигона.

**Request body:** `PolygonDeleteRequest`

**Response:** `PolygonDeleteResponse`

```java
var request = PolygonDeleteRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().polygonDelete(request);
```

## polygonDeliveryOptionsCalculate

`POST /v1/polygon/delivery-options/calculate`

Расчёт вариантов Express-доставки (Dynamic Express).

**Request body:** `PolygonDeliveryOptionsCalculateRequest`

**Response:** `PolygonDeliveryOptionsCalculateResponse`

```java
var request = PolygonDeliveryOptionsCalculateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().polygonDeliveryOptionsCalculate(request);
```

## polygonDeliveryOptionsUpdate

`POST /v1/polygon/delivery-options/update`

Обновление опций доставки (диапазоны, цена, время).

**Request body:** `PolygonDeliveryOptionsUpdateRequest`

**Response:** `PolygonDeliveryOptionsUpdateResponse`

```java
var request = PolygonDeliveryOptionsUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().polygonDeliveryOptionsUpdate(request);
```

## polygonList

`POST /v1/polygon/list`

Список полигонов с фильтрами и пагинацией.

**Request body:** `PolygonListRequest`

**Response:** `PolygonListResponse`

```java
var request = PolygonListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().polygonList(request);
```

## productArchiveUpdate

`POST /v1/product/archive/update`

Архивирование и разархивирование товара.

**Request body:** `ProductArchiveUpdateRequest`

**Response:** `ProductArchiveUpdateResponse`

```java
var request = ProductArchiveUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().productArchiveUpdate(request);
```

## productMappingList

`POST /v1/product/mapping/list`

Список соответствий товаров (`offer_id` ↔ `product_id`).

**Request body:** `ProductMappingListRequest`

**Response:** `ProductMappingListResponse`

```java
var request = ProductMappingListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().productMappingList(request);
```

## productPriceList

`POST /v1/product/price/info`

Получение цен товаров.

**Request body:** `PricesProductPriceListRequest`

**Response:** `PricesProductPriceListResponse`

```java
var request = PricesProductPriceListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().productPriceList(request);
```

## productPriceUpdate

`POST /v1/product/price/update`

Загрузка (обновление) цен товаров.

**Request body:** `PricesProductPriceUpdateRequest`

**Response:** `PricesProductPriceUpdateResponse`

```java
var request = PricesProductPriceUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().productPriceUpdate(request);
```

## productStockList

`POST /v1/product/stock/info`

Получение остатков товаров.

**Request body:** `StocksProductStockListRequest`

**Response:** `StocksProductStockListResponse`

```java
var request = StocksProductStockListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().productStockList(request);
```

## productStockUpdate

`POST /v1/product/stock/update`

Загрузка (обновление) остатков.

**Request body:** `StocksProductStockUpdateRequest`

**Response:** `StocksProductStockUpdateResponse`

```java
var request = StocksProductStockUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().productStockUpdate(request);
```

## providerApplicationList

`POST /v1/provider/application/list`

Статусы заявок на провайдера.

**Request body:** `ProviderApplicationListRequest`

**Response:** `ProviderApplicationListResponse`

```java
var request = ProviderApplicationListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().providerApplicationList(request);
```

## providerApply

`POST /v1/provider/apply`

Заявка на добавление провайдера.

**Request body:** `ProviderApplyRequest`

**Response:** `ProviderApplyResponse`

```java
var request = ProviderApplyRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().providerApply(request);
```

## providerList

`POST /v1/provider/list`

Справочник провайдеров.

**Request body:** `ProviderListRequest`

**Response:** `ProviderListResponse`

```java
var request = ProviderListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().providerList(request);
```

## returnStatusUpdate

`POST /v1/return/dbs/status/set`

Установка статуса заявки на возврат.

**Request body:** `ReturnStatusUpdateRequest`

**Response:** `ReturnStatusUpdateResponse`

```java
var request = ReturnStatusUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().returnStatusUpdate(request);
```

## returnTimeslotUpdate

`POST /v1/return/dbs/timeslot/set`

Перенести слот забора курьера по заявке возврата.

**Request body:** `ReturnTimeslotUpdateRequest`

**Response:** `ReturnTimeslotUpdateResponse`

```java
var request = ReturnTimeslotUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().returnTimeslotUpdate(request);
```

## returnGet

`POST /v1/return/get`

Детализированный просмотр заявки на возврат.

**Request body:** `ReturnGetRequest`

**Response:** `ReturnGetResponse`

```java
var request = ReturnGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().returnGet(request);
```

## returnList

`POST /v1/return/list`

Список заявок на возвраты клиента.

**Request body:** `ReturnListRequest`

**Response:** `ReturnListResponse`

```java
var request = ReturnListRequest.builder()
        // Set request fields here.
        .build();

var response = client.dbs().returnList(request);
```
