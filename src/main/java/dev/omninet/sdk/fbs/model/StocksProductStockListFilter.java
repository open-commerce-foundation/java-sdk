package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class StocksProductStockListFilter {

    @JsonProperty("product_id")
    private final List<String> productId;
    @JsonProperty("offer_id")
    private final List<String> offerId;
    @JsonProperty("location_id")
    private final List<String> locationId;
    @JsonProperty("is_archived")
    private final Boolean isArchived;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public StocksProductStockListFilter(@JsonProperty("product_id") List<String> productId,
            @JsonProperty("offer_id") List<String> offerId,
            @JsonProperty("location_id") List<String> locationId,
            @JsonProperty("is_archived") Boolean isArchived) {
        this.productId = productId;
        this.offerId = offerId;
        this.locationId = locationId;
        this.isArchived = isArchived;
    }

    public List<String> productId() {
        return this.productId;
    }

    public List<String> offerId() {
        return this.offerId;
    }

    public List<String> locationId() {
        return this.locationId;
    }

    public Boolean isArchived() {
        return this.isArchived;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StocksProductStockListFilter)) {
            return false;
        }
        StocksProductStockListFilter other = (StocksProductStockListFilter) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.isArchived, other.isArchived);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.locationId, this.isArchived);
    }

    @Override
    public String toString() {
        return new StringBuilder("StocksProductStockListFilter[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", locationId=").append(this.locationId)
                .append(", isArchived=").append(this.isArchived)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> productId;
        private List<String> offerId;
        private List<String> locationId;
        private Boolean isArchived;

        public Builder productId(List<String> value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(List<String> value) {
            this.offerId = value;
            return this;
        }

        public Builder locationId(List<String> value) {
            this.locationId = value;
            return this;
        }

        public Builder isArchived(Boolean value) {
            this.isArchived = value;
            return this;
        }

        public StocksProductStockListFilter build() {
            return new StocksProductStockListFilter(productId, offerId, locationId, isArchived);
        }
    }
}
