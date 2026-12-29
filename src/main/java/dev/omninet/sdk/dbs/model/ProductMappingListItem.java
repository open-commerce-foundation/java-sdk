package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductMappingListItem {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("is_archived")
    private final Boolean isArchived;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductMappingListItem(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("is_archived") Boolean isArchived) {
        this.productId = productId;
        this.offerId = offerId;
        this.isArchived = isArchived;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public Boolean isArchived() {
        return this.isArchived;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductMappingListItem)) {
            return false;
        }
        ProductMappingListItem other = (ProductMappingListItem) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.isArchived, other.isArchived);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.isArchived);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductMappingListItem[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", isArchived=").append(this.isArchived)
                .append(']').toString();
    }

    public void validate() {
        if (productId == null) {
            throw new IllegalArgumentException("ProductMappingListItem.productId is required");
        }

        if (offerId == null) {
            throw new IllegalArgumentException("ProductMappingListItem.offerId is required");
        }

        if (isArchived == null) {
            throw new IllegalArgumentException("ProductMappingListItem.isArchived is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String productId;
        private String offerId;
        private Boolean isArchived;

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder isArchived(Boolean value) {
            this.isArchived = value;
            return this;
        }

        public ProductMappingListItem build() {
            return new ProductMappingListItem(productId, offerId, isArchived);
        }
    }
}
