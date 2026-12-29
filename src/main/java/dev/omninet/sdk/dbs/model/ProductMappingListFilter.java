package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductMappingListFilter {

    @JsonProperty("is_archived")
    private final Boolean isArchived;
    @JsonProperty("offer_id")
    private final List<String> offerId;
    @JsonProperty("product_id")
    private final List<String> productId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductMappingListFilter(@JsonProperty("is_archived") Boolean isArchived,
            @JsonProperty("offer_id") List<String> offerId,
            @JsonProperty("product_id") List<String> productId) {
        this.isArchived = isArchived;
        this.offerId = offerId;
        this.productId = productId;
    }

    public Boolean isArchived() {
        return this.isArchived;
    }

    public List<String> offerId() {
        return this.offerId;
    }

    public List<String> productId() {
        return this.productId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductMappingListFilter)) {
            return false;
        }
        ProductMappingListFilter other = (ProductMappingListFilter) obj;
        return java.util.Objects.equals(this.isArchived, other.isArchived)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.productId, other.productId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.isArchived, this.offerId, this.productId);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductMappingListFilter[")
                .append("isArchived=").append(this.isArchived)
                .append(", offerId=").append(this.offerId)
                .append(", productId=").append(this.productId)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean isArchived;
        private List<String> offerId;
        private List<String> productId;

        public Builder isArchived(Boolean value) {
            this.isArchived = value;
            return this;
        }

        public Builder offerId(List<String> value) {
            this.offerId = value;
            return this;
        }

        public Builder productId(List<String> value) {
            this.productId = value;
            return this;
        }

        public ProductMappingListFilter build() {
            return new ProductMappingListFilter(isArchived, offerId, productId);
        }
    }
}
