package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonCreateDeliveryPrice {

    @JsonProperty("volume_weight_from")
    private final BigDecimal volumeWeightFrom;
    @JsonProperty("volume_weight_to")
    private final BigDecimal volumeWeightTo;
    @JsonProperty("price")
    private final BigDecimal price;
    @JsonProperty("currency")
    private final CommonCurrency currency;
    @JsonProperty("vat")
    private final CommonVat vat;
    @JsonProperty("provider_id")
    private final LocationProviderId providerId;
    @JsonProperty("delivery_time_minutes")
    private final Integer deliveryTimeMinutes;
    @JsonProperty("delivery_types")
    private final List<PolygonCreateDeliveryType> deliveryTypes;
    @JsonProperty("calculation_mode")
    private final DeliveryOptionCalculationMode calculationMode;
    @JsonProperty("is_return")
    private final Boolean isReturn;
    @JsonProperty("weight_from")
    private final BigDecimal weightFrom;
    @JsonProperty("weight_to")
    private final BigDecimal weightTo;
    @JsonProperty("order_value_from")
    private final Integer orderValueFrom;
    @JsonProperty("order_value_to")
    private final Integer orderValueTo;
    @JsonProperty("time_slots")
    private final List<PolygonDeliveryTimeSlot> timeSlots;
    @JsonProperty("trunk_schedule")
    private final PolygonTrunkSchedule trunkSchedule;
    @JsonProperty("delivery_time_minutes_max")
    private final Integer deliveryTimeMinutesMax;
    @JsonProperty("order_cutoff")
    private final String orderCutoff;
    @JsonProperty("additional_options")
    private final List<PolygonAdditionalOption> additionalOptions;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonCreateDeliveryPrice(@JsonProperty("volume_weight_from") BigDecimal volumeWeightFrom,
            @JsonProperty("volume_weight_to") BigDecimal volumeWeightTo,
            @JsonProperty("price") BigDecimal price,
            @JsonProperty("currency") CommonCurrency currency,
            @JsonProperty("vat") CommonVat vat,
            @JsonProperty("provider_id") LocationProviderId providerId,
            @JsonProperty("delivery_time_minutes") Integer deliveryTimeMinutes,
            @JsonProperty("delivery_types") List<PolygonCreateDeliveryType> deliveryTypes,
            @JsonProperty("calculation_mode") DeliveryOptionCalculationMode calculationMode,
            @JsonProperty("is_return") Boolean isReturn,
            @JsonProperty("weight_from") BigDecimal weightFrom,
            @JsonProperty("weight_to") BigDecimal weightTo,
            @JsonProperty("order_value_from") Integer orderValueFrom,
            @JsonProperty("order_value_to") Integer orderValueTo,
            @JsonProperty("time_slots") List<PolygonDeliveryTimeSlot> timeSlots,
            @JsonProperty("trunk_schedule") PolygonTrunkSchedule trunkSchedule,
            @JsonProperty("delivery_time_minutes_max") Integer deliveryTimeMinutesMax,
            @JsonProperty("order_cutoff") String orderCutoff,
            @JsonProperty("additional_options") List<PolygonAdditionalOption> additionalOptions) {
        this.volumeWeightFrom = volumeWeightFrom;
        this.volumeWeightTo = volumeWeightTo;
        this.price = price;
        this.currency = currency;
        this.vat = vat;
        this.providerId = providerId;
        this.deliveryTimeMinutes = deliveryTimeMinutes;
        this.deliveryTypes = deliveryTypes;
        this.calculationMode = calculationMode;
        this.isReturn = isReturn;
        this.weightFrom = weightFrom;
        this.weightTo = weightTo;
        this.orderValueFrom = orderValueFrom;
        this.orderValueTo = orderValueTo;
        this.timeSlots = timeSlots;
        this.trunkSchedule = trunkSchedule;
        this.deliveryTimeMinutesMax = deliveryTimeMinutesMax;
        this.orderCutoff = orderCutoff;
        this.additionalOptions = additionalOptions;
    }

    public BigDecimal volumeWeightFrom() {
        return this.volumeWeightFrom;
    }

    public BigDecimal volumeWeightTo() {
        return this.volumeWeightTo;
    }

    public BigDecimal price() {
        return this.price;
    }

    public CommonCurrency currency() {
        return this.currency;
    }

    public CommonVat vat() {
        return this.vat;
    }

    public LocationProviderId providerId() {
        return this.providerId;
    }

    public Integer deliveryTimeMinutes() {
        return this.deliveryTimeMinutes;
    }

    public List<PolygonCreateDeliveryType> deliveryTypes() {
        return this.deliveryTypes;
    }

    public DeliveryOptionCalculationMode calculationMode() {
        return this.calculationMode;
    }

    public Boolean isReturn() {
        return this.isReturn;
    }

    public BigDecimal weightFrom() {
        return this.weightFrom;
    }

    public BigDecimal weightTo() {
        return this.weightTo;
    }

    public Integer orderValueFrom() {
        return this.orderValueFrom;
    }

    public Integer orderValueTo() {
        return this.orderValueTo;
    }

    public List<PolygonDeliveryTimeSlot> timeSlots() {
        return this.timeSlots;
    }

    public PolygonTrunkSchedule trunkSchedule() {
        return this.trunkSchedule;
    }

    public Integer deliveryTimeMinutesMax() {
        return this.deliveryTimeMinutesMax;
    }

    public String orderCutoff() {
        return this.orderCutoff;
    }

    public List<PolygonAdditionalOption> additionalOptions() {
        return this.additionalOptions;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonCreateDeliveryPrice)) {
            return false;
        }
        PolygonCreateDeliveryPrice other = (PolygonCreateDeliveryPrice) obj;
        return java.util.Objects.equals(this.volumeWeightFrom, other.volumeWeightFrom)
                && java.util.Objects.equals(this.volumeWeightTo, other.volumeWeightTo)
                && java.util.Objects.equals(this.price, other.price)
                && java.util.Objects.equals(this.currency, other.currency)
                && java.util.Objects.equals(this.vat, other.vat)
                && java.util.Objects.equals(this.providerId, other.providerId)
                && java.util.Objects.equals(this.deliveryTimeMinutes, other.deliveryTimeMinutes)
                && java.util.Objects.equals(this.deliveryTypes, other.deliveryTypes)
                && java.util.Objects.equals(this.calculationMode, other.calculationMode)
                && java.util.Objects.equals(this.isReturn, other.isReturn)
                && java.util.Objects.equals(this.weightFrom, other.weightFrom)
                && java.util.Objects.equals(this.weightTo, other.weightTo)
                && java.util.Objects.equals(this.orderValueFrom, other.orderValueFrom)
                && java.util.Objects.equals(this.orderValueTo, other.orderValueTo)
                && java.util.Objects.equals(this.timeSlots, other.timeSlots)
                && java.util.Objects.equals(this.trunkSchedule, other.trunkSchedule)
                && java.util.Objects.equals(this.deliveryTimeMinutesMax, other.deliveryTimeMinutesMax)
                && java.util.Objects.equals(this.orderCutoff, other.orderCutoff)
                && java.util.Objects.equals(this.additionalOptions, other.additionalOptions);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.volumeWeightFrom, this.volumeWeightTo, this.price, this.currency,
                this.vat, this.providerId, this.deliveryTimeMinutes, this.deliveryTypes, this.calculationMode,
                this.isReturn, this.weightFrom, this.weightTo, this.orderValueFrom, this.orderValueTo,
                this.timeSlots, this.trunkSchedule, this.deliveryTimeMinutesMax, this.orderCutoff,
                this.additionalOptions);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonCreateDeliveryPrice[")
                .append("volumeWeightFrom=").append(this.volumeWeightFrom)
                .append(", volumeWeightTo=").append(this.volumeWeightTo)
                .append(", price=").append(this.price)
                .append(", currency=").append(this.currency)
                .append(", vat=").append(this.vat)
                .append(", providerId=").append(this.providerId)
                .append(", deliveryTimeMinutes=").append(this.deliveryTimeMinutes)
                .append(", deliveryTypes=").append(this.deliveryTypes)
                .append(", calculationMode=").append(this.calculationMode)
                .append(", isReturn=").append(this.isReturn)
                .append(", weightFrom=").append(this.weightFrom)
                .append(", weightTo=").append(this.weightTo)
                .append(", orderValueFrom=").append(this.orderValueFrom)
                .append(", orderValueTo=").append(this.orderValueTo)
                .append(", timeSlots=").append(this.timeSlots)
                .append(", trunkSchedule=").append(this.trunkSchedule)
                .append(", deliveryTimeMinutesMax=").append(this.deliveryTimeMinutesMax)
                .append(", orderCutoff=").append(this.orderCutoff)
                .append(", additionalOptions=").append(this.additionalOptions)
                .append(']').toString();
    }

    public void validate() {
        if (price == null) {
            throw new IllegalArgumentException("PolygonCreateDeliveryPrice.price is required");
        }

        if (currency == null) {
            throw new IllegalArgumentException("PolygonCreateDeliveryPrice.currency is required");
        }

        if (deliveryTimeMinutes == null) {
            throw new IllegalArgumentException("PolygonCreateDeliveryPrice.deliveryTimeMinutes is required");
        }

        if (deliveryTypes == null) {
            throw new IllegalArgumentException("PolygonCreateDeliveryPrice.deliveryTypes is required");
        }
        if (deliveryTypes != null) {
            for (var item2 : deliveryTypes) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (timeSlots != null) {
            for (var item2 : timeSlots) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (trunkSchedule != null) {
            trunkSchedule.validate();
        }

        if (additionalOptions != null) {
            for (var item2 : additionalOptions) {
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

        private BigDecimal volumeWeightFrom;
        private BigDecimal volumeWeightTo;
        private BigDecimal price;
        private CommonCurrency currency;
        private CommonVat vat;
        private LocationProviderId providerId;
        private Integer deliveryTimeMinutes;
        private List<PolygonCreateDeliveryType> deliveryTypes;
        private DeliveryOptionCalculationMode calculationMode;
        private Boolean isReturn;
        private BigDecimal weightFrom;
        private BigDecimal weightTo;
        private Integer orderValueFrom;
        private Integer orderValueTo;
        private List<PolygonDeliveryTimeSlot> timeSlots;
        private PolygonTrunkSchedule trunkSchedule;
        private Integer deliveryTimeMinutesMax;
        private String orderCutoff;
        private List<PolygonAdditionalOption> additionalOptions;

        public Builder volumeWeightFrom(BigDecimal value) {
            this.volumeWeightFrom = value;
            return this;
        }

        public Builder volumeWeightTo(BigDecimal value) {
            this.volumeWeightTo = value;
            return this;
        }

        public Builder price(BigDecimal value) {
            this.price = value;
            return this;
        }

        public Builder currency(CommonCurrency value) {
            this.currency = value;
            return this;
        }

        public Builder vat(CommonVat value) {
            this.vat = value;
            return this;
        }

        public Builder providerId(LocationProviderId value) {
            this.providerId = value;
            return this;
        }

        public Builder deliveryTimeMinutes(Integer value) {
            this.deliveryTimeMinutes = value;
            return this;
        }

        public Builder deliveryTypes(List<PolygonCreateDeliveryType> value) {
            this.deliveryTypes = value;
            return this;
        }

        public Builder calculationMode(DeliveryOptionCalculationMode value) {
            this.calculationMode = value;
            return this;
        }

        public Builder isReturn(Boolean value) {
            this.isReturn = value;
            return this;
        }

        public Builder weightFrom(BigDecimal value) {
            this.weightFrom = value;
            return this;
        }

        public Builder weightTo(BigDecimal value) {
            this.weightTo = value;
            return this;
        }

        public Builder orderValueFrom(Integer value) {
            this.orderValueFrom = value;
            return this;
        }

        public Builder orderValueTo(Integer value) {
            this.orderValueTo = value;
            return this;
        }

        public Builder timeSlots(List<PolygonDeliveryTimeSlot> value) {
            this.timeSlots = value;
            return this;
        }

        public Builder trunkSchedule(PolygonTrunkSchedule value) {
            this.trunkSchedule = value;
            return this;
        }

        public Builder deliveryTimeMinutesMax(Integer value) {
            this.deliveryTimeMinutesMax = value;
            return this;
        }

        public Builder orderCutoff(String value) {
            this.orderCutoff = value;
            return this;
        }

        public Builder additionalOptions(List<PolygonAdditionalOption> value) {
            this.additionalOptions = value;
            return this;
        }

        public PolygonCreateDeliveryPrice build() {
            return new PolygonCreateDeliveryPrice(volumeWeightFrom, volumeWeightTo, price, currency, vat,
                    providerId, deliveryTimeMinutes, deliveryTypes, calculationMode, isReturn, weightFrom,
                    weightTo, orderValueFrom, orderValueTo, timeSlots, trunkSchedule, deliveryTimeMinutesMax,
                    orderCutoff, additionalOptions);
        }
    }
}
