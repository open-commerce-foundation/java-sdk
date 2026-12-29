package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboLocationCheckItem {

    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("is_available")
    private final Boolean isAvailable;
    @JsonProperty("unavailable_reasons")
    private final List<ShipmentLocationCheckFieldError> unavailableReasons;
    @JsonProperty("rank")
    private final Integer rank;
    @JsonProperty("nearest_slot_date")
    private final String nearestSlotDate;
    @JsonProperty("acceptance_coef")
    private final BigDecimal acceptanceCoef;
    @JsonProperty("storage_coef")
    private final BigDecimal storageCoef;
    @JsonProperty("delivery_coef")
    private final BigDecimal deliveryCoef;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboLocationCheckItem(@JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("is_available") Boolean isAvailable,
            @JsonProperty("unavailable_reasons") List<ShipmentLocationCheckFieldError> unavailableReasons,
            @JsonProperty("rank") Integer rank,
            @JsonProperty("nearest_slot_date") String nearestSlotDate,
            @JsonProperty("acceptance_coef") BigDecimal acceptanceCoef,
            @JsonProperty("storage_coef") BigDecimal storageCoef,
            @JsonProperty("delivery_coef") BigDecimal deliveryCoef) {
        this.marketLocationId = marketLocationId;
        this.isAvailable = isAvailable;
        this.unavailableReasons = unavailableReasons;
        this.rank = rank;
        this.nearestSlotDate = nearestSlotDate;
        this.acceptanceCoef = acceptanceCoef;
        this.storageCoef = storageCoef;
        this.deliveryCoef = deliveryCoef;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public Boolean isAvailable() {
        return this.isAvailable;
    }

    public List<ShipmentLocationCheckFieldError> unavailableReasons() {
        return this.unavailableReasons;
    }

    public Integer rank() {
        return this.rank;
    }

    public String nearestSlotDate() {
        return this.nearestSlotDate;
    }

    public BigDecimal acceptanceCoef() {
        return this.acceptanceCoef;
    }

    public BigDecimal storageCoef() {
        return this.storageCoef;
    }

    public BigDecimal deliveryCoef() {
        return this.deliveryCoef;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboLocationCheckItem)) {
            return false;
        }
        ShipmentFboLocationCheckItem other = (ShipmentFboLocationCheckItem) obj;
        return java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.isAvailable, other.isAvailable)
                && java.util.Objects.equals(this.unavailableReasons, other.unavailableReasons)
                && java.util.Objects.equals(this.rank, other.rank)
                && java.util.Objects.equals(this.nearestSlotDate, other.nearestSlotDate)
                && java.util.Objects.equals(this.acceptanceCoef, other.acceptanceCoef)
                && java.util.Objects.equals(this.storageCoef, other.storageCoef)
                && java.util.Objects.equals(this.deliveryCoef, other.deliveryCoef);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.marketLocationId, this.isAvailable, this.unavailableReasons,
                this.rank, this.nearestSlotDate, this.acceptanceCoef, this.storageCoef, this.deliveryCoef);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboLocationCheckItem[")
                .append("marketLocationId=").append(this.marketLocationId)
                .append(", isAvailable=").append(this.isAvailable)
                .append(", unavailableReasons=").append(this.unavailableReasons)
                .append(", rank=").append(this.rank)
                .append(", nearestSlotDate=").append(this.nearestSlotDate)
                .append(", acceptanceCoef=").append(this.acceptanceCoef)
                .append(", storageCoef=").append(this.storageCoef)
                .append(", deliveryCoef=").append(this.deliveryCoef)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("0");
    private static final BigDecimal BOUND_2 = new BigDecimal("0");
    private static final BigDecimal BOUND_3 = new BigDecimal("0");

    public void validate() {
        if (marketLocationId == null) {
            throw new IllegalArgumentException("ShipmentFboLocationCheckItem.marketLocationId is required");
        }

        if (isAvailable == null) {
            throw new IllegalArgumentException("ShipmentFboLocationCheckItem.isAvailable is required");
        }

        if (unavailableReasons != null) {
            for (var item2 : unavailableReasons) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (rank != null && BigDecimal.valueOf(rank.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("rank minimum 1");
        }

        if (acceptanceCoef != null && acceptanceCoef.compareTo(BOUND_1) < 0) {
            throw new IllegalArgumentException("acceptanceCoef minimum 0");
        }

        if (storageCoef != null && storageCoef.compareTo(BOUND_2) < 0) {
            throw new IllegalArgumentException("storageCoef minimum 0");
        }

        if (deliveryCoef != null && deliveryCoef.compareTo(BOUND_3) < 0) {
            throw new IllegalArgumentException("deliveryCoef minimum 0");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String marketLocationId;
        private Boolean isAvailable;
        private List<ShipmentLocationCheckFieldError> unavailableReasons;
        private Integer rank;
        private String nearestSlotDate;
        private BigDecimal acceptanceCoef;
        private BigDecimal storageCoef;
        private BigDecimal deliveryCoef;

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder isAvailable(Boolean value) {
            this.isAvailable = value;
            return this;
        }

        public Builder unavailableReasons(List<ShipmentLocationCheckFieldError> value) {
            this.unavailableReasons = value;
            return this;
        }

        public Builder rank(Integer value) {
            this.rank = value;
            return this;
        }

        public Builder nearestSlotDate(String value) {
            this.nearestSlotDate = value;
            return this;
        }

        public Builder acceptanceCoef(BigDecimal value) {
            this.acceptanceCoef = value;
            return this;
        }

        public Builder storageCoef(BigDecimal value) {
            this.storageCoef = value;
            return this;
        }

        public Builder deliveryCoef(BigDecimal value) {
            this.deliveryCoef = value;
            return this;
        }

        public ShipmentFboLocationCheckItem build() {
            return new ShipmentFboLocationCheckItem(marketLocationId, isAvailable, unavailableReasons, rank,
                    nearestSlotDate, acceptanceCoef, storageCoef, deliveryCoef);
        }
    }
}
