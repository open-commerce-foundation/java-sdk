package dev.omninet.sdk.fbs.model;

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
    @JsonProperty("latitude")
    private final BigDecimal latitude;
    @JsonProperty("longitude")
    private final BigDecimal longitude;
    @JsonProperty("is_quarantine")
    private final Boolean isQuarantine;
    @JsonProperty("is_archive")
    private final Boolean isArchive;
    @JsonProperty("working_schedule")
    private final List<LocationWorkingSchedule> workingSchedule;
    @JsonProperty("individual_schedule")
    private final List<LocationIndividualSchedule> individualSchedule;
    @JsonProperty("market_connection")
    private final LocationMarketConnection marketConnection;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationListItem(@JsonProperty("location_id") String locationId,
            @JsonProperty("merchant_location_id") String merchantLocationId,
            @JsonProperty("location_types") List<LocationType> locationTypes,
            @JsonProperty("name") String name,
            @JsonProperty("status") LocationStatus status,
            @JsonProperty("issue") LocationIssue issue,
            @JsonProperty("address_tail") String addressTail,
            @JsonProperty("latitude") BigDecimal latitude,
            @JsonProperty("longitude") BigDecimal longitude,
            @JsonProperty("is_quarantine") Boolean isQuarantine,
            @JsonProperty("is_archive") Boolean isArchive,
            @JsonProperty("working_schedule") List<LocationWorkingSchedule> workingSchedule,
            @JsonProperty("individual_schedule") List<LocationIndividualSchedule> individualSchedule,
            @JsonProperty("market_connection") LocationMarketConnection marketConnection) {
        this.locationId = locationId;
        this.merchantLocationId = merchantLocationId;
        this.locationTypes = locationTypes;
        this.name = name;
        this.status = status;
        this.issue = issue;
        this.addressTail = addressTail;
        this.latitude = latitude;
        this.longitude = longitude;
        this.isQuarantine = isQuarantine;
        this.isArchive = isArchive;
        this.workingSchedule = workingSchedule;
        this.individualSchedule = individualSchedule;
        this.marketConnection = marketConnection;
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

    public BigDecimal latitude() {
        return this.latitude;
    }

    public BigDecimal longitude() {
        return this.longitude;
    }

    public Boolean isQuarantine() {
        return this.isQuarantine;
    }

    public Boolean isArchive() {
        return this.isArchive;
    }

    public List<LocationWorkingSchedule> workingSchedule() {
        return this.workingSchedule;
    }

    public List<LocationIndividualSchedule> individualSchedule() {
        return this.individualSchedule;
    }

    public LocationMarketConnection marketConnection() {
        return this.marketConnection;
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
                && java.util.Objects.equals(this.latitude, other.latitude)
                && java.util.Objects.equals(this.longitude, other.longitude)
                && java.util.Objects.equals(this.isQuarantine, other.isQuarantine)
                && java.util.Objects.equals(this.isArchive, other.isArchive)
                && java.util.Objects.equals(this.workingSchedule, other.workingSchedule)
                && java.util.Objects.equals(this.individualSchedule, other.individualSchedule)
                && java.util.Objects.equals(this.marketConnection, other.marketConnection);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locationId, this.merchantLocationId, this.locationTypes, this.name,
                this.status, this.issue, this.addressTail, this.latitude, this.longitude, this.isQuarantine,
                this.isArchive, this.workingSchedule, this.individualSchedule, this.marketConnection);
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
                .append(", latitude=").append(this.latitude)
                .append(", longitude=").append(this.longitude)
                .append(", isQuarantine=").append(this.isQuarantine)
                .append(", isArchive=").append(this.isArchive)
                .append(", workingSchedule=").append(this.workingSchedule)
                .append(", individualSchedule=").append(this.individualSchedule)
                .append(", marketConnection=").append(this.marketConnection)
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

        if (marketConnection != null) {
            marketConnection.validate();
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
        private BigDecimal latitude;
        private BigDecimal longitude;
        private Boolean isQuarantine;
        private Boolean isArchive;
        private List<LocationWorkingSchedule> workingSchedule;
        private List<LocationIndividualSchedule> individualSchedule;
        private LocationMarketConnection marketConnection;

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

        public Builder latitude(BigDecimal value) {
            this.latitude = value;
            return this;
        }

        public Builder longitude(BigDecimal value) {
            this.longitude = value;
            return this;
        }

        public Builder isQuarantine(Boolean value) {
            this.isQuarantine = value;
            return this;
        }

        public Builder isArchive(Boolean value) {
            this.isArchive = value;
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

        public Builder marketConnection(LocationMarketConnection value) {
            this.marketConnection = value;
            return this;
        }

        public LocationListItem build() {
            return new LocationListItem(locationId, merchantLocationId, locationTypes, name, status, issue,
                    addressTail, latitude, longitude, isQuarantine, isArchive, workingSchedule,
                    individualSchedule, marketConnection);
        }
    }
}
