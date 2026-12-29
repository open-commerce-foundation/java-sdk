package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMutationItemResult {

    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("merchant_location_id")
    private final String merchantLocationId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("status")
    private final LocationStatus status;
    @JsonProperty("issue")
    private final LocationIssue issue;
    @JsonProperty("errors")
    private final List<LocationMutationFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMutationItemResult(@JsonProperty("location_id") String locationId,
            @JsonProperty("merchant_location_id") String merchantLocationId,
            @JsonProperty("name") String name,
            @JsonProperty("status") LocationStatus status,
            @JsonProperty("issue") LocationIssue issue,
            @JsonProperty("errors") List<LocationMutationFieldError> errors) {
        this.locationId = locationId;
        this.merchantLocationId = merchantLocationId;
        this.name = name;
        this.status = status;
        this.issue = issue;
        this.errors = errors;
    }

    public String locationId() {
        return this.locationId;
    }

    public String merchantLocationId() {
        return this.merchantLocationId;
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

    public List<LocationMutationFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMutationItemResult)) {
            return false;
        }
        LocationMutationItemResult other = (LocationMutationItemResult) obj;
        return java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.merchantLocationId, other.merchantLocationId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.issue, other.issue)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locationId, this.merchantLocationId, this.name, this.status,
                this.issue, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMutationItemResult[")
                .append("locationId=").append(this.locationId)
                .append(", merchantLocationId=").append(this.merchantLocationId)
                .append(", name=").append(this.name)
                .append(", status=").append(this.status)
                .append(", issue=").append(this.issue)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (name == null) {
            throw new IllegalArgumentException("LocationMutationItemResult.name is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("LocationMutationItemResult.status is required");
        }

        if (issue != null) {
            issue.validate();
        }

        if (errors != null) {
            for (var item2 : errors) {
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

        private String locationId;
        private String merchantLocationId;
        private String name;
        private LocationStatus status;
        private LocationIssue issue;
        private List<LocationMutationFieldError> errors;

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public Builder merchantLocationId(String value) {
            this.merchantLocationId = value;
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

        public Builder errors(List<LocationMutationFieldError> value) {
            this.errors = value;
            return this;
        }

        public LocationMutationItemResult build() {
            return new LocationMutationItemResult(locationId, merchantLocationId, name, status, issue,
                    errors);
        }
    }
}
