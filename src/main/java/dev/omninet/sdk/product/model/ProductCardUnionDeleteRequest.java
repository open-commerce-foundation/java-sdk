package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionDeleteRequest {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("seller_spu_id")
    private final String sellerSpuId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionDeleteRequest(@JsonProperty("request_key") String requestKey,
            @JsonProperty("seller_spu_id") String sellerSpuId) {
        this.requestKey = requestKey;
        this.sellerSpuId = sellerSpuId;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String sellerSpuId() {
        return this.sellerSpuId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionDeleteRequest)) {
            return false;
        }
        ProductCardUnionDeleteRequest other = (ProductCardUnionDeleteRequest) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.sellerSpuId, other.sellerSpuId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.sellerSpuId);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionDeleteRequest[")
                .append("requestKey=").append(this.requestKey)
                .append(", sellerSpuId=").append(this.sellerSpuId)
                .append(']').toString();
    }

    public void validate() {
        if (sellerSpuId == null) {
            throw new IllegalArgumentException("ProductCardUnionDeleteRequest.sellerSpuId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String sellerSpuId;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder sellerSpuId(String value) {
            this.sellerSpuId = value;
            return this;
        }

        public ProductCardUnionDeleteRequest build() {
            return new ProductCardUnionDeleteRequest(requestKey, sellerSpuId);
        }
    }
}
