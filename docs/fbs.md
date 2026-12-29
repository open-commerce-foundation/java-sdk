# fbs

## fbsLabelFbsPackagesGet

`POST /v1/label/fbs/packages/get`

Этикетки грузомест отгрузки (короба и паллеты).

**Request body:** `OrdersFbsShipmentPackageLabelsGetRequest`

**Response:** `OrdersFbsShipmentPackageLabelsGetResponse`

```java
var request = OrdersFbsShipmentPackageLabelsGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsLabelFbsPackagesGet(request);
```

## fbsLabelFbsShipmentGet

`POST /v1/label/fbs/shipment/get`

Этикетки для всей отгрузки одним документом.

**Request body:** `OrdersFbsShipmentLabelsGetRequest`

**Response:** `OrdersFbsShipmentLabelGetResponse`

```java
var request = OrdersFbsShipmentLabelsGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsLabelFbsShipmentGet(request);
```

## marketLocationList

`POST /v1/market/location/list`

Список складов маркетплейса, доступных для подключения FBS.

**Request body:** `MarketLocationListRequest`

**Response:** `MarketLocationListResponse`

```java
var request = MarketLocationListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().marketLocationList(request);
```

## merchantLocationArchive

`POST /v1/merchant/location/archive`

Архивирование и разархивирование склада продавца.

**Request body:** `LocationArchiveRequest`

**Response:** `LocationArchiveResponse`

```java
var request = LocationArchiveRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().merchantLocationArchive(request);
```

## merchantLocationCreate

`POST /v1/merchant/location/create`

Создание склада продавца.

**Request body:** `LocationCreateRequest`

**Response:** `LocationCreateResponse`

```java
var request = LocationCreateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().merchantLocationCreate(request);
```

## merchantLocationList

`POST /v1/merchant/location/list`

Список складов продавца и их привязок к складам маркетплейса.

**Request body:** `LocationListRequest`

**Response:** `LocationListResponse`

```java
var request = LocationListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().merchantLocationList(request);
```

## merchantLocationUpdate

`POST /v1/merchant/location/update`

Обновление склада продавца.

**Request body:** `LocationUpdateRequest`

**Response:** `LocationUpdateResponse`

```java
var request = LocationUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().merchantLocationUpdate(request);
```

## fbsOrderCancel

`POST /v1/order/fbs/cancel`

Отмена заказа продавцом.

**Request body:** `OrdersFbsOrderCancelRequest`

**Response:** `OrdersFbsOrderCancelResponse`

```java
var request = OrdersFbsOrderCancelRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsOrderCancel(request);
```

## fbsCancelReasonList

`POST /v1/order/fbs/cancel/reason/list`

Справочник причин отмены FBS.

**Response:** `CancelReasonListResponse`

```java
var response = client.fbs().fbsCancelReasonList();
```

## fbsOrderCourierHandoverCodeGet

`POST /v1/order/fbs/courier-handover-code/get`

Получение кодов передачи заказов курьеру.

**Request body:** `OrdersFbsCourierHandoverCodeGetRequest`

**Response:** `OrdersFbsCourierHandoverCodeGetResponse`

```java
var request = OrdersFbsCourierHandoverCodeGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsOrderCourierHandoverCodeGet(request);
```

## fbsOrderExemplarUpdate

`POST /v1/order/fbs/exemplar/set`

Передача сведений об экземплярах товаров.

**Request body:** `OrdersFbsOrderExemplarUpdateRequest`

**Response:** `OrdersFbsOrderExemplarUpdateResponse`

```java
var request = OrdersFbsOrderExemplarUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsOrderExemplarUpdate(request);
```

## fbsOrderLabelsGet

`POST /v1/order/fbs/labels/get`

Получение этикеток для набора заказов.

**Request body:** `OrdersFbsOrderLabelsGetRequest`

**Response:** `OrdersFbsOrderLabelsGetResponse`

```java
var request = OrdersFbsOrderLabelsGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsOrderLabelsGet(request);
```

## fbsOrderList

`POST /v1/order/fbs/list`

Список заказов FBS с фильтрами и пагинацией.

**Request body:** `OrdersFbsOrderListRequest`

**Response:** `OrdersFbsOrderListResponse`

```java
var request = OrdersFbsOrderListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsOrderList(request);
```

## fbsOrderUpdatesList

`POST /v1/order/fbs/status/list`

Получение обновлений статусов заказов.

**Request body:** `OrdersFbsOrderUpdatesListRequest`

**Response:** `OrdersFbsOrderUpdatesListResponse`

```java
var request = OrdersFbsOrderUpdatesListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsOrderUpdatesList(request);
```

## fbsOrderStatusUpdate

`POST /v1/order/fbs/status/update`

Ручное изменение статуса заказа.

**Request body:** `OrdersFbsOrderStatusUpdateRequest`

**Response:** `OrdersFbsOrderStatusUpdateResponse`

```java
var request = OrdersFbsOrderStatusUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsOrderStatusUpdate(request);
```

## fbsPackageCreate

`POST /v1/package/create`

Создание независимых грузомест.

**Request body:** `OrdersFbsPackageCreateRequest`

**Response:** `OrdersFbsPackageCreateResponse`

```java
var request = OrdersFbsPackageCreateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsPackageCreate(request);
```

## fbsPackageGet

`POST /v1/package/get`

Карточка грузоместа.

**Request body:** `OrdersFbsPackageGetRequest`

**Response:** `OrdersFbsPackageDetails`

```java
var request = OrdersFbsPackageGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsPackageGet(request);
```

## fbsPackageList

`POST /v1/package/list`

Список грузомест.

**Request body:** `OrdersFbsPackageListRequest`

**Response:** `OrdersFbsPackageListResponse`

```java
var request = OrdersFbsPackageListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsPackageList(request);
```

## fbsPackageUpdate

`POST /v1/package/update`

Обновление грузоместа.

**Request body:** `OrdersFbsPackageUpdateRequest`

**Response:** `OrdersFbsPackageDetails`

```java
var request = OrdersFbsPackageUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsPackageUpdate(request);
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

var response = client.fbs().productArchiveUpdate(request);
```

## productMappingList

`POST /v1/product/mapping/list`

Список соответствий товаров (offer_id ↔ product_id).

**Request body:** `ProductMappingListRequest`

**Response:** `ProductMappingListResponse`

```java
var request = ProductMappingListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().productMappingList(request);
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

var response = client.fbs().productPriceList(request);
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

var response = client.fbs().productPriceUpdate(request);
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

var response = client.fbs().productStockList(request);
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

var response = client.fbs().productStockUpdate(request);
```

## fbsShipmentCancel

`POST /v1/shipment/cancel`

Отмена отгрузки.

**Request body:** `OrdersFbsShipmentCancelRequest`

**Response:** `OrdersFbsShipmentCancelResponse`

```java
var request = OrdersFbsShipmentCancelRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsShipmentCancel(request);
```

## fbsShipmentCreate

`POST /v1/shipment/create`

Создание отгрузки.

**Request body:** `OrdersFbsShipmentCreateRequest`

**Response:** `OrdersFbsShipmentCreateResponse`

```java
var request = OrdersFbsShipmentCreateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsShipmentCreate(request);
```

## fbsShipmentFbsStatusUpdate

`POST /v1/shipment/fbs/status/update`

Обновление статуса отгрузки.

**Request body:** `OrdersFbsShipmentFbsStatusUpdateRequest`

**Response:** `OrdersFbsShipmentFbsStatusUpdateResponse`

```java
var request = OrdersFbsShipmentFbsStatusUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsShipmentFbsStatusUpdate(request);
```

## fbsShipmentGet

`POST /v1/shipment/get`

Детальная карточка отгрузки.

**Request body:** `OrdersFbsShipmentGetRequest`

**Response:** `OrdersFbsShipmentGetResponse`

```java
var request = OrdersFbsShipmentGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsShipmentGet(request);
```

## fbsShipmentList

`POST /v1/shipment/list`

Список отгрузок с фильтрами.

**Request body:** `OrdersFbsShipmentListRequest`

**Response:** `OrdersFbsShipmentListResponse`

```java
var request = OrdersFbsShipmentListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsShipmentList(request);
```

## fbsShipmentPackageAdd

`POST /v1/shipment/package/add`

Добавление грузомест в отгрузку.

**Request body:** `OrdersFbsShipmentPackageAddRequest`

**Response:** `OrdersFbsShipmentPackageAddResponse`

```java
var request = OrdersFbsShipmentPackageAddRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsShipmentPackageAdd(request);
```

## fbsShipmentPackageRemove

`POST /v1/shipment/package/remove`

Удаление грузомест из отгрузки.

**Request body:** `OrdersFbsShipmentPackageRemoveRequest`

**Response:** `OrdersFbsShipmentPackageRemoveResponse`

```java
var request = OrdersFbsShipmentPackageRemoveRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsShipmentPackageRemove(request);
```

## fbsShipmentPassUpdate

`POST /v1/shipment/pass/update`

Создание/обновление пропуска на одну или несколько отгрузок.

**Request body:** `OrdersFbsWarehousePassUpdateRequest`

**Response:** `OrdersFbsWarehousePassUpdateResponse`

```java
var request = OrdersFbsWarehousePassUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fbsShipmentPassUpdate(request);
```

## fboShipmentUpdate

`POST /v1/shipment/update`

Полное обновление состава отгрузки.

**Request body:** `OrdersFbsShipmentUpdateRequest`

**Response:** `OrdersFbsShipmentUpdateResponse`

```java
var request = OrdersFbsShipmentUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbs().fboShipmentUpdate(request);
```
