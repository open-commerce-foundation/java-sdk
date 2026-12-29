package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardBlockReasonsResponse {

    @JsonProperty("block_reasons")
    private final List<ProductCardBlockReasonsBlockReason> blockReasons;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardBlockReasonsResponse(
            @JsonProperty("block_reasons") List<ProductCardBlockReasonsBlockReason> blockReasons) {
        this.blockReasons = blockReasons;
    }

    public List<ProductCardBlockReasonsBlockReason> blockReasons() {
        return this.blockReasons;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardBlockReasonsResponse)) {
            return false;
        }
        ProductCardBlockReasonsResponse other = (ProductCardBlockReasonsResponse) obj;
        return java.util.Objects.equals(this.blockReasons, other.blockReasons);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.blockReasons);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardBlockReasonsResponse[")
                .append("blockReasons=").append(this.blockReasons)
                .append(']').toString();
    }

    public void validate() {
        if (blockReasons == null) {
            throw new IllegalArgumentException("ProductCardBlockReasonsResponse.blockReasons is required");
        }
        if (blockReasons != null) {
            for (var item2 : blockReasons) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ProductCardBlockReasonsBlockReason> blockReasons;

        public Builder blockReasons(List<ProductCardBlockReasonsBlockReason> value) {
            this.blockReasons = value;
            return this;
        }

        public ProductCardBlockReasonsResponse build() {
            return new ProductCardBlockReasonsResponse(blockReasons);
        }
    }
}
