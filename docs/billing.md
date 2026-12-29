# billing

## billingAccrualList

`POST /v1/billing/accrual/list`

Получение реестра начислений.

**Request body:** `AccrualListRequest`

**Response:** `AccrualListResponse`

```java
var request = AccrualListRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingAccrualList(request);
```

## billingAccrualTypes

`POST /v1/billing/accrual/types`

Получение справочника типов начислений.

**Request body:** `AccrualTypesRequest`

**Response:** `AccrualTypesResponse`

```java
var request = AccrualTypesRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingAccrualTypes(request);
```

## billingOrderGet

`POST /v1/billing/order/get`

Получение сведений о продаже.

**Request body:** `OrderGetRequest`

**Response:** `OrderGetResponse`

```java
var request = OrderGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingOrderGet(request);
```

## billingPeriodList

`POST /v1/billing/period/list`

Получение списка отчётных периодов.

**Request body:** `PeriodListRequest`

**Response:** `PeriodListResponse`

```java
var request = PeriodListRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingPeriodList(request);
```

## billingReportBalance

`POST /v1/billing/report/balance`

Получение отчёта о балансе за отчётный период.

**Request body:** `ReportBalanceRequest`

**Response:** `ReportBalanceResponse`

```java
var request = ReportBalanceRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingReportBalance(request);
```

## billingReportExportCreate

`POST /v1/billing/report/export/create`

Заказать формирование файлового отчёта о взаиморасчётах.

**Request body:** `ReportExportCreateRequest`

**Response:** `ReportExportCreateResponse`

```java
var request = ReportExportCreateRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingReportExportCreate(request);
```

## billingReportExportInfo

`POST /v1/billing/report/export/info`

Статус формирования файлового отчёта и ссылка на файл.

**Request body:** `ReportExportInfoRequest`

**Response:** `ReportExportInfoResponse`

```java
var request = ReportExportInfoRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingReportExportInfo(request);
```

## billingReportExportList

`POST /v1/billing/report/export/list`

Список ранее заказанных файловых отчётов.

**Request body:** `ReportExportListRequest`

**Response:** `ReportExportListResponse`

```java
var request = ReportExportListRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingReportExportList(request);
```

## billingReportGet

`POST /v1/billing/report/get`

Получение сведений об отчётном периоде.

**Request body:** `ReportGetRequest`

**Response:** `ReportGetResponse`

```java
var request = ReportGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingReportGet(request);
```

## billingReportOperationList

`POST /v1/billing/report/operation/list`

Получение операций, входящих в отчёт.

**Request body:** `ReportOperationListRequest`

**Response:** `ReportOperationListResponse`

```java
var request = ReportOperationListRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingReportOperationList(request);
```

## billingReportUpdate

`POST /v1/billing/report/update`

Обновление состояния отчёта.

**Request body:** `ReportUpdateRequest`

**Response:** `ReportUpdateResponse`

```java
var request = ReportUpdateRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingReportUpdate(request);
```

## billingReturnGet

`POST /v1/billing/return/get`

Получение сведений о возврате.

**Request body:** `ReturnGetRequest`

**Response:** `ReturnGetResponse`

```java
var request = ReturnGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.billing().billingReturnGet(request);
```
