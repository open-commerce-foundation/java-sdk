package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardBlockReasonsRequest {

    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("filter")
    private final ProductCardBlockReasonsRequestFilter filter;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardBlockReasonsRequest(
            @JsonProperty("filter") ProductCardBlockReasonsRequestFilter filter) {
        this.filter = filter;
    }

    public ProductCardBlockReasonsRequestFilter filter() {
        return this.filter;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardBlockReasonsRequest)) {
            return false;
        }
        ProductCardBlockReasonsRequest other = (ProductCardBlockReasonsRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardBlockReasonsRequest[")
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

        private ProductCardBlockReasonsRequestFilter filter;

        public Builder filter(ProductCardBlockReasonsRequestFilter value) {
            this.filter = value;
            return this;
        }

        public ProductCardBlockReasonsRequest build() {
            return new ProductCardBlockReasonsRequest(filter);
        }
    }
}
