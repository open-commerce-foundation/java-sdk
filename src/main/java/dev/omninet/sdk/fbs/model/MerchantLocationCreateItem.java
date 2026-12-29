package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class MerchantLocationCreateItem {

    @JsonProperty("merchant_location_id")
    private final String merchantLocationId;
    @JsonProperty("location_types")
    private final MerchantLocationCreateItemLocationTypesValue locationTypes;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("address_tail")
    private final String addressTail;
    @JsonProperty("latitude")
    private final BigDecimal latitude;
    @JsonProperty("longitude")
    private final BigDecimal longitude;
    @JsonProperty("working_schedule")
    private final List<LocationWorkingSchedule> workingSchedule;
    @JsonProperty("individual_schedule")
    private final List<LocationIndividualSchedule> individualSchedule;
    @JsonProperty("market_location_id")
    private final List<String> marketLocationId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public MerchantLocationCreateItem(@JsonProperty("merchant_location_id") String merchantLocationId,
            @JsonProperty("location_types") MerchantLocationCreateItemLocationTypesValue locationTypes,
            @JsonProperty("name") String name,
            @JsonProperty("address_tail") String addressTail,
            @JsonProperty("latitude") BigDecimal latitude,
            @JsonProperty("longitude") BigDecimal longitude,
            @JsonProperty("working_schedule") List<LocationWorkingSchedule> workingSchedule,
            @JsonProperty("individual_schedule") List<LocationIndividualSchedule> individualSchedule,
            @JsonProperty("market_location_id") List<String> marketLocationId) {
        this.merchantLocationId = merchantLocationId;
        this.locationTypes = locationTypes;
        this.name = name;
        this.addressTail = addressTail;
        this.latitude = latitude;
        this.longitude = longitude;
        this.workingSchedule = workingSchedule;
        this.individualSchedule = individualSchedule;
        this.marketLocationId = marketLocationId;
    }

    public String merchantLocationId() {
        return this.merchantLocationId;
    }

    public MerchantLocationCreateItemLocationTypesValue locationTypes() {
        return this.locationTypes;
    }

    public String name() {
        return this.name;
    }

    public String addressTail() {
        return this.addressTail;
    }

    public BigDecimal latitude() {
        return this.latitude;
    }

    public BigDecimal longitude() {
        return this.longitude;
    }

    public List<LocationWorkingSchedule> workingSchedule() {
        return this.workingSchedule;
    }

    public List<LocationIndividualSchedule> individualSchedule() {
        return this.individualSchedule;
    }

    public List<String> marketLocationId() {
        return this.marketLocationId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MerchantLocationCreateItem)) {
            return false;
        }
        MerchantLocationCreateItem other = (MerchantLocationCreateItem) obj;
        return java.util.Objects.equals(this.merchantLocationId, other.merchantLocationId)
                && java.util.Objects.equals(this.locationTypes, other.locationTypes)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.addressTail, other.addressTail)
                && java.util.Objects.equals(this.latitude, other.latitude)
                && java.util.Objects.equals(this.longitude, other.longitude)
                && java.util.Objects.equals(this.workingSchedule, other.workingSchedule)
                && java.util.Objects.equals(this.individualSchedule, other.individualSchedule)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantLocationId, this.locationTypes, this.name,
                this.addressTail, this.latitude, this.longitude, this.workingSchedule,
                this.individualSchedule, this.marketLocationId);
    }

    @Override
    public String toString() {
        return new StringBuilder("MerchantLocationCreateItem[")
                .append("merchantLocationId=").append(this.merchantLocationId)
                .append(", locationTypes=").append(this.locationTypes)
                .append(", name=").append(this.name)
                .append(", addressTail=").append(this.addressTail)
                .append(", latitude=").append(this.latitude)
                .append(", longitude=").append(this.longitude)
                .append(", workingSchedule=").append(this.workingSchedule)
                .append(", individualSchedule=").append(this.individualSchedule)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(']').toString();
    }

    public void validate() {
        if (locationTypes == null) {
            throw new IllegalArgumentException("MerchantLocationCreateItem.locationTypes is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("MerchantLocationCreateItem.name is required");
        }

        if (latitude == null) {
            throw new IllegalArgumentException("MerchantLocationCreateItem.latitude is required");
        }

        if (longitude == null) {
            throw new IllegalArgumentException("MerchantLocationCreateItem.longitude is required");
        }

        if (workingSchedule == null) {
            throw new IllegalArgumentException("MerchantLocationCreateItem.workingSchedule is required");
        }
        if (workingSchedule != null) {
            for (var item2 : workingSchedule) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (individualSchedule != null) {
            for (var item2 : individualSchedule) {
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

        private String merchantLocationId;
        private MerchantLocationCreateItemLocationTypesValue locationTypes;
        private String name;
        private String addressTail;
        private BigDecimal latitude;
        private BigDecimal longitude;
        private List<LocationWorkingSchedule> workingSchedule;
        private List<LocationIndividualSchedule> individualSchedule;
        private List<String> marketLocationId;

        public Builder merchantLocationId(String value) {
            this.merchantLocationId = value;
            return this;
        }

        public Builder locationTypes(MerchantLocationCreateItemLocationTypesValue value) {
            this.locationTypes = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder addressTail(String value) {
            this.addressTail = value;
            return this;
        }

        public Builder latitude(BigDecimal value) {
            this.latitude = value;
            return this;
        }

        public Builder longitude(BigDecimal value) {
            this.longitude = value;
            return this;
        }

        public Builder workingSchedule(List<LocationWorkingSchedule> value) {
            this.workingSchedule = value;
            return this;
        }

        public Builder individualSchedule(List<LocationIndividualSchedule> value) {
            this.individualSchedule = value;
            return this;
        }

        public Builder marketLocationId(List<String> value) {
            this.marketLocationId = value;
            return this;
        }

        public MerchantLocationCreateItem build() {
            return new MerchantLocationCreateItem(merchantLocationId, locationTypes, name, addressTail,
                    latitude, longitude, workingSchedule, individualSchedule, marketLocationId);
        }
    }
}
