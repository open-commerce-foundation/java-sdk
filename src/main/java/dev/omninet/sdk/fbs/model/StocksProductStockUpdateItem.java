package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class StocksProductStockUpdateItem {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("count")
    private final Long count;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public StocksProductStockUpdateItem(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("location_id") String locationId,
            @JsonProperty("count") Long count) {
        this.productId = productId;
        this.offerId = offerId;
        this.locationId = locationId;
        this.count = count;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public String locationId() {
        return this.locationId;
    }

    public Long count() {
        return this.count;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StocksProductStockUpdateItem)) {
            return false;
        }
        StocksProductStockUpdateItem other = (StocksProductStockUpdateItem) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.count, other.count);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.locationId, this.count);
    }

    @Override
    public String toString() {
        return new StringBuilder("StocksProductStockUpdateItem[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", locationId=").append(this.locationId)
                .append(", count=").append(this.count)
                .append(']').toString();
    }

    public void validate() {
        if (locationId == null) {
            throw new IllegalArgumentException("StocksProductStockUpdateItem.locationId is required");
        }

        if (count == null) {
            throw new IllegalArgumentException("StocksProductStockUpdateItem.count is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String productId;
        private String offerId;
        private String locationId;
        private Long count;

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public Builder count(Long value) {
            this.count = value;
            return this;
        }

        public StocksProductStockUpdateItem build() {
            return new StocksProductStockUpdateItem(productId, offerId, locationId, count);
        }
    }
}
