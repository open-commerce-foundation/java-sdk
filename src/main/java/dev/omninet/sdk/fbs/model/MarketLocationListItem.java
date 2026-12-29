package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class MarketLocationListItem {

    @JsonProperty("market_location_id")
    private final String marketLocationId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("city")
    private final String city;
    @JsonProperty("address_tail")
    private final String addressTail;
    @JsonProperty("timezone")
    private final String timezone;
    @JsonProperty("is_active")
    private final Boolean isActive;
    @JsonProperty("acceptance_schedule")
    private final List<LocationWorkingSchedule> acceptanceSchedule;
    @JsonProperty("shipment_limits")
    private final MarketLocationShipmentLimits shipmentLimits;
    @JsonProperty("acceptance_instructions")
    private final String acceptanceInstructions;
    @JsonProperty("payment_methods")
    private final List<MarketLocationPaymentMethod> paymentMethods;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public MarketLocationListItem(@JsonProperty("market_location_id") String marketLocationId,
            @JsonProperty("name") String name,
            @JsonProperty("city") String city,
            @JsonProperty("address_tail") String addressTail,
            @JsonProperty("timezone") String timezone,
            @JsonProperty("is_active") Boolean isActive,
            @JsonProperty("acceptance_schedule") List<LocationWorkingSchedule> acceptanceSchedule,
            @JsonProperty("shipment_limits") MarketLocationShipmentLimits shipmentLimits,
            @JsonProperty("acceptance_instructions") String acceptanceInstructions,
            @JsonProperty("payment_methods") List<MarketLocationPaymentMethod> paymentMethods) {
        this.marketLocationId = marketLocationId;
        this.name = name;
        this.city = city;
        this.addressTail = addressTail;
        this.timezone = timezone;
        this.isActive = isActive;
        this.acceptanceSchedule = acceptanceSchedule;
        this.shipmentLimits = shipmentLimits;
        this.acceptanceInstructions = acceptanceInstructions;
        this.paymentMethods = paymentMethods;
    }

    public String marketLocationId() {
        return this.marketLocationId;
    }

    public String name() {
        return this.name;
    }

    public String city() {
        return this.city;
    }

    public String addressTail() {
        return this.addressTail;
    }

    public String timezone() {
        return this.timezone;
    }

    public Boolean isActive() {
        return this.isActive;
    }

    public List<LocationWorkingSchedule> acceptanceSchedule() {
        return this.acceptanceSchedule;
    }

    public MarketLocationShipmentLimits shipmentLimits() {
        return this.shipmentLimits;
    }

    public String acceptanceInstructions() {
        return this.acceptanceInstructions;
    }

    public List<MarketLocationPaymentMethod> paymentMethods() {
        return this.paymentMethods;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarketLocationListItem)) {
            return false;
        }
        MarketLocationListItem other = (MarketLocationListItem) obj;
        return java.util.Objects.equals(this.marketLocationId, other.marketLocationId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.city, other.city)
                && java.util.Objects.equals(this.addressTail, other.addressTail)
                && java.util.Objects.equals(this.timezone, other.timezone)
                && java.util.Objects.equals(this.isActive, other.isActive)
                && java.util.Objects.equals(this.acceptanceSchedule, other.acceptanceSchedule)
                && java.util.Objects.equals(this.shipmentLimits, other.shipmentLimits)
                && java.util.Objects.equals(this.acceptanceInstructions, other.acceptanceInstructions)
                && java.util.Objects.equals(this.paymentMethods, other.paymentMethods);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.marketLocationId, this.name, this.city, this.addressTail,
                this.timezone, this.isActive, this.acceptanceSchedule, this.shipmentLimits,
                this.acceptanceInstructions, this.paymentMethods);
    }

    @Override
    public String toString() {
        return new StringBuilder("MarketLocationListItem[")
                .append("marketLocationId=").append(this.marketLocationId)
                .append(", name=").append(this.name)
                .append(", city=").append(this.city)
                .append(", addressTail=").append(this.addressTail)
                .append(", timezone=").append(this.timezone)
                .append(", isActive=").append(this.isActive)
                .append(", acceptanceSchedule=").append(this.acceptanceSchedule)
                .append(", shipmentLimits=").append(this.shipmentLimits)
                .append(", acceptanceInstructions=").append(this.acceptanceInstructions)
                .append(", paymentMethods=").append(this.paymentMethods)
                .append(']').toString();
    }

    public void validate() {
        if (marketLocationId == null) {
            throw new IllegalArgumentException("MarketLocationListItem.marketLocationId is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("MarketLocationListItem.name is required");
        }

        if (city == null) {
            throw new IllegalArgumentException("MarketLocationListItem.city is required");
        }

        if (timezone == null) {
            throw new IllegalArgumentException("MarketLocationListItem.timezone is required");
        }

        if (isActive == null) {
            throw new IllegalArgumentException("MarketLocationListItem.isActive is required");
        }

        if (acceptanceSchedule != null) {
            for (var item2 : acceptanceSchedule) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (shipmentLimits != null) {
            shipmentLimits.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String marketLocationId;
        private String name;
        private String city;
        private String addressTail;
        private String timezone;
        private Boolean isActive;
        private List<LocationWorkingSchedule> acceptanceSchedule;
        private MarketLocationShipmentLimits shipmentLimits;
        private String acceptanceInstructions;
        private List<MarketLocationPaymentMethod> paymentMethods;

        public Builder marketLocationId(String value) {
            this.marketLocationId = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder city(String value) {
            this.city = value;
            return this;
        }

        public Builder addressTail(String value) {
            this.addressTail = value;
            return this;
        }

        public Builder timezone(String value) {
            this.timezone = value;
            return this;
        }

        public Builder isActive(Boolean value) {
            this.isActive = value;
            return this;
        }

        public Builder acceptanceSchedule(List<LocationWorkingSchedule> value) {
            this.acceptanceSchedule = value;
            return this;
        }

        public Builder shipmentLimits(MarketLocationShipmentLimits value) {
            this.shipmentLimits = value;
            return this;
        }

        public Builder acceptanceInstructions(String value) {
            this.acceptanceInstructions = value;
            return this;
        }

        public Builder paymentMethods(List<MarketLocationPaymentMethod> value) {
            this.paymentMethods = value;
            return this;
        }

        public MarketLocationListItem build() {
            return new MarketLocationListItem(marketLocationId, name, city, addressTail, timezone, isActive,
                    acceptanceSchedule, shipmentLimits, acceptanceInstructions, paymentMethods);
        }
    }
}
