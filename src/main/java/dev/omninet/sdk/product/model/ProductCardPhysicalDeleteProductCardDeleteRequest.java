package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalDeleteProductCardDeleteRequest {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("seller_sku_ids")
    private final List<String> sellerSkuIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalDeleteProductCardDeleteRequest(@JsonProperty("request_key") String requestKey,
            @JsonProperty("seller_sku_ids") List<String> sellerSkuIds) {
        this.requestKey = requestKey;
        this.sellerSkuIds = sellerSkuIds;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public List<String> sellerSkuIds() {
        return this.sellerSkuIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalDeleteProductCardDeleteRequest)) {
            return false;
        }
        ProductCardPhysicalDeleteProductCardDeleteRequest other = (ProductCardPhysicalDeleteProductCardDeleteRequest) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.sellerSkuIds, other.sellerSkuIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.sellerSkuIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalDeleteProductCardDeleteRequest[")
                .append("requestKey=").append(this.requestKey)
                .append(", sellerSkuIds=").append(this.sellerSkuIds)
                .append(']').toString();
    }

    public void validate() {
        if (sellerSkuIds == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalDeleteProductCardDeleteRequest.sellerSkuIds is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private List<String> sellerSkuIds;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder sellerSkuIds(List<String> value) {
            this.sellerSkuIds = value;
            return this;
        }

        public ProductCardPhysicalDeleteProductCardDeleteRequest build() {
            return new ProductCardPhysicalDeleteProductCardDeleteRequest(requestKey, sellerSkuIds);
        }
    }
}
