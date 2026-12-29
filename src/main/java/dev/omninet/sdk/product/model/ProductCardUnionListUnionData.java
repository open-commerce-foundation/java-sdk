package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionListUnionData {

    @JsonProperty("seller_spu_id")
    private final String sellerSpuId;
    @JsonProperty("showcase_spu_id")
    private final String showcaseSpuId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("seller_sku_ids")
    private final List<String> sellerSkuIds;
    @JsonProperty("showcase_sku_ids")
    private final List<String> showcaseSkuIds;
    @JsonProperty("attributes")
    private final List<ProductCardUnionListAttributeData> attributes;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionListUnionData(@JsonProperty("seller_spu_id") String sellerSpuId,
            @JsonProperty("showcase_spu_id") String showcaseSpuId,
            @JsonProperty("name") String name,
            @JsonProperty("seller_sku_ids") List<String> sellerSkuIds,
            @JsonProperty("showcase_sku_ids") List<String> showcaseSkuIds,
            @JsonProperty("attributes") List<ProductCardUnionListAttributeData> attributes,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("updated_at") OffsetDateTime updatedAt) {
        this.sellerSpuId = sellerSpuId;
        this.showcaseSpuId = showcaseSpuId;
        this.name = name;
        this.sellerSkuIds = sellerSkuIds;
        this.showcaseSkuIds = showcaseSkuIds;
        this.attributes = attributes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String sellerSpuId() {
        return this.sellerSpuId;
    }

    public String showcaseSpuId() {
        return this.showcaseSpuId;
    }

    public String name() {
        return this.name;
    }

    public List<String> sellerSkuIds() {
        return this.sellerSkuIds;
    }

    public List<String> showcaseSkuIds() {
        return this.showcaseSkuIds;
    }

    public List<ProductCardUnionListAttributeData> attributes() {
        return this.attributes;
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
        if (!(obj instanceof ProductCardUnionListUnionData)) {
            return false;
        }
        ProductCardUnionListUnionData other = (ProductCardUnionListUnionData) obj;
        return java.util.Objects.equals(this.sellerSpuId, other.sellerSpuId)
                && java.util.Objects.equals(this.showcaseSpuId, other.showcaseSpuId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.sellerSkuIds, other.sellerSkuIds)
                && java.util.Objects.equals(this.showcaseSkuIds, other.showcaseSkuIds)
                && java.util.Objects.equals(this.attributes, other.attributes)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.sellerSpuId, this.showcaseSpuId, this.name, this.sellerSkuIds,
                this.showcaseSkuIds, this.attributes, this.createdAt, this.updatedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionListUnionData[")
                .append("sellerSpuId=").append(this.sellerSpuId)
                .append(", showcaseSpuId=").append(this.showcaseSpuId)
                .append(", name=").append(this.name)
                .append(", sellerSkuIds=").append(this.sellerSkuIds)
                .append(", showcaseSkuIds=").append(this.showcaseSkuIds)
                .append(", attributes=").append(this.attributes)
                .append(", createdAt=").append(this.createdAt)
                .append(", updatedAt=").append(this.updatedAt)
                .append(']').toString();
    }

    public void validate() {
        if (sellerSpuId == null) {
            throw new IllegalArgumentException("ProductCardUnionListUnionData.sellerSpuId is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("ProductCardUnionListUnionData.name is required");
        }

        if (sellerSkuIds == null) {
            throw new IllegalArgumentException("ProductCardUnionListUnionData.sellerSkuIds is required");
        }

        if (attributes == null) {
            throw new IllegalArgumentException("ProductCardUnionListUnionData.attributes is required");
        }
        if (attributes != null) {
            for (var item2 : attributes) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("ProductCardUnionListUnionData.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String sellerSpuId;
        private String showcaseSpuId;
        private String name;
        private List<String> sellerSkuIds;
        private List<String> showcaseSkuIds;
        private List<ProductCardUnionListAttributeData> attributes;
        private OffsetDateTime createdAt;
        private OffsetDateTime updatedAt;

        public Builder sellerSpuId(String value) {
            this.sellerSpuId = value;
            return this;
        }

        public Builder showcaseSpuId(String value) {
            this.showcaseSpuId = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder sellerSkuIds(List<String> value) {
            this.sellerSkuIds = value;
            return this;
        }

        public Builder showcaseSkuIds(List<String> value) {
            this.showcaseSkuIds = value;
            return this;
        }

        public Builder attributes(List<ProductCardUnionListAttributeData> value) {
            this.attributes = value;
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

        public ProductCardUnionListUnionData build() {
            return new ProductCardUnionListUnionData(sellerSpuId, showcaseSpuId, name, sellerSkuIds,
                    showcaseSkuIds, attributes, createdAt, updatedAt);
        }
    }
}
