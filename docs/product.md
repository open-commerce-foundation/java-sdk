# product

## attributesCapabilities

`POST /v1/attributes/capabilities`

Возможности раздела Attributes

**Response:** `AttributesCapabilities`

```java
var response = client.product().attributesCapabilities();
```

## attributesList

`POST /v1/attributes/list`

Получить список всех доступных атрибутов

**Request body:** `AttributesListRequest`

**Response:** `AttributesListResponse`

```java
var request = AttributesListRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().attributesList(request);
```

## attributesPropose

`POST /v1/attributes/proposal/set`

Создать заявку на добавление/изменение атрибута (асинхронный, идемпотентный)

**Request body:** `AttributesProposeRequest`

**Response:** `AttributesProposeResponse`

```java
var request = AttributesProposeRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().attributesPropose(request);
```

## attributesProposalSetTemplateLink

`POST /v1/attributes/proposal/set-template-link`

Заявка на привязку общего атрибута к шаблонам категорий. Только для атрибутов, у которых source=showcase. (асинхронный, идемпотентный)

**Request body:** `AttributesProposalSetTemplateLinkRequest`

**Response:** `AttributesProposalSetTemplateLinkResponse`

```java
var request = AttributesProposalSetTemplateLinkRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().attributesProposalSetTemplateLink(request);
```

## attributesProposalSetTemplateLinkResults

`POST /v1/attributes/proposal/set-template-link/results`

Результаты обработки заявки на привязку общего атрибута к шаблонам категорий

**Request body:** `AttributesProposalSetTemplateLinkResultsRequest`

**Response:** `AttributesProposalSetTemplateLinkResultsResponse`

```java
var request = AttributesProposalSetTemplateLinkResultsRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().attributesProposalSetTemplateLinkResults(request);
```

## attributesProposalList

`POST /v1/attributes/proposal/set/list`

Получить список заявок на добавление/изменение атрибута

**Request body:** `AttributesProposalListRequest`

**Response:** `AttributesProposalListResponse`

```java
var request = AttributesProposalListRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().attributesProposalList(request);
```

## attributesProposalResults

`POST /v1/attributes/proposal/set/results`

Результаты обработки заявок на добавление/изменение атрибута

**Request body:** `AttributesProposalResultsRequest`

**Response:** `AttributesProposalResultsResponse`

```java
var request = AttributesProposalResultsRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().attributesProposalResults(request);
```

## attributesRevoke

`POST /v1/attributes/proposal/set/revoke`

Отозвать заявку на добавление/изменение атрибута

**Request body:** `AttributesRevokeRequest`

**Response:** `AttributesRevokeResponse`

```java
var request = AttributesRevokeRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().attributesRevoke(request);
```

## brandsCapabilities

`POST /v1/brands/capabilities`

Возможности раздела Brands

**Response:** `BrandsCapabilities`

```java
var response = client.product().brandsCapabilities();
```

## brandsAdd

`POST /v1/brands/proposal/add`

Создать заявку на добавление бренда (асинхронный, идемпотентный)

**Request body:** `BrandsAddRequest`

**Response:** `BrandsAddResponse`

```java
var request = BrandsAddRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().brandsAdd(request);
```

## brandsAddResults

`POST /v1/brands/proposal/add/results`

Результаты обработки заявок на добавление брендов

**Request body:** `BrandsAddResultsRequest`

**Response:** `BrandsAddResultsResponse`

```java
var request = BrandsAddResultsRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().brandsAddResults(request);
```

## brandsRevoke

`POST /v1/brands/proposal/add/revoke`

Отозвать заявку на добавление бренда

**Request body:** `BrandsRevokeRequest`

**Response:** `BrandsRevokeResponse`

```java
var request = BrandsRevokeRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().brandsRevoke(request);
```

## brandsSearch

`POST /v1/brands/search`

Поиск брендов

**Request body:** `BrandsSearchRequest`

**Response:** `BrandsSearchResponse`

```java
var request = BrandsSearchRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().brandsSearch(request);
```

## categoriesCapabilities

`POST /v1/categories/capabilities`

Возможности раздела Categories

**Response:** `CategoriesCapabilities`

```java
var response = client.product().categoriesCapabilities();
```

## categoriesTree

`POST /v1/categories/tree`

Получить дерево категорий

**Request body:** `CategoriesTreeRequest` (optional)

**Response:** `CategoriesTreeResponse`

```java
var response = client.product().categoriesTree();
```

```java
var request = CategoriesTreeRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().categoriesTree(request);
```

## dictionariesGet

`POST /v1/dictionaries/get`

Получить из справочника список возможных значений атрибута

**Request body:** `DictionariesGetRequest`

**Response:** `DictionariesGetResponse`

```java
var request = DictionariesGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().dictionariesGet(request);
```

## productCardBlockReasons

`POST /v1/product-cards/block-reasons`

Получить причины блокировки карточки товара(если product_card_status=BLOCKED)

**Request body:** `ProductCardBlockReasonsRequest`

**Response:** `ProductCardBlockReasonsResponse`

```java
var request = ProductCardBlockReasonsRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardBlockReasons(request);
```

## productCardsCapabilities

`POST /v1/product-cards/capabilities`

Возможности раздела ProductCards

**Response:** `ProductCardsCapabilities`

```java
var response = client.product().productCardsCapabilities();
```

## productCardPhysicalList

`POST /v1/product-cards/list`

Получить список карточек

**Request body:** `ProductCardPhysicalListProductCardsListRequest`

**Response:** `ProductCardPhysicalListProductCardsListResponse`

```java
var request = ProductCardPhysicalListProductCardsListRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardPhysicalList(request);
```

## productCardPhysicalDelete

`POST /v1/product-cards/proposal/delete`

Создать заявку на удаление карточек (асинхронный, идемпотентный, batch)

**Request body:** `ProductCardPhysicalDeleteProductCardDeleteRequest`

**Response:** `ProductCardPhysicalDeleteProductCardDeleteResponse`

```java
var request = ProductCardPhysicalDeleteProductCardDeleteRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardPhysicalDelete(request);
```

## productCardPhysicalDeleteResults

`POST /v1/product-cards/proposal/delete/results`

Результаты обработки заявок на удаление карточек. Обратите внимание, что в ответе необходимо развернуть каждую заявку(в заявке seller_sku_ids массив) до прямого seller_sku_id из seller_sku_ids.

**Request body:** `ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequest`

**Response:** `ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse`

```java
var request = ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardPhysicalDeleteResults(request);
```

## productCardPhysicalSet

`POST /v1/product-cards/proposal/set`

Создать заявку на добавление/изменение карточек товара (асинхронный, идемпотентный, batch)

**Request body:** `ProductCardPhysicalSetRequest`

**Response:** `ProductCardPhysicalSetProductCardSetResponse`

```java
var request = ProductCardPhysicalSetRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardPhysicalSet(request);
```

## productCardPhysicalProposalSetList

`POST /v1/product-cards/proposal/set/list`

Получить список заявок на добавление/изменение карточек товара

**Request body:** `ProductCardPhysicalProposalSetListRequest`

**Response:** `ProductCardPhysicalProposalSetListResponse`

```java
var request = ProductCardPhysicalProposalSetListRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardPhysicalProposalSetList(request);
```

## productCardPhysicalSetResults

`POST /v1/product-cards/proposal/set/results`

Получить результат асинхронной обработки заявки на добавление/изменение карточек товара

**Request body:** `ProductCardPhysicalSetResultsProductCardSetResultsRequest`

**Response:** `ProductCardPhysicalSetResultsProductCardSetResultsResponse`

```java
var request = ProductCardPhysicalSetResultsProductCardSetResultsRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardPhysicalSetResults(request);
```

## productCardSaleChangeLog

`POST /v1/product-cards/sale/changelog`

Получить историю изменений поля on_sale(влияет на product_card_status=ARCHIVED и ACTIVE) у карточки товара

**Request body:** `ProductCardSaleChangeLogRequest`

**Response:** `ProductCardSaleChangeLogResponse`

```java
var request = ProductCardSaleChangeLogRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardSaleChangeLog(request);
```

## productCardSaleManage

`POST /v1/product-cards/sale/manage`

Создать заявку на управление продажей карточек (выставить/убрать) (асинхронный, идемпотентный, batch)

**Request body:** `ProductCardSaleManageProductCardSaleRequest`

**Response:** `ProductCardSaleManageProductCardSaleResponse`

```java
var request = ProductCardSaleManageProductCardSaleRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardSaleManage(request);
```

## productCardSaleManageResults

`POST /v1/product-cards/sale/manage/results`

Результаты обработки заявок. Обратите внимание, что в ответе необходимо развернуть каждую заявку(в заявке items массив) до прямого seller_sku_id из items.

**Request body:** `ProductCardSaleManageResultsRequest`

**Response:** `ProductCardSaleManageResultsResponse`

```java
var request = ProductCardSaleManageResultsRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardSaleManageResults(request);
```

## productCardUnionDelete

`POST /v1/product-cards/union/delete`

Создать заявку на удаление объединения (SPU) (асинхронный, идемпотентный)

**Request body:** `ProductCardUnionDeleteRequest`

**Response:** `ProductCardUnionDeleteResponse`

```java
var request = ProductCardUnionDeleteRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardUnionDelete(request);
```

## productCardUnionDeleteResults

`POST /v1/product-cards/union/delete/results`

Результат обработки union delete

**Request body:** `ProductCardUnionDeleteResultsProductCardUnionResultsRequest`

**Response:** `ProductCardUnionDeleteResultsProductCardUnionResultsResponse`

```java
var request = ProductCardUnionDeleteResultsProductCardUnionResultsRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardUnionDeleteResults(request);
```

## productCardUnionList

`POST /v1/product-cards/union/list`

Получить список объединений (SPU)

**Request body:** `ProductCardUnionListRequest`

**Response:** `ProductCardUnionListResponse`

```java
var request = ProductCardUnionListRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardUnionList(request);
```

## productCardUnionSet

`POST /v1/product-cards/union/set`

Создать заявку на добавление/обновление объединения товаров (SPU) (асинхронный, идемпотентный)

**Request body:** `ProductCardUnionSetRequest`

**Response:** `ProductCardUnionSetResponse`

```java
var request = ProductCardUnionSetRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardUnionSet(request);
```

## productCardUnionSetResults

`POST /v1/product-cards/union/set/results`

Результат обработки union set

**Request body:** `ProductCardUnionSetResultsProductCardUnionResultsRequest`

**Response:** `ProductCardUnionSetResultsProductCardUnionResultsResponse`

```java
var request = ProductCardUnionSetResultsProductCardUnionResultsRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().productCardUnionSetResults(request);
```

## templatesCapabilities

`POST /v1/templates/capabilities`

Возможности раздела Templates

**Response:** `TemplatesCapabilities`

```java
var response = client.product().templatesCapabilities();
```

## templatesGet

`POST /v1/templates/get`

Получить шаблон(ы) по категории (или списку категорий)

**Request body:** `TemplatesGetRequest`

**Response:** `TemplatesGetResponse`

```java
var request = TemplatesGetRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().templatesGet(request);
```

## unitsCapabilities

`POST /v1/units/capabilities`

Возможности раздела Units

**Response:** `UnitsCapabilities`

```java
var response = client.product().unitsCapabilities();
```

## unitsList

`POST /v1/units/list`

Получить список единиц измерения

**Request body:** `UnitsListRequest`

**Response:** `UnitsListResponse`

```java
var request = UnitsListRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().unitsList(request);
```

## unitsPropose

`POST /v1/units/proposal/add`

Создать заявку на добавление новой единицы измерения (асинхронный, идемпотентный)

**Request body:** `UnitsProposeRequest`

**Response:** `UnitsProposeResponse`

```java
var request = UnitsProposeRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().unitsPropose(request);
```

## unitsProposalResults

`POST /v1/units/proposal/add/results`

Результаты обработки proposals на единицы измерения

**Request body:** `UnitsProposalResultsRequest`

**Response:** `UnitsProposalResultsResponse`

```java
var request = UnitsProposalResultsRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().unitsProposalResults(request);
```

## unitsRevoke

`POST /v1/units/proposal/add/revoke`

Отозвать заявку на единицу измерения

**Request body:** `UnitsRevokeRequest`

**Response:** `UnitsRevokeResponse`

```java
var request = UnitsRevokeRequest.builder()
        // Set request fields here.
        .build();

var response = client.product().unitsRevoke(request);
```
