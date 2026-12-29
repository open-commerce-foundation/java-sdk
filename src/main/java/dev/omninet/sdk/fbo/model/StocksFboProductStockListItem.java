package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class StocksFboProductStockListItem {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("count")
    private final Long count;
    @JsonProperty("available_count")
    private final Long availableCount;
    @JsonProperty("reserved_count")
    private final Long reservedCount;
    @JsonProperty("in_acceptance_count")
    private final Long inAcceptanceCount;
    @JsonProperty("quarantine_count")
    private final Long quarantineCount;
    @JsonProperty("defect_count")
    private final Long defectCount;
    @JsonProperty("expired_count")
    private final Long expiredCount;
    @JsonProperty("return_to_seller_count")
    private final Long returnToSellerCount;
    @JsonProperty("to_customer_count")
    private final Long toCustomerCount;
    @JsonProperty("from_customer_count")
    private final Long fromCustomerCount;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public StocksFboProductStockListItem(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("count") Long count,
            @JsonProperty("available_count") Long availableCount,
            @JsonProperty("reserved_count") Long reservedCount,
            @JsonProperty("in_acceptance_count") Long inAcceptanceCount,
            @JsonProperty("quarantine_count") Long quarantineCount,
            @JsonProperty("defect_count") Long defectCount,
            @JsonProperty("expired_count") Long expiredCount,
            @JsonProperty("return_to_seller_count") Long returnToSellerCount,
            @JsonProperty("to_customer_count") Long toCustomerCount,
            @JsonProperty("from_customer_count") Long fromCustomerCount,
            @JsonProperty("updated_at") OffsetDateTime updatedAt) {
        this.productId = productId;
        this.offerId = offerId;
        this.marketLocationId = marketLocationId;
        this.count = count;
        this.availableCount = availableCount;
        this.reservedCount = reservedCount;
        this.inAcceptanceCount = inAcceptanceCount;
        this.quarantineCount = quarantineCount;
        this.defectCount = defectCount;
        this.expiredCount = expiredCount;
        this.returnToSellerCount = returnToSellerCount;
        this.toCustomerCount = toCustomerCount;
        this.fromCustomerCount = fromCustomerCount;
        this.updatedAt = updatedAt;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public Long count() {
        return this.count;
    }

    public Long availableCount() {
        return this.availableCount;
    }

    public Long reservedCount() {
        return this.reservedCount;
    }

    public Long inAcceptanceCount() {
        return this.inAcceptanceCount;
    }

    public Long quarantineCount() {
        return this.quarantineCount;
    }

    public Long defectCount() {
        return this.defectCount;
    }

    public Long expiredCount() {
        return this.expiredCount;
    }

    public Long returnToSellerCount() {
        return this.returnToSellerCount;
    }

    public Long toCustomerCount() {
        return this.toCustomerCount;
    }

    public Long fromCustomerCount() {
        return this.fromCustomerCount;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StocksFboProductStockListItem)) {
            return false;
        }
        StocksFboProductStockListItem other = (StocksFboProductStockListItem) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.count, other.count)
                && java.util.Objects.equals(this.availableCount, other.availableCount)
                && java.util.Objects.equals(this.reservedCount, other.reservedCount)
                && java.util.Objects.equals(this.inAcceptanceCount, other.inAcceptanceCount)
                && java.util.Objects.equals(this.quarantineCount, other.quarantineCount)
                && java.util.Objects.equals(this.defectCount, other.defectCount)
                && java.util.Objects.equals(this.expiredCount, other.expiredCount)
                && java.util.Objects.equals(this.returnToSellerCount, other.returnToSellerCount)
                && java.util.Objects.equals(this.toCustomerCount, other.toCustomerCount)
                && java.util.Objects.equals(this.fromCustomerCount, other.fromCustomerCount)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.marketLocationId, this.count,
                this.availableCount, this.reservedCount, this.inAcceptanceCount, this.quarantineCount,
                this.defectCount, this.expiredCount, this.returnToSellerCount, this.toCustomerCount,
                this.fromCustomerCount, this.updatedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("StocksFboProductStockListItem[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(", count=").append(this.count)
                .append(", availableCount=").append(this.availableCount)
                .append(", reservedCount=").append(this.reservedCount)
                .append(", inAcceptanceCount=").append(this.inAcceptanceCount)
                .append(", quarantineCount=").append(this.quarantineCount)
                .append(", defectCount=").append(this.defectCount)
                .append(", expiredCount=").append(this.expiredCount)
                .append(", returnToSellerCount=").append(this.returnToSellerCount)
                .append(", toCustomerCount=").append(this.toCustomerCount)
                .append(", fromCustomerCount=").append(this.fromCustomerCount)
                .append(", updatedAt=").append(this.updatedAt)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");
    private static final BigDecimal BOUND_1 = new BigDecimal("0");
    private static final BigDecimal BOUND_2 = new BigDecimal("0");
    private static final BigDecimal BOUND_3 = new BigDecimal("0");
    private static final BigDecimal BOUND_4 = new BigDecimal("0");
    private static final BigDecimal BOUND_5 = new BigDecimal("0");
    private static final BigDecimal BOUND_6 = new BigDecimal("0");
    private static final BigDecimal BOUND_7 = new BigDecimal("0");
    private static final BigDecimal BOUND_8 = new BigDecimal("0");
    private static final BigDecimal BOUND_9 = new BigDecimal("0");

    public void validate() {
        if (productId == null) {
            throw new IllegalArgumentException("StocksFboProductStockListItem.productId is required");
        }

        if (offerId == null) {
            throw new IllegalArgumentException("StocksFboProductStockListItem.offerId is required");
        }

        if (marketLocationId == null) {
            throw new IllegalArgumentException("StocksFboProductStockListItem.marketLocationId is required");
        }

        if (count == null) {
            throw new IllegalArgumentException("StocksFboProductStockListItem.count is required");
        }
        if (count != null && BigDecimal.valueOf(count.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("count minimum 0");
        }

        if (availableCount == null) {
            throw new IllegalArgumentException("StocksFboProductStockListItem.availableCount is required");
        }
        if (availableCount != null && BigDecimal.valueOf(availableCount.longValue()).compareTo(BOUND_1) < 0) {
            throw new IllegalArgumentException("availableCount minimum 0");
        }

        if (reservedCount == null) {
            throw new IllegalArgumentException("StocksFboProductStockListItem.reservedCount is required");
        }
        if (reservedCount != null && BigDecimal.valueOf(reservedCount.longValue()).compareTo(BOUND_2) < 0) {
            throw new IllegalArgumentException("reservedCount minimum 0");
        }

        if (inAcceptanceCount != null
                && BigDecimal.valueOf(inAcceptanceCount.longValue()).compareTo(BOUND_3) < 0) {
            throw new IllegalArgumentException("inAcceptanceCount minimum 0");
        }

        if (quarantineCount != null
                && BigDecimal.valueOf(quarantineCount.longValue()).compareTo(BOUND_4) < 0) {
            throw new IllegalArgumentException("quarantineCount minimum 0");
        }

        if (defectCount != null && BigDecimal.valueOf(defectCount.longValue()).compareTo(BOUND_5) < 0) {
            throw new IllegalArgumentException("defectCount minimum 0");
        }

        if (expiredCount != null && BigDecimal.valueOf(expiredCount.longValue()).compareTo(BOUND_6) < 0) {
            throw new IllegalArgumentException("expiredCount minimum 0");
        }

        if (returnToSellerCount != null
                && BigDecimal.valueOf(returnToSellerCount.longValue()).compareTo(BOUND_7) < 0) {
            throw new IllegalArgumentException("returnToSellerCount minimum 0");
        }

        if (toCustomerCount != null
                && BigDecimal.valueOf(toCustomerCount.longValue()).compareTo(BOUND_8) < 0) {
            throw new IllegalArgumentException("toCustomerCount minimum 0");
        }

        if (fromCustomerCount != null
                && BigDecimal.valueOf(fromCustomerCount.longValue()).compareTo(BOUND_9) < 0) {
            throw new IllegalArgumentException("fromCustomerCount minimum 0");
        }

        if (updatedAt == null) {
            throw new IllegalArgumentException("StocksFboProductStockListItem.updatedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String productId;
        private String offerId;
        private String marketLocationId;
        private Long count;
        private Long availableCount;
        private Long reservedCount;
        private Long inAcceptanceCount;
        private Long quarantineCount;
        private Long defectCount;
        private Long expiredCount;
        private Long returnToSellerCount;
        private Long toCustomerCount;
        private Long fromCustomerCount;
        private OffsetDateTime updatedAt;

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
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

        public Builder reservedCount(Long value) {
            this.reservedCount = value;
            return this;
        }

        public Builder inAcceptanceCount(Long value) {
            this.inAcceptanceCount = value;
            return this;
        }

        public Builder quarantineCount(Long value) {
            this.quarantineCount = value;
            return this;
        }

        public Builder defectCount(Long value) {
            this.defectCount = value;
            return this;
        }

        public Builder expiredCount(Long value) {
            this.expiredCount = value;
            return this;
        }

        public Builder returnToSellerCount(Long value) {
            this.returnToSellerCount = value;
            return this;
        }

        public Builder toCustomerCount(Long value) {
            this.toCustomerCount = value;
            return this;
        }

        public Builder fromCustomerCount(Long value) {
            this.fromCustomerCount = value;
            return this;
        }

        public Builder updatedAt(OffsetDateTime value) {
            this.updatedAt = value;
            return this;
        }

        public StocksFboProductStockListItem build() {
            return new StocksFboProductStockListItem(productId, offerId, marketLocationId, count,
                    availableCount, reservedCount, inAcceptanceCount, quarantineCount, defectCount,
                    expiredCount, returnToSellerCount, toCustomerCount, fromCustomerCount, updatedAt);
        }
    }
}
