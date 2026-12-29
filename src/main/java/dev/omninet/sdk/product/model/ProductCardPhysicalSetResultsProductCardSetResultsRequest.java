package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetResultsProductCardSetResultsRequest {

    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("filter")
    private final ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter filter;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetResultsProductCardSetResultsRequest(
            @JsonProperty("filter") ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter filter) {
        this.filter = filter;
    }

    public ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter filter() {
        return this.filter;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetResultsProductCardSetResultsRequest)) {
            return false;
        }
        ProductCardPhysicalSetResultsProductCardSetResultsRequest other = (ProductCardPhysicalSetResultsProductCardSetResultsRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetResultsProductCardSetResultsRequest[")
                .append("filter=").append(this.filter)
                .append(']').toString();
    }

    public void validate() {
        if (filter != null) {
            filter.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter filter;

        public Builder filter(ProductCardPhysicalSetResultsProductCardSetResultsRequestFilter value) {
            this.filter = value;
            return this;
        }

        public ProductCardPhysicalSetResultsProductCardSetResultsRequest build() {
            return new ProductCardPhysicalSetResultsProductCardSetResultsRequest(filter);
        }
    }
}
