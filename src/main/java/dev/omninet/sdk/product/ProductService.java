package dev.omninet.sdk.product;

import dev.omninet.sdk.OmninetClient;
import dev.omninet.sdk.product.model.*;

public final class ProductService {

    private final OmninetClient client;

    public ProductService(OmninetClient client) {
        this.client = client;
    }

    public AttributesCapabilities attributesCapabilities() {
        return client.post("/v1/attributes/capabilities", null, AttributesCapabilities.class);
    }

    public AttributesListResponse attributesList(AttributesListRequest request) {
        request.validate();
        return client.post("/v1/attributes/list", request, AttributesListResponse.class);
    }

    public AttributesProposeResponse attributesPropose(AttributesProposeRequest request) {
        request.validate();
        return client.post("/v1/attributes/proposal/set", request, AttributesProposeResponse.class);
    }

    public AttributesProposalListResponse attributesProposalList(AttributesProposalListRequest request) {
        request.validate();
        return client.post("/v1/attributes/proposal/set/list", request, AttributesProposalListResponse.class);
    }

    public AttributesProposalResultsResponse attributesProposalResults(
            AttributesProposalResultsRequest request) {
        request.validate();
        return client.post("/v1/attributes/proposal/set/results", request,
                AttributesProposalResultsResponse.class);
    }

    public AttributesRevokeResponse attributesRevoke(AttributesRevokeRequest request) {
        request.validate();
        return client.post("/v1/attributes/proposal/set/revoke", request, AttributesRevokeResponse.class);
    }

    public AttributesProposalSetTemplateLinkResponse attributesProposalSetTemplateLink(
            AttributesProposalSetTemplateLinkRequest request) {
        request.validate();
        return client.post("/v1/attributes/proposal/set-template-link", request,
                AttributesProposalSetTemplateLinkResponse.class);
    }

    public AttributesProposalSetTemplateLinkResultsResponse attributesProposalSetTemplateLinkResults(
            AttributesProposalSetTemplateLinkResultsRequest request) {
        request.validate();
        return client.post("/v1/attributes/proposal/set-template-link/results", request,
                AttributesProposalSetTemplateLinkResultsResponse.class);
    }

    public DictionariesGetResponse dictionariesGet(DictionariesGetRequest request) {
        request.validate();
        return client.post("/v1/dictionaries/get", request, DictionariesGetResponse.class);
    }

    public BrandsCapabilities brandsCapabilities() {
        return client.post("/v1/brands/capabilities", null, BrandsCapabilities.class);
    }

    public BrandsSearchResponse brandsSearch(BrandsSearchRequest request) {
        request.validate();
        return client.post("/v1/brands/search", request, BrandsSearchResponse.class);
    }

    public BrandsAddResponse brandsAdd(BrandsAddRequest request) {
        request.validate();
        return client.post("/v1/brands/proposal/add", request, BrandsAddResponse.class);
    }

    public BrandsAddResultsResponse brandsAddResults(BrandsAddResultsRequest request) {
        request.validate();
        return client.post("/v1/brands/proposal/add/results", request, BrandsAddResultsResponse.class);
    }

    public BrandsRevokeResponse brandsRevoke(BrandsRevokeRequest request) {
        request.validate();
        return client.post("/v1/brands/proposal/add/revoke", request, BrandsRevokeResponse.class);
    }

    public CategoriesCapabilities categoriesCapabilities() {
        return client.post("/v1/categories/capabilities", null, CategoriesCapabilities.class);
    }

    public CategoriesTreeResponse categoriesTree(CategoriesTreeRequest request) {
        request.validate();
        return client.post("/v1/categories/tree", request, CategoriesTreeResponse.class);
    }

    public CategoriesTreeResponse categoriesTree() {
        return client.post("/v1/categories/tree", null, CategoriesTreeResponse.class);
    }

    public ProductCardsCapabilities productCardsCapabilities() {
        return client.post("/v1/product-cards/capabilities", null, ProductCardsCapabilities.class);
    }

    public ProductCardPhysicalListProductCardsListResponse productCardPhysicalList(
            ProductCardPhysicalListProductCardsListRequest request) {
        request.validate();
        return client.post("/v1/product-cards/list", request,
                ProductCardPhysicalListProductCardsListResponse.class);
    }

    public ProductCardPhysicalSetProductCardSetResponse productCardPhysicalSet(
            ProductCardPhysicalSetRequest request) {
        request.validate();
        return client.post("/v1/product-cards/proposal/set", request,
                ProductCardPhysicalSetProductCardSetResponse.class);
    }

    public ProductCardPhysicalSetResultsProductCardSetResultsResponse productCardPhysicalSetResults(
            ProductCardPhysicalSetResultsProductCardSetResultsRequest request) {
        request.validate();
        return client.post("/v1/product-cards/proposal/set/results", request,
                ProductCardPhysicalSetResultsProductCardSetResultsResponse.class);
    }

    public ProductCardPhysicalProposalSetListResponse productCardPhysicalProposalSetList(
            ProductCardPhysicalProposalSetListRequest request) {
        request.validate();
        return client.post("/v1/product-cards/proposal/set/list", request,
                ProductCardPhysicalProposalSetListResponse.class);
    }

    public ProductCardPhysicalDeleteProductCardDeleteResponse productCardPhysicalDelete(
            ProductCardPhysicalDeleteProductCardDeleteRequest request) {
        request.validate();
        return client.post("/v1/product-cards/proposal/delete", request,
                ProductCardPhysicalDeleteProductCardDeleteResponse.class);
    }

    public ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse productCardPhysicalDeleteResults(
            ProductCardPhysicalDeleteResultsProductCardDeleteResultsRequest request) {
        request.validate();
        return client.post("/v1/product-cards/proposal/delete/results", request,
                ProductCardPhysicalDeleteResultsProductCardDeleteResultsResponse.class);
    }

    public ProductCardSaleManageProductCardSaleResponse productCardSaleManage(
            ProductCardSaleManageProductCardSaleRequest request) {
        request.validate();
        return client.post("/v1/product-cards/sale/manage", request,
                ProductCardSaleManageProductCardSaleResponse.class);
    }

    public ProductCardSaleManageResultsResponse productCardSaleManageResults(
            ProductCardSaleManageResultsRequest request) {
        request.validate();
        return client.post("/v1/product-cards/sale/manage/results", request,
                ProductCardSaleManageResultsResponse.class);
    }

    public ProductCardSaleChangeLogResponse productCardSaleChangeLog(
            ProductCardSaleChangeLogRequest request) {
        request.validate();
        return client.post("/v1/product-cards/sale/changelog", request,
                ProductCardSaleChangeLogResponse.class);
    }

    public ProductCardBlockReasonsResponse productCardBlockReasons(ProductCardBlockReasonsRequest request) {
        request.validate();
        return client.post("/v1/product-cards/block-reasons", request, ProductCardBlockReasonsResponse.class);
    }

    public ProductCardUnionListResponse productCardUnionList(ProductCardUnionListRequest request) {
        request.validate();
        return client.post("/v1/product-cards/union/list", request, ProductCardUnionListResponse.class);
    }

    public ProductCardUnionSetResponse productCardUnionSet(ProductCardUnionSetRequest request) {
        request.validate();
        return client.post("/v1/product-cards/union/set", request, ProductCardUnionSetResponse.class);
    }

    public ProductCardUnionSetResultsProductCardUnionResultsResponse productCardUnionSetResults(
            ProductCardUnionSetResultsProductCardUnionResultsRequest request) {
        request.validate();
        return client.post("/v1/product-cards/union/set/results", request,
                ProductCardUnionSetResultsProductCardUnionResultsResponse.class);
    }

    public ProductCardUnionDeleteResponse productCardUnionDelete(ProductCardUnionDeleteRequest request) {
        request.validate();
        return client.post("/v1/product-cards/union/delete", request, ProductCardUnionDeleteResponse.class);
    }

    public ProductCardUnionDeleteResultsProductCardUnionResultsResponse productCardUnionDeleteResults(
            ProductCardUnionDeleteResultsProductCardUnionResultsRequest request) {
        request.validate();
        return client.post("/v1/product-cards/union/delete/results", request,
                ProductCardUnionDeleteResultsProductCardUnionResultsResponse.class);
    }

    public TemplatesCapabilities templatesCapabilities() {
        return client.post("/v1/templates/capabilities", null, TemplatesCapabilities.class);
    }

    public TemplatesGetResponse templatesGet(TemplatesGetRequest request) {
        request.validate();
        return client.post("/v1/templates/get", request, TemplatesGetResponse.class);
    }

    public UnitsCapabilities unitsCapabilities() {
        return client.post("/v1/units/capabilities", null, UnitsCapabilities.class);
    }

    public UnitsListResponse unitsList(UnitsListRequest request) {
        request.validate();
        return client.post("/v1/units/list", request, UnitsListResponse.class);
    }

    public UnitsProposeResponse unitsPropose(UnitsProposeRequest request) {
        request.validate();
        return client.post("/v1/units/proposal/add", request, UnitsProposeResponse.class);
    }

    public UnitsProposalResultsResponse unitsProposalResults(UnitsProposalResultsRequest request) {
        request.validate();
        return client.post("/v1/units/proposal/add/results", request, UnitsProposalResultsResponse.class);
    }

    public UnitsRevokeResponse unitsRevoke(UnitsRevokeRequest request) {
        request.validate();
        return client.post("/v1/units/proposal/add/revoke", request, UnitsRevokeResponse.class);
    }

}
