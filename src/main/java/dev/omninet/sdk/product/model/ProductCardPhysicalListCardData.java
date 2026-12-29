package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListCardData {

    @JsonProperty("showcase_sku_id")
    private final String showcaseSkuId;
    @JsonProperty("seller_sku_id")
    private final String sellerSkuId;
    @JsonProperty("product_card_status")
    private final ProductCardPhysicalListCardStatus productCardStatus;
    @JsonProperty("category_id")
    private final String categoryId;
    @JsonProperty("brand_id")
    private final String brandId;
    @JsonProperty("kind")
    private final ProductCardPhysicalListItemKind kind;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("slug")
    private final String slug;
    @JsonProperty("description")
    private final String description;
    @JsonProperty("tags")
    private final List<String> tags;
    @JsonProperty("media")
    private final List<ProductCardPhysicalListMediaInput> media;
    @JsonProperty("attributes")
    private final List<ProductCardPhysicalListFilledAttributeInput> attributes;
    @JsonProperty("ru")
    private final ProductCardPhysicalListRuSection ru;
    @JsonProperty("wh")
    private final ProductCardPhysicalListWhSection wh;
    @JsonProperty("dimensions")
    private final ProductCardPhysicalListDimensionsSection dimensions;
    @JsonProperty("locales")
    private final List<ProductCardPhysicalListLocalizedCardInput> locales;
    @JsonProperty("model")
    private final String model;
    @JsonProperty("vendor_code")
    private final String vendorCode;
    @JsonProperty("warranty")
    private final ProductCardPhysicalListWarrantyPeriod warranty;
    @JsonProperty("is_adult")
    private final Boolean isAdult;
    @JsonProperty("legal_documents")
    private final List<ProductCardPhysicalListLegalDocument> legalDocuments;
    @JsonProperty("manuals")
    private final List<ProductCardPhysicalListManual> manuals;
    @JsonProperty("sample")
    private final ProductCardPhysicalListSampleInput sample;
    @JsonProperty("on_sale")
    private final Boolean onSale;
    @JsonProperty("is_deleted")
    private final Boolean isDeleted;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListCardData(@JsonProperty("showcase_sku_id") String showcaseSkuId,
            @JsonProperty("seller_sku_id") String sellerSkuId,
            @JsonProperty("product_card_status") ProductCardPhysicalListCardStatus productCardStatus,
            @JsonProperty("category_id") String categoryId,
            @JsonProperty("brand_id") String brandId,
            @JsonProperty("kind") ProductCardPhysicalListItemKind kind,
            @JsonProperty("name") String name,
            @JsonProperty("slug") String slug,
            @JsonProperty("description") String description,
            @JsonProperty("tags") List<String> tags,
            @JsonProperty("media") List<ProductCardPhysicalListMediaInput> media,
            @JsonProperty("attributes") List<ProductCardPhysicalListFilledAttributeInput> attributes,
            @JsonProperty("ru") ProductCardPhysicalListRuSection ru,
            @JsonProperty("wh") ProductCardPhysicalListWhSection wh,
            @JsonProperty("dimensions") ProductCardPhysicalListDimensionsSection dimensions,
            @JsonProperty("locales") List<ProductCardPhysicalListLocalizedCardInput> locales,
            @JsonProperty("model") String model,
            @JsonProperty("vendor_code") String vendorCode,
            @JsonProperty("warranty") ProductCardPhysicalListWarrantyPeriod warranty,
            @JsonProperty("is_adult") Boolean isAdult,
            @JsonProperty("legal_documents") List<ProductCardPhysicalListLegalDocument> legalDocuments,
            @JsonProperty("manuals") List<ProductCardPhysicalListManual> manuals,
            @JsonProperty("sample") ProductCardPhysicalListSampleInput sample,
            @JsonProperty("on_sale") Boolean onSale,
            @JsonProperty("is_deleted") Boolean isDeleted,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt) {
        this.showcaseSkuId = showcaseSkuId;
        this.sellerSkuId = sellerSkuId;
        this.productCardStatus = productCardStatus;
        this.categoryId = categoryId;
        this.brandId = brandId;
        this.kind = kind;
        this.name = name;
        this.slug = slug;
        this.description = description;
        this.tags = tags;
        this.media = media;
        this.attributes = attributes;
        this.ru = ru;
        this.wh = wh;
        this.dimensions = dimensions;
        this.locales = locales;
        this.model = model;
        this.vendorCode = vendorCode;
        this.warranty = warranty;
        this.isAdult = isAdult;
        this.legalDocuments = legalDocuments;
        this.manuals = manuals;
        this.sample = sample;
        this.onSale = onSale;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String showcaseSkuId() {
        return this.showcaseSkuId;
    }

    public String sellerSkuId() {
        return this.sellerSkuId;
    }

    public ProductCardPhysicalListCardStatus productCardStatus() {
        return this.productCardStatus;
    }

    public String categoryId() {
        return this.categoryId;
    }

    public String brandId() {
        return this.brandId;
    }

    public ProductCardPhysicalListItemKind kind() {
        return this.kind;
    }

    public String name() {
        return this.name;
    }

    public String slug() {
        return this.slug;
    }

    public String description() {
        return this.description;
    }

    public List<String> tags() {
        return this.tags;
    }

    public List<ProductCardPhysicalListMediaInput> media() {
        return this.media;
    }

    public List<ProductCardPhysicalListFilledAttributeInput> attributes() {
        return this.attributes;
    }

    public ProductCardPhysicalListRuSection ru() {
        return this.ru;
    }

    public ProductCardPhysicalListWhSection wh() {
        return this.wh;
    }

    public ProductCardPhysicalListDimensionsSection dimensions() {
        return this.dimensions;
    }

    public List<ProductCardPhysicalListLocalizedCardInput> locales() {
        return this.locales;
    }

    public String model() {
        return this.model;
    }

    public String vendorCode() {
        return this.vendorCode;
    }

    public ProductCardPhysicalListWarrantyPeriod warranty() {
        return this.warranty;
    }

    public Boolean isAdult() {
        return this.isAdult;
    }

    public List<ProductCardPhysicalListLegalDocument> legalDocuments() {
        return this.legalDocuments;
    }

    public List<ProductCardPhysicalListManual> manuals() {
        return this.manuals;
    }

    public ProductCardPhysicalListSampleInput sample() {
        return this.sample;
    }

    public Boolean onSale() {
        return this.onSale;
    }

    public Boolean isDeleted() {
        return this.isDeleted;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListCardData)) {
            return false;
        }
        ProductCardPhysicalListCardData other = (ProductCardPhysicalListCardData) obj;
        return java.util.Objects.equals(this.showcaseSkuId, other.showcaseSkuId)
                && java.util.Objects.equals(this.sellerSkuId, other.sellerSkuId)
                && java.util.Objects.equals(this.productCardStatus, other.productCardStatus)
                && java.util.Objects.equals(this.categoryId, other.categoryId)
                && java.util.Objects.equals(this.brandId, other.brandId)
                && java.util.Objects.equals(this.kind, other.kind)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.slug, other.slug)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.tags, other.tags)
                && java.util.Objects.equals(this.media, other.media)
                && java.util.Objects.equals(this.attributes, other.attributes)
                && java.util.Objects.equals(this.ru, other.ru)
                && java.util.Objects.equals(this.wh, other.wh)
                && java.util.Objects.equals(this.dimensions, other.dimensions)
                && java.util.Objects.equals(this.locales, other.locales)
                && java.util.Objects.equals(this.model, other.model)
                && java.util.Objects.equals(this.vendorCode, other.vendorCode)
                && java.util.Objects.equals(this.warranty, other.warranty)
                && java.util.Objects.equals(this.isAdult, other.isAdult)
                && java.util.Objects.equals(this.legalDocuments, other.legalDocuments)
                && java.util.Objects.equals(this.manuals, other.manuals)
                && java.util.Objects.equals(this.sample, other.sample)
                && java.util.Objects.equals(this.onSale, other.onSale)
                && java.util.Objects.equals(this.isDeleted, other.isDeleted)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.showcaseSkuId, this.sellerSkuId, this.productCardStatus,
                this.categoryId, this.brandId, this.kind, this.name, this.slug, this.description, this.tags,
                this.media, this.attributes, this.ru, this.wh, this.dimensions, this.locales, this.model,
                this.vendorCode, this.warranty, this.isAdult, this.legalDocuments, this.manuals, this.sample,
                this.onSale, this.isDeleted, this.createdAt, this.updatedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListCardData[")
                .append("showcaseSkuId=").append(this.showcaseSkuId)
                .append(", sellerSkuId=").append(this.sellerSkuId)
                .append(", productCardStatus=").append(this.productCardStatus)
                .append(", categoryId=").append(this.categoryId)
                .append(", brandId=").append(this.brandId)
                .append(", kind=").append(this.kind)
                .append(", name=").append(this.name)
                .append(", slug=").append(this.slug)
                .append(", description=").append(this.description)
                .append(", tags=").append(this.tags)
                .append(", media=").append(this.media)
                .append(", attributes=").append(this.attributes)
                .append(", ru=").append(this.ru)
                .append(", wh=").append(this.wh)
                .append(", dimensions=").append(this.dimensions)
                .append(", locales=").append(this.locales)
                .append(", model=").append(this.model)
                .append(", vendorCode=").append(this.vendorCode)
                .append(", warranty=").append(this.warranty)
                .append(", isAdult=").append(this.isAdult)
                .append(", legalDocuments=").append(this.legalDocuments)
                .append(", manuals=").append(this.manuals)
                .append(", sample=").append(this.sample)
                .append(", onSale=").append(this.onSale)
                .append(", isDeleted=").append(this.isDeleted)
                .append(", createdAt=").append(this.createdAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(']').toString();
    }

    public void validate() {
        if (showcaseSkuId == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListCardData.showcaseSkuId is required");
        }

        if (sellerSkuId == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListCardData.sellerSkuId is required");
        }

        if (productCardStatus == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalListCardData.productCardStatus is required");
        }

        if (categoryId == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListCardData.categoryId is required");
        }

        if (brandId == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListCardData.brandId is required");
        }

        if (kind == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListCardData.kind is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListCardData.name is required");
        }

        if (media != null) {
            for (var item2 : media) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (attributes != null) {
            for (var item2 : attributes) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (ru != null) {
            ru.validate();
        }

        if (wh != null) {
            wh.validate();
        }

        if (dimensions != null) {
            dimensions.validate();
        }

        if (locales != null) {
            for (var item2 : locales) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (warranty != null) {
            warranty.validate();
        }

        if (legalDocuments != null) {
            for (var item2 : legalDocuments) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (manuals != null) {
            for (var item2 : manuals) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (sample != null) {
            sample.validate();
        }

        if (onSale == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListCardData.onSale is required");
        }

        if (isDeleted == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListCardData.isDeleted is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListCardData.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String showcaseSkuId;
        private String sellerSkuId;
        private ProductCardPhysicalListCardStatus productCardStatus;
        private String categoryId;
        private String brandId;
        private ProductCardPhysicalListItemKind kind;
        private String name;
        private String slug;
        private String description;
        private List<String> tags;
        private List<ProductCardPhysicalListMediaInput> media;
        private List<ProductCardPhysicalListFilledAttributeInput> attributes;
        private ProductCardPhysicalListRuSection ru;
        private ProductCardPhysicalListWhSection wh;
        private ProductCardPhysicalListDimensionsSection dimensions;
        private List<ProductCardPhysicalListLocalizedCardInput> locales;
        private String model;
        private String vendorCode;
        private ProductCardPhysicalListWarrantyPeriod warranty;
        private Boolean isAdult;
        private List<ProductCardPhysicalListLegalDocument> legalDocuments;
        private List<ProductCardPhysicalListManual> manuals;
        private ProductCardPhysicalListSampleInput sample;
        private Boolean onSale;
        private Boolean isDeleted;
        private OffsetDateTime createdAt;
        private OffsetDateTime updatedAt;

        public Builder showcaseSkuId(String value) {
            this.showcaseSkuId = value;
            return this;
        }

        public Builder sellerSkuId(String value) {
            this.sellerSkuId = value;
            return this;
        }

        public Builder productCardStatus(ProductCardPhysicalListCardStatus value) {
            this.productCardStatus = value;
            return this;
        }

        public Builder categoryId(String value) {
            this.categoryId = value;
            return this;
        }

        public Builder brandId(String value) {
            this.brandId = value;
            return this;
        }

        public Builder kind(ProductCardPhysicalListItemKind value) {
            this.kind = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder slug(String value) {
            this.slug = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public Builder tags(List<String> value) {
            this.tags = value;
            return this;
        }

        public Builder media(List<ProductCardPhysicalListMediaInput> value) {
            this.media = value;
            return this;
        }

        public Builder attributes(List<ProductCardPhysicalListFilledAttributeInput> value) {
            this.attributes = value;
            return this;
        }

        public Builder ru(ProductCardPhysicalListRuSection value) {
            this.ru = value;
            return this;
        }

        public Builder wh(ProductCardPhysicalListWhSection value) {
            this.wh = value;
            return this;
        }

        public Builder dimensions(ProductCardPhysicalListDimensionsSection value) {
            this.dimensions = value;
            return this;
        }

        public Builder locales(List<ProductCardPhysicalListLocalizedCardInput> value) {
            this.locales = value;
            return this;
        }

        public Builder model(String value) {
            this.model = value;
            return this;
        }

        public Builder vendorCode(String value) {
            this.vendorCode = value;
            return this;
        }

        public Builder warranty(ProductCardPhysicalListWarrantyPeriod value) {
            this.warranty = value;
            return this;
        }

        public Builder isAdult(Boolean value) {
            this.isAdult = value;
            return this;
        }

        public Builder legalDocuments(List<ProductCardPhysicalListLegalDocument> value) {
            this.legalDocuments = value;
            return this;
        }

        public Builder manuals(List<ProductCardPhysicalListManual> value) {
            this.manuals = value;
            return this;
        }

        public Builder sample(ProductCardPhysicalListSampleInput value) {
            this.sample = value;
            return this;
        }

        public Builder onSale(Boolean value) {
            this.onSale = value;
            return this;
        }

        public Builder isDeleted(Boolean value) {
            this.isDeleted = value;
            return this;
        }

        public Builder createdAt(OffsetDateTime value) {
            this.createdAt = value;
            return this;
        }

        public Builder updatedAt(OffsetDateTime value) {
            this.updatedAt = value;
            return this;
        }

        public ProductCardPhysicalListCardData build() {
            return new ProductCardPhysicalListCardData(showcaseSkuId, sellerSkuId, productCardStatus,
                    categoryId, brandId, kind, name, slug, description, tags, media, attributes, ru, wh,
                    dimensions, locales, model, vendorCode, warranty, isAdult, legalDocuments, manuals,
                    sample, onSale, isDeleted, createdAt, updatedAt);
        }
    }
}
