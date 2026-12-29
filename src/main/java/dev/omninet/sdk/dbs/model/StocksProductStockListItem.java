package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class StocksProductStockListItem {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("count")
    private final Long count;
    @JsonProperty("available_count")
    private final Long availableCount;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public StocksProductStockListItem(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("location_id") String locationId,
            @JsonProperty("count") Long count,
            @JsonProperty("available_count") Long availableCount) {
        this.productId = productId;
        this.offerId = offerId;
        this.locationId = locationId;
        this.count = count;
        this.availableCount = availableCount;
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

    public Long availableCount() {
        return this.availableCount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StocksProductStockListItem)) {
            return false;
        }
        StocksProductStockListItem other = (StocksProductStockListItem) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.count, other.count)
                && java.util.Objects.equals(this.availableCount, other.availableCount);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.locationId, this.count,
                this.availableCount);
    }

    @Override
    public String toString() {
        return new StringBuilder("StocksProductStockListItem[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", locationId=").append(this.locationId)
                .append(", count=").append(this.count)
                .append(", availableCount=").append(this.availableCount)
                .append(']').toString();
    }

    public void validate() {
        if (locationId == null) {
            throw new IllegalArgumentException("StocksProductStockListItem.locationId is required");
        }

        if (count == null) {
            throw new IllegalArgumentException("StocksProductStockListItem.count is required");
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
        private Long availableCount;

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

        public Builder availableCount(Long value) {
            this.availableCount = value;
            return this;
        }

        public StocksProductStockListItem build() {
            return new StocksProductStockListItem(productId, offerId, locationId, count, availableCount);
        }
    }
}
