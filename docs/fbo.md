# fbo

## fboLabelItemsGet

`POST /v1/label/fbo/items/get`

Этикетки (стикеры) товаров отгрузки.

**Request body:** `LabelFboItemsGetRequest`

**Response:** `LabelFboItemsGetResponse`

```java
var request = LabelFboItemsGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboLabelItemsGet(request);
```

## fboLabelPackagesGet

`POST /v1/label/fbo/packages/get`

Этикетки грузовых мест отгрузки (короба, палеты, навалом).

**Request body:** `LabelFboPackagesGetRequest`

**Response:** `LabelFboPackagesGetResponse`

```java
var request = LabelFboPackagesGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboLabelPackagesGet(request);
```

## locationMarketList

`POST /v1/location/market/list`

Список складов маркетплейса для всех моделей работы.

**Request body:** `LocationMarketListRequest`

**Response:** `LocationMarketListResponse`

```java
var request = LocationMarketListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().locationMarketList(request);
```

## fboOrderList

`POST /v1/order/fbo/list`

Список заказов FBO с фильтрами и пагинацией.

**Request body:** `OrdersFboOrderListRequest`

**Response:** `OrdersFboOrderListResponse`

```java
var request = OrdersFboOrderListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboOrderList(request);
```

## fboOrderUpdatesList

`POST /v1/order/fbo/status/list`

Получение обновлений статусов заказов.

**Request body:** `OrdersFboOrderUpdatesListRequest`

**Response:** `OrdersFboOrderUpdatesListResponse`

```java
var request = OrdersFboOrderUpdatesListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboOrderUpdatesList(request);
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

var response = client.fbo().productArchiveUpdate(request);
```

## fboProductStockList

`POST /v1/product/fbo/stock/info`

Получение остатков товаров на складах маркетплейса.

**Request body:** `StocksFboProductStockListRequest`

**Response:** `StocksFboProductStockListResponse`

```java
var request = StocksFboProductStockListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboProductStockList(request);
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

var response = client.fbo().productMappingList(request);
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

var response = client.fbo().productPriceList(request);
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

var response = client.fbo().productPriceUpdate(request);
```

## fboShipmentCancel

`POST /v1/shipment/fbo/cancel`

Отмена отгрузки.

**Request body:** `ShipmentFboCancelRequest`

**Response:** `ShipmentFboCancelResponse`

```java
var request = ShipmentFboCancelRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentCancel(request);
```

## fboShipmentConfirm

`POST /v1/shipment/fbo/confirm`

Подтверждение одной или нескольких отгрузок

**Request body:** `ShipmentFboConfirmRequest`

**Response:** `ShipmentFboConfirmResponse`

```java
var request = ShipmentFboConfirmRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentConfirm(request);
```

## fboShipmentCreate

`POST /v1/shipment/fbo/create`

Создание новой отгрузки в статусе DRAFT.

**Request body:** `ShipmentFboCreateRequest`

**Response:** `ShipmentFboCreateResponse`

```java
var request = ShipmentFboCreateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentCreate(request);
```

## fboShipmentDocumentGet

`POST /v1/shipment/fbo/document/get`

Документ отгрузки со свежей ссылкой на скачивание в выбранном формате.

**Request body:** `ShipmentFboDocumentGetRequest`

**Response:** `ShipmentFboDocumentGetResponse`

```java
var request = ShipmentFboDocumentGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentDocumentGet(request);
```

## fboShipmentDocumentList

`POST /v1/shipment/fbo/document/list`

Список документов отгрузки с фильтрацией по типу.

**Request body:** `ShipmentFboDocumentListRequest`

**Response:** `ShipmentFboDocumentListResponse`

```java
var request = ShipmentFboDocumentListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentDocumentList(request);
```

## fboShipmentGet

`POST /v1/shipment/fbo/get`

Получение полной карточки отгрузки: реквизиты, состав, пропуск, интервал сдачи и грузоместа (packages).

**Request body:** `ShipmentFboGetRequest`

**Response:** `ShipmentFboGetResponse`

```java
var request = ShipmentFboGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentGet(request);
```

## fboShipmentList

`POST /v1/shipment/fbo/list`

Список отгрузок с фильтрацией.

**Request body:** `ShipmentFboListRequest`

**Response:** `ShipmentFboListResponse`

```java
var request = ShipmentFboListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentList(request);
```

## fboShipmentLocationCheck

`POST /v1/shipment/fbo/location/check`

Проверка складов: на какие склады можно отвезти товары в выбранной упаковке и почему нельзя на остальные.

**Request body:** `ShipmentFboLocationCheckRequest`

**Response:** `ShipmentFboLocationCheckResponse`

```java
var request = ShipmentFboLocationCheckRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentLocationCheck(request);
```

## fboShipmentPackageAdd

`POST /v1/shipment/fbo/package/add`

Добавление грузомест в отгрузку.

**Request body:** `ShipmentFboPackageAddRequest`

**Response:** `ShipmentFboPackageAddResponse`

```java
var request = ShipmentFboPackageAddRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentPackageAdd(request);
```

## fboShipmentPackageRemove

`POST /v1/shipment/fbo/package/remove`

Удаление грузомест из отгрузки.

**Request body:** `ShipmentFboPackageRemoveRequest`

**Response:** `ShipmentFboPackageRemoveResponse`

```java
var request = ShipmentFboPackageRemoveRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentPackageRemove(request);
```

## fboShipmentPackageUpdate

`POST /v1/shipment/fbo/package/update`

Создание и обновление грузомест: упаковка товаров отгрузки в короба, палеты и навалом.

**Request body:** `ShipmentFboPackageUpdateRequest`

**Response:** `ShipmentFboPackageUpdateResponse`

```java
var request = ShipmentFboPackageUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentPackageUpdate(request);
```

## fboShipmentPassUpdate

`POST /v1/shipment/fbo/pass/update`

Обновление реквизитов пропуска (данные водителя).

**Request body:** `ShipmentPassUpdateRequest`

**Response:** `ShipmentPassUpdateResponse`

```java
var request = ShipmentPassUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentPassUpdate(request);
```

## fboShipmentSlotCancel

`POST /v1/shipment/fbo/slot/cancel`

Отмена резервирования временного слота.

**Request body:** `ShipmentSlotCancelRequest`

**Response:** `ShipmentSlotCancelResponse`

```java
var request = ShipmentSlotCancelRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentSlotCancel(request);
```

## fboShipmentSlotReserve

`POST /v1/shipment/fbo/slot/reserve`

Запись на склад: резервирование слота приёмки со способом упаковки (с возможностью сменить слот, склад и способ упаковки).

**Request body:** `ShipmentSlotReserveRequest`

**Response:** `ShipmentSlotReserveResponse`

```java
var request = ShipmentSlotReserveRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentSlotReserve(request);
```

## fboShipmentTimeslotList

`POST /v1/shipment/fbo/timeslot-list`

Получение доступных интервалов сдачи для одной или нескольких отгрузок.

**Request body:** `ShipmentFboTimeslotListRequest`

**Response:** `ShipmentFboTimeslotListResponse`

```java
var request = ShipmentFboTimeslotListRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentTimeslotList(request);
```

## fboShipmentUpdate

`POST /v1/shipment/fbo/update`

Обновление состава отгрузки.

**Request body:** `ShipmentFboUpdateRequest`

**Response:** `ShipmentFboUpdateResponse`

```java
var request = ShipmentFboUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.fbo().fboShipmentUpdate(request);
```
