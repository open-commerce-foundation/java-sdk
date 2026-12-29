package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationListItem {

    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("merchant_location_id")
    private final String merchantLocationId;
    @JsonProperty("location_types")
    private final List<LocationType> locationTypes;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("status")
    private final LocationStatus status;
    @JsonProperty("issue")
    private final LocationIssue issue;
    @JsonProperty("address_tail")
    private final String addressTail;
    @JsonProperty("comment")
    private final String comment;
    @JsonProperty("latitude")
    private final BigDecimal latitude;
    @JsonProperty("longitude")
    private final BigDecimal longitude;
    @JsonProperty("provider_id")
    private final LocationProviderId providerId;
    @JsonProperty("provider_location_id")
    private final String providerLocationId;
    @JsonProperty("pickup_point_type")
    private final LocationPickupPointType pickupPointType;
    @JsonProperty("payment_methods")
    private final List<LocationPaymentMethod> paymentMethods;
    @JsonProperty("storage_period_days")
    private final Integer storagePeriodDays;
    @JsonProperty("order_preparation_time_minutes")
    private final Integer orderPreparationTimeMinutes;
    @JsonProperty("limits")
    private final LocationCreateListPickupLimits limits;
    @JsonProperty("instruction")
    private final String instruction;
    @JsonProperty("pickup_services")
    private final List<LocationPickupService> pickupServices;
    @JsonProperty("working_schedule")
    private final List<LocationCreateListWorkingSchedule> workingSchedule;
    @JsonProperty("individual_schedule")
    private final List<LocationCreateListIndividualSchedule> individualSchedule;
    @JsonProperty("is_accepts_returns")
    private final Boolean isAcceptsReturns;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationListItem(@JsonProperty("location_id") String locationId,
            @JsonProperty("merchant_location_id") String merchantLocationId,
            @JsonProperty("location_types") List<LocationType> locationTypes,
            @JsonProperty("name") String name,
            @JsonProperty("status") LocationStatus status,
            @JsonProperty("issue") LocationIssue issue,
            @JsonProperty("address_tail") String addressTail,
            @JsonProperty("comment") String comment,
            @JsonProperty("latitude") BigDecimal latitude,
            @JsonProperty("longitude") BigDecimal longitude,
            @JsonProperty("provider_id") LocationProviderId providerId,
            @JsonProperty("provider_location_id") String providerLocationId,
            @JsonProperty("pickup_point_type") LocationPickupPointType pickupPointType,
            @JsonProperty("payment_methods") List<LocationPaymentMethod> paymentMethods,
            @JsonProperty("storage_period_days") Integer storagePeriodDays,
            @JsonProperty("order_preparation_time_minutes") Integer orderPreparationTimeMinutes,
            @JsonProperty("limits") LocationCreateListPickupLimits limits,
            @JsonProperty("instruction") String instruction,
            @JsonProperty("pickup_services") List<LocationPickupService> pickupServices,
            @JsonProperty("working_schedule") List<LocationCreateListWorkingSchedule> workingSchedule,
            @JsonProperty("individual_schedule") List<LocationCreateListIndividualSchedule> individualSchedule,
            @JsonProperty("is_accepts_returns") Boolean isAcceptsReturns) {
        this.locationId = locationId;
        this.merchantLocationId = merchantLocationId;
        this.locationTypes = locationTypes;
        this.name = name;
        this.status = status;
        this.issue = issue;
        this.addressTail = addressTail;
        this.comment = comment;
        this.latitude = latitude;
        this.longitude = longitude;
        this.providerId = providerId;
        this.providerLocationId = providerLocationId;
        this.pickupPointType = pickupPointType;
        this.paymentMethods = paymentMethods;
        this.storagePeriodDays = storagePeriodDays;
        this.orderPreparationTimeMinutes = orderPreparationTimeMinutes;
        this.limits = limits;
        this.instruction = instruction;
        this.pickupServices = pickupServices;
        this.workingSchedule = workingSchedule;
        this.individualSchedule = individualSchedule;
        this.isAcceptsReturns = isAcceptsReturns;
    }

    public String locationId() {
        return this.locationId;
    }

    public String merchantLocationId() {
        return this.merchantLocationId;
    }

    public List<LocationType> locationTypes() {
        return this.locationTypes;
    }

    public String name() {
        return this.name;
    }

    public LocationStatus status() {
        return this.status;
    }

    public LocationIssue issue() {
        return this.issue;
    }

    public String addressTail() {
        return this.addressTail;
    }

    public String comment() {
        return this.comment;
    }

    public BigDecimal latitude() {
        return this.latitude;
    }

    public BigDecimal longitude() {
        return this.longitude;
    }

    public LocationProviderId providerId() {
        return this.providerId;
    }

    public String providerLocationId() {
        return this.providerLocationId;
    }

    public LocationPickupPointType pickupPointType() {
        return this.pickupPointType;
    }

    public List<LocationPaymentMethod> paymentMethods() {
        return this.paymentMethods;
    }

    public Integer storagePeriodDays() {
        return this.storagePeriodDays;
    }

    public Integer orderPreparationTimeMinutes() {
        return this.orderPreparationTimeMinutes;
    }

    public LocationCreateListPickupLimits limits() {
        return this.limits;
    }

    public String instruction() {
        return this.instruction;
    }

    public List<LocationPickupService> pickupServices() {
        return this.pickupServices;
    }

    public List<LocationCreateListWorkingSchedule> workingSchedule() {
        return this.workingSchedule;
    }

    public List<LocationCreateListIndividualSchedule> individualSchedule() {
        return this.individualSchedule;
    }

    public Boolean isAcceptsReturns() {
        return this.isAcceptsReturns;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationListItem)) {
            return false;
        }
        LocationListItem other = (LocationListItem) obj;
        return java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.merchantLocationId, other.merchantLocationId)
                && java.util.Objects.equals(this.locationTypes, other.locationTypes)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.issue, other.issue)
                && java.util.Objects.equals(this.addressTail, other.addressTail)
                && java.util.Objects.equals(this.comment, other.comment)
                && java.util.Objects.equals(this.latitude, other.latitude)
                && java.util.Objects.equals(this.longitude, other.longitude)
                && java.util.Objects.equals(this.providerId, other.providerId)
                && java.util.Objects.equals(this.providerLocationId, other.providerLocationId)
                && java.util.Objects.equals(this.pickupPointType, other.pickupPointType)
                && java.util.Objects.equals(this.paymentMethods, other.paymentMethods)
                && java.util.Objects.equals(this.storagePeriodDays, other.storagePeriodDays)
                && java.util.Objects.equals(this.orderPreparationTimeMinutes,
                        other.orderPreparationTimeMinutes)
                && java.util.Objects.equals(this.limits, other.limits)
                && java.util.Objects.equals(this.instruction, other.instruction)
                && java.util.Objects.equals(this.pickupServices, other.pickupServices)
                && java.util.Objects.equals(this.workingSchedule, other.workingSchedule)
                && java.util.Objects.equals(this.individualSchedule, other.individualSchedule)
                && java.util.Objects.equals(this.isAcceptsReturns, other.isAcceptsReturns);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locationId, this.merchantLocationId, this.locationTypes, this.name,
                this.status, this.issue, this.addressTail, this.comment, this.latitude, this.longitude,
                this.providerId, this.providerLocationId, this.pickupPointType, this.paymentMethods,
                this.storagePeriodDays, this.orderPreparationTimeMinutes, this.limits, this.instruction,
                this.pickupServices, this.workingSchedule, this.individualSchedule, this.isAcceptsReturns);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationListItem[")
                .append("locationId=").append(this.locationId)
                .append(", merchantLocationId=").append(this.merchantLocationId)
                .append(", locationTypes=").append(this.locationTypes)
                .append(", name=").append(this.name)
                .append(", status=").append(this.status)
                .append(", issue=").append(this.issue)
                .append(", addressTail=").append(this.addressTail)
                .append(", comment=").append(this.comment)
                .append(", latitude=").append(this.latitude)
                .append(", longitude=").append(this.longitude)
                .append(", providerId=").append(this.providerId)
                .append(", providerLocationId=").append(this.providerLocationId)
                .append(", pickupPointType=").append(this.pickupPointType)
                .append(", paymentMethods=").append(this.paymentMethods)
                .append(", storagePeriodDays=").append(this.storagePeriodDays)
                .append(", orderPreparationTimeMinutes=").append(this.orderPreparationTimeMinutes)
                .append(", limits=").append(this.limits)
                .append(", instruction=").append(this.instruction)
                .append(", pickupServices=").append(this.pickupServices)
                .append(", workingSchedule=").append(this.workingSchedule)
                .append(", individualSchedule=").append(this.individualSchedule)
                .append(", isAcceptsReturns=").append(this.isAcceptsReturns)
                .append(']').toString();
    }

    public void validate() {
        if (locationId == null) {
            throw new IllegalArgumentException("LocationListItem.locationId is required");
        }

        if (locationTypes == null) {
            throw new IllegalArgumentException("LocationListItem.locationTypes is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("LocationListItem.name is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("LocationListItem.status is required");
        }

        if (issue != null) {
            issue.validate();
        }

        if (limits == null) {
            throw new IllegalArgumentException("LocationListItem.limits is required");
        }
        if (limits != null) {
            limits.validate();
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

        if (isAcceptsReturns == null) {
            throw new IllegalArgumentException("LocationListItem.isAcceptsReturns is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String locationId;
        private String merchantLocationId;
        private List<LocationType> locationTypes;
        private String name;
        private LocationStatus status;
        private LocationIssue issue;
        private String addressTail;
        private String comment;
        private BigDecimal latitude;
        private BigDecimal longitude;
        private LocationProviderId providerId;
        private String providerLocationId;
        private LocationPickupPointType pickupPointType;
        private List<LocationPaymentMethod> paymentMethods;
        private Integer storagePeriodDays;
        private Integer orderPreparationTimeMinutes;
        private LocationCreateListPickupLimits limits;
        private String instruction;
        private List<LocationPickupService> pickupServices;
        private List<LocationCreateListWorkingSchedule> workingSchedule;
        private List<LocationCreateListIndividualSchedule> individualSchedule;
        private Boolean isAcceptsReturns;

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public Builder merchantLocationId(String value) {
            this.merchantLocationId = value;
            return this;
        }

        public Builder locationTypes(List<LocationType> value) {
            this.locationTypes = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder status(LocationStatus value) {
            this.status = value;
            return this;
        }

        public Builder issue(LocationIssue value) {
            this.issue = value;
            return this;
        }

        public Builder addressTail(String value) {
            this.addressTail = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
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

        public Builder providerId(LocationProviderId value) {
            this.providerId = value;
            return this;
        }

        public Builder providerLocationId(String value) {
            this.providerLocationId = value;
            return this;
        }

        public Builder pickupPointType(LocationPickupPointType value) {
            this.pickupPointType = value;
            return this;
        }

        public Builder paymentMethods(List<LocationPaymentMethod> value) {
            this.paymentMethods = value;
            return this;
        }

        public Builder storagePeriodDays(Integer value) {
            this.storagePeriodDays = value;
            return this;
        }

        public Builder orderPreparationTimeMinutes(Integer value) {
            this.orderPreparationTimeMinutes = value;
            return this;
        }

        public Builder limits(LocationCreateListPickupLimits value) {
            this.limits = value;
            return this;
        }

        public Builder instruction(String value) {
            this.instruction = value;
            return this;
        }

        public Builder pickupServices(List<LocationPickupService> value) {
            this.pickupServices = value;
            return this;
        }

        public Builder workingSchedule(List<LocationCreateListWorkingSchedule> value) {
            this.workingSchedule = value;
            return this;
        }

        public Builder individualSchedule(List<LocationCreateListIndividualSchedule> value) {
            this.individualSchedule = value;
            return this;
        }

        public Builder isAcceptsReturns(Boolean value) {
            this.isAcceptsReturns = value;
            return this;
        }

        public LocationListItem build() {
            return new LocationListItem(locationId, merchantLocationId, locationTypes, name, status, issue,
                    addressTail, comment, latitude, longitude, providerId, providerLocationId,
                    pickupPointType, paymentMethods, storagePeriodDays, orderPreparationTimeMinutes, limits,
                    instruction, pickupServices, workingSchedule, individualSchedule, isAcceptsReturns);
        }
    }
}
