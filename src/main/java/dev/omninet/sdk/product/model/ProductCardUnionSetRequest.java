package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionSetRequest {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("seller_spu_id")
    private final String sellerSpuId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("seller_sku_ids")
    private final List<String> sellerSkuIds;
    @JsonProperty("attribute_ids")
    private final List<String> attributeIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionSetRequest(@JsonProperty("request_key") String requestKey,
            @JsonProperty("seller_spu_id") String sellerSpuId,
            @JsonProperty("name") String name,
            @JsonProperty("seller_sku_ids") List<String> sellerSkuIds,
            @JsonProperty("attribute_ids") List<String> attributeIds) {
        this.requestKey = requestKey;
        this.sellerSpuId = sellerSpuId;
        this.name = name;
        this.sellerSkuIds = sellerSkuIds;
        this.attributeIds = attributeIds;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String sellerSpuId() {
        return this.sellerSpuId;
    }

    public String name() {
        return this.name;
    }

    public List<String> sellerSkuIds() {
        return this.sellerSkuIds;
    }

    public List<String> attributeIds() {
        return this.attributeIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionSetRequest)) {
            return false;
        }
        ProductCardUnionSetRequest other = (ProductCardUnionSetRequest) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.sellerSpuId, other.sellerSpuId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.sellerSkuIds, other.sellerSkuIds)
                && java.util.Objects.equals(this.attributeIds, other.attributeIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.sellerSpuId, this.name, this.sellerSkuIds,
                this.attributeIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionSetRequest[")
                .append("requestKey=").append(this.requestKey)
                .append(", sellerSpuId=").append(this.sellerSpuId)
                .append(", name=").append(this.name)
                .append(", sellerSkuIds=").append(this.sellerSkuIds)
                .append(", attributeIds=").append(this.attributeIds)
                .append(']').toString();
    }

    public void validate() {
        if (sellerSpuId == null) {
            throw new IllegalArgumentException("ProductCardUnionSetRequest.sellerSpuId is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("ProductCardUnionSetRequest.name is required");
        }

        if (sellerSkuIds == null) {
            throw new IllegalArgumentException("ProductCardUnionSetRequest.sellerSkuIds is required");
        }

        if (attributeIds == null) {
            throw new IllegalArgumentException("ProductCardUnionSetRequest.attributeIds is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String sellerSpuId;
        private String name;
        private List<String> sellerSkuIds;
        private List<String> attributeIds;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder sellerSpuId(String value) {
            this.sellerSpuId = value;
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

        public Builder attributeIds(List<String> value) {
            this.attributeIds = value;
            return this;
        }

        public ProductCardUnionSetRequest build() {
            return new ProductCardUnionSetRequest(requestKey, sellerSpuId, name, sellerSkuIds, attributeIds);
        }
    }
}
