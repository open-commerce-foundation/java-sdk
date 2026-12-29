package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetProductCardItem {

    @JsonProperty("seller_sku_id")
    private final String sellerSkuId;
    @JsonProperty("category_id")
    private final String categoryId;
    @JsonProperty("brand_id")
    private final String brandId;
    @JsonProperty("brand_name")
    private final String brandName;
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
    private final List<ProductCardPhysicalSetMediaInput> media;
    @JsonProperty("attributes")
    private final List<ProductCardPhysicalSetFilledAttributeInput> attributes;
    @JsonProperty("ru")
    private final ProductCardPhysicalSetRuSection ru;
    @JsonProperty("wh")
    private final ProductCardPhysicalSetWhSection wh;
    @JsonProperty("dimensions")
    private final ProductCardPhysicalSetDimensionsSection dimensions;
    @JsonProperty("locales")
    private final List<ProductCardPhysicalSetLocalizedCardInput> locales;
    @JsonProperty("model")
    private final String model;
    @JsonProperty("vendor_code")
    private final String vendorCode;
    @JsonProperty("warranty")
    private final ProductCardPhysicalSetWarrantyPeriod warranty;
    @JsonProperty("is_adult")
    private final Boolean isAdult;
    @JsonProperty("legal_documents")
    private final List<ProductCardPhysicalSetLegalDocument> legalDocuments;
    @JsonProperty("manuals")
    private final List<ProductCardPhysicalSetManual> manuals;
    @JsonProperty("sample")
    private final ProductCardPhysicalSetSampleInput sample;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetProductCardItem(@JsonProperty("seller_sku_id") String sellerSkuId,
            @JsonProperty("category_id") String categoryId,
            @JsonProperty("brand_id") String brandId,
            @JsonProperty("brand_name") String brandName,
            @JsonProperty("kind") ProductCardPhysicalListItemKind kind,
            @JsonProperty("name") String name,
            @JsonProperty("slug") String slug,
            @JsonProperty("description") String description,
            @JsonProperty("tags") List<String> tags,
            @JsonProperty("media") List<ProductCardPhysicalSetMediaInput> media,
            @JsonProperty("attributes") List<ProductCardPhysicalSetFilledAttributeInput> attributes,
            @JsonProperty("ru") ProductCardPhysicalSetRuSection ru,
            @JsonProperty("wh") ProductCardPhysicalSetWhSection wh,
            @JsonProperty("dimensions") ProductCardPhysicalSetDimensionsSection dimensions,
            @JsonProperty("locales") List<ProductCardPhysicalSetLocalizedCardInput> locales,
            @JsonProperty("model") String model,
            @JsonProperty("vendor_code") String vendorCode,
            @JsonProperty("warranty") ProductCardPhysicalSetWarrantyPeriod warranty,
            @JsonProperty("is_adult") Boolean isAdult,
            @JsonProperty("legal_documents") List<ProductCardPhysicalSetLegalDocument> legalDocuments,
            @JsonProperty("manuals") List<ProductCardPhysicalSetManual> manuals,
            @JsonProperty("sample") ProductCardPhysicalSetSampleInput sample) {
        this.sellerSkuId = sellerSkuId;
        this.categoryId = categoryId;
        this.brandId = brandId;
        this.brandName = brandName;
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
    }

    public String sellerSkuId() {
        return this.sellerSkuId;
    }

    public String categoryId() {
        return this.categoryId;
    }

    public String brandId() {
        return this.brandId;
    }

    public String brandName() {
        return this.brandName;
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

    public List<ProductCardPhysicalSetMediaInput> media() {
        return this.media;
    }

    public List<ProductCardPhysicalSetFilledAttributeInput> attributes() {
        return this.attributes;
    }

    public ProductCardPhysicalSetRuSection ru() {
        return this.ru;
    }

    public ProductCardPhysicalSetWhSection wh() {
        return this.wh;
    }

    public ProductCardPhysicalSetDimensionsSection dimensions() {
        return this.dimensions;
    }

    public List<ProductCardPhysicalSetLocalizedCardInput> locales() {
        return this.locales;
    }

    public String model() {
        return this.model;
    }

    public String vendorCode() {
        return this.vendorCode;
    }

    public ProductCardPhysicalSetWarrantyPeriod warranty() {
        return this.warranty;
    }

    public Boolean isAdult() {
        return this.isAdult;
    }

    public List<ProductCardPhysicalSetLegalDocument> legalDocuments() {
        return this.legalDocuments;
    }

    public List<ProductCardPhysicalSetManual> manuals() {
        return this.manuals;
    }

    public ProductCardPhysicalSetSampleInput sample() {
        return this.sample;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetProductCardItem)) {
            return false;
        }
        ProductCardPhysicalSetProductCardItem other = (ProductCardPhysicalSetProductCardItem) obj;
        return java.util.Objects.equals(this.sellerSkuId, other.sellerSkuId)
                && java.util.Objects.equals(this.categoryId, other.categoryId)
                && java.util.Objects.equals(this.brandId, other.brandId)
                && java.util.Objects.equals(this.brandName, other.brandName)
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
                && java.util.Objects.equals(this.sample, other.sample);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.sellerSkuId, this.categoryId, this.brandId, this.brandName,
                this.kind, this.name, this.slug, this.description, this.tags, this.media, this.attributes,
                this.ru, this.wh, this.dimensions, this.locales, this.model, this.vendorCode, this.warranty,
                this.isAdult, this.legalDocuments, this.manuals, this.sample);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetProductCardItem[")
                .append("sellerSkuId=").append(this.sellerSkuId)
                .append(", categoryId=").append(this.categoryId)
                .append(", brandId=").append(this.brandId)
                .append(", brandName=").append(this.brandName)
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
                .append(']').toString();
    }

    public void validate() {
        if (sellerSkuId == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetProductCardItem.sellerSkuId is required");
        }

        if (categoryId == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetProductCardItem.categoryId is required");
        }

        if (kind == null) {
            throw new IllegalArgumentException("ProductCardPhysicalSetProductCardItem.kind is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("ProductCardPhysicalSetProductCardItem.name is required");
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
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String sellerSkuId;
        private String categoryId;
        private String brandId;
        private String brandName;
        private ProductCardPhysicalListItemKind kind;
        private String name;
        private String slug;
        private String description;
        private List<String> tags;
        private List<ProductCardPhysicalSetMediaInput> media;
        private List<ProductCardPhysicalSetFilledAttributeInput> attributes;
        private ProductCardPhysicalSetRuSection ru;
        private ProductCardPhysicalSetWhSection wh;
        private ProductCardPhysicalSetDimensionsSection dimensions;
        private List<ProductCardPhysicalSetLocalizedCardInput> locales;
        private String model;
        private String vendorCode;
        private ProductCardPhysicalSetWarrantyPeriod warranty;
        private Boolean isAdult;
        private List<ProductCardPhysicalSetLegalDocument> legalDocuments;
        private List<ProductCardPhysicalSetManual> manuals;
        private ProductCardPhysicalSetSampleInput sample;

        public Builder sellerSkuId(String value) {
            this.sellerSkuId = value;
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

        public Builder brandName(String value) {
            this.brandName = value;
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

        public Builder media(List<ProductCardPhysicalSetMediaInput> value) {
            this.media = value;
            return this;
        }

        public Builder attributes(List<ProductCardPhysicalSetFilledAttributeInput> value) {
            this.attributes = value;
            return this;
        }

        public Builder ru(ProductCardPhysicalSetRuSection value) {
            this.ru = value;
            return this;
        }

        public Builder wh(ProductCardPhysicalSetWhSection value) {
            this.wh = value;
            return this;
        }

        public Builder dimensions(ProductCardPhysicalSetDimensionsSection value) {
            this.dimensions = value;
            return this;
        }

        public Builder locales(List<ProductCardPhysicalSetLocalizedCardInput> value) {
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

        public Builder warranty(ProductCardPhysicalSetWarrantyPeriod value) {
            this.warranty = value;
            return this;
        }

        public Builder isAdult(Boolean value) {
            this.isAdult = value;
            return this;
        }

        public Builder legalDocuments(List<ProductCardPhysicalSetLegalDocument> value) {
            this.legalDocuments = value;
            return this;
        }

        public Builder manuals(List<ProductCardPhysicalSetManual> value) {
            this.manuals = value;
            return this;
        }

        public Builder sample(ProductCardPhysicalSetSampleInput value) {
            this.sample = value;
            return this;
        }

        public ProductCardPhysicalSetProductCardItem build() {
            return new ProductCardPhysicalSetProductCardItem(sellerSkuId, categoryId, brandId, brandName,
                    kind, name, slug, description, tags, media, attributes, ru, wh, dimensions, locales,
                    model, vendorCode, warranty, isAdult, legalDocuments, manuals, sample);
        }
    }
}
