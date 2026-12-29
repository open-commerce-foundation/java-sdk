package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter {

    @JsonProperty("request_id")
    private final String requestId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter(
            @JsonProperty("request_id") String requestId) {
        this.requestId = requestId;
    }

    public String requestId() {
        return this.requestId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter)) {
            return false;
        }
        ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter other = (ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter) obj;
        return java.util.Objects.equals(this.requestId, other.requestId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestId);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter[")
                .append("requestId=").append(this.requestId)
                .append(']').toString();
    }

    public void validate() {
        if (requestId == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter.requestId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestId;

        public Builder requestId(String value) {
            this.requestId = value;
            return this;
        }

        public ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter build() {
            return new ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter(requestId);
        }
    }
}
