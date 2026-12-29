# onboarding

## partnerCabinetCreate

`POST /v1/partner/cabinet/create`

Добавление дочерних кабинетов.

**Request body:** `PartnerCabinetCreateRequest`

**Response:** `PartnerCabinetCreateResponse`

```java
var request = PartnerCabinetCreateRequest.builder()
        // Set request fields here.
        .build();

var response = client.onboarding().partnerCabinetCreate(request);
```

## partnerCredentialsCreate

`POST /v1/partner/credentials/create`

Создание токена витрины.

**Request body:** `PartnerCredentialsGetRequest`

**Response:** `PartnerCredentialsGetResponse`

```java
var request = PartnerCredentialsGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.onboarding().partnerCredentialsCreate(request);
```

## partnerOfferGet

`POST /v1/partner/offer/get`

Получение текста оферт.

**Request body:** `PartnerOfferGetRequest`

**Response:** `PartnerOfferGetResponse`

```java
var request = PartnerOfferGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.onboarding().partnerOfferGet(request);
```

## partnerOnboardingCreate

`POST /v1/partner/onboarding/create`

Создание юрлица и первого кабинета.

**Request body:** `PartnerOnboardingCreateRequest`

**Response:** `PartnerOnboardingCreateResponse`

```java
var request = PartnerOnboardingCreateRequest.builder()
        // Set request fields here.
        .build();

var response = client.onboarding().partnerOnboardingCreate(request);
```

## partnerRequestStatusList

`POST /v1/partner/request/status/list`

Проверка статуса заявок на создание кабинета.

**Request body:** `PartnerRequestStatusListRequest`

**Response:** `PartnerRequestStatusListResponse`

```java
var request = PartnerRequestStatusListRequest.builder()
        // Set request fields here.
        .build();

var response = client.onboarding().partnerRequestStatusList(request);
```
