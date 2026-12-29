package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class StocksProductStockListFilter {

    @JsonProperty("is_archived")
    private final Boolean isArchived;
    @JsonProperty("location_id")
    private final List<String> locationId;
    @JsonProperty("offer_id")
    private final List<String> offerId;
    @JsonProperty("product_id")
    private final List<String> productId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public StocksProductStockListFilter(@JsonProperty("is_archived") Boolean isArchived,
            @JsonProperty("location_id") List<String> locationId,
            @JsonProperty("offer_id") List<String> offerId,
            @JsonProperty("product_id") List<String> productId) {
        this.isArchived = isArchived;
        this.locationId = locationId;
        this.offerId = offerId;
        this.productId = productId;
    }

    public Boolean isArchived() {
        return this.isArchived;
    }

    public List<String> locationId() {
        return this.locationId;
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
        if (!(obj instanceof StocksProductStockListFilter)) {
            return false;
        }
        StocksProductStockListFilter other = (StocksProductStockListFilter) obj;
        return java.util.Objects.equals(this.isArchived, other.isArchived)
                && java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.productId, other.productId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.isArchived, this.locationId, this.offerId, this.productId);
    }

    @Override
    public String toString() {
        return new StringBuilder("StocksProductStockListFilter[")
                .append("isArchived=").append(this.isArchived)
                .append(", locationId=").append(this.locationId)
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
        private List<String> locationId;
        private List<String> offerId;
        private List<String> productId;

        public Builder isArchived(Boolean value) {
            this.isArchived = value;
            return this;
        }

        public Builder locationId(List<String> value) {
            this.locationId = value;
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

        public StocksProductStockListFilter build() {
            return new StocksProductStockListFilter(isArchived, locationId, offerId, productId);
        }
    }
}
