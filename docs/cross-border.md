# cross-border

## crossBorderCustomsCalculate

`POST /v1/cross-border/customs/calculate`

Рассчитать таможенные платежи.

**Request body:** `CrossBorderCustomsCalculateRequest`

**Response:** `CrossBorderCustomsCalculateResponse`

```java
var request = CrossBorderCustomsCalculateRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderCustomsCalculate(request);
```

## crossBorderOrderCancel

`POST /v1/cross-border/order/cancel`

Запросить отмену заказа в КБ.

**Request body:** `CrossBorderOrderCancelRequest`

**Response:** `CrossBorderOrderCancelResponse`

```java
var request = CrossBorderOrderCancelRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderOrderCancel(request);
```

## crossBorderOrderCreate

`POST /v1/cross-border/order/create`

Создать заказ у брокера.

**Request body:** `CrossBorderOrderCreateRequest`

**Response:** `CrossBorderOrderMutationResponse`

```java
var request = CrossBorderOrderCreateRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderOrderCreate(request);
```

## crossBorderOrderLabelsGet

`POST /v1/cross-border/order/labels/get`

Получить этикетки заказов.

**Request body:** `CrossBorderLabelsGetRequest`

**Response:** `CrossBorderLabelsGetResponse`

```java
var request = CrossBorderLabelsGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderOrderLabelsGet(request);
```

## crossBorderOrderTrackingGet

`POST /v1/cross-border/order/tracking/get`

Получить международный трекинг заказа.

**Request body:** `CrossBorderTrackingGetRequest`

**Response:** `CrossBorderTrackingGetResponse`

```java
var request = CrossBorderTrackingGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderOrderTrackingGet(request);
```

## crossBorderOrderUpdate

`POST /v1/cross-border/order/update`

Обновить заказ в КБ.

**Request body:** `CrossBorderOrderUpdateRequest`

**Response:** `CrossBorderOrderMutationResponse`

```java
var request = CrossBorderOrderUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderOrderUpdate(request);
```

## crossBorderPersonalDataCheckStatusGet

`POST /v1/cross-border/personal-data/checkstatus/get`

Получить статус проверки персональных данных.

**Request body:** `CrossBorderPersonalDataCheckStatusRequest`

**Response:** `CrossBorderPersonalDataCheckStatusResponse`

```java
var request = CrossBorderPersonalDataCheckStatusRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderPersonalDataCheckStatusGet(request);
```

## crossBorderProductPriceCalculate

`POST /v1/cross-border/product/price/calculate`

Рассчитать цены товаров в целевой валюте.

**Request body:** `CrossBorderPriceCalculateRequest`

**Response:** `CrossBorderPriceCalculateResponse`

```java
var request = CrossBorderPriceCalculateRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderProductPriceCalculate(request);
```

## crossBorderReportExportCreate

`POST /v1/cross-border/report/export/create`

Создать задание ACCOUNT_REPORT.

**Request body:** `CrossBorderReportExportCreateRequest`

**Response:** `CrossBorderReportExportCreateResponse`

```java
var request = CrossBorderReportExportCreateRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderReportExportCreate(request);
```

## crossBorderReportExportInfo

`POST /v1/cross-border/report/export/info`

Получить состояние задания и файл отчёта.

**Request body:** `CrossBorderReportExportInfoRequest`

**Response:** `CrossBorderReportExportInfoResponse`

```java
var request = CrossBorderReportExportInfoRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderReportExportInfo(request);
```

## crossBorderMerchantInfoGet

`POST /v1/merchant/info/get`

Получить информацию о мерчантах.

**Request body:** `CrossBorderMerchantInfoGetRequest`

**Response:** `CrossBorderMerchantInfoGetResponse`

```java
var request = CrossBorderMerchantInfoGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderMerchantInfoGet(request);
```

## crossBorderProductPriceInfoByDate

`POST /v1/product/price/info/by-date`

Получить цены товаров на дату.

**Request body:** `CrossBorderPriceByDateRequest`

**Response:** `CrossBorderPriceByDateResponse`

```java
var request = CrossBorderPriceByDateRequest.builder()
        // Set request fields here.
        .build();

var response = client.crossBorder().crossBorderProductPriceInfoByDate(request);
```
