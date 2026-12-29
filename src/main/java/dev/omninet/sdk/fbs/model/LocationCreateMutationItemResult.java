package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationCreateMutationItemResult {

    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("merchant_location_id")
    private final String merchantLocationId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("status")
    private final LocationStatus status;
    @JsonProperty("errors")
    private final List<FieldValidationError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationCreateMutationItemResult(@JsonProperty("location_id") String locationId,
            @JsonProperty("merchant_location_id") String merchantLocationId,
            @JsonProperty("name") String name,
            @JsonProperty("status") LocationStatus status,
            @JsonProperty("errors") List<FieldValidationError> errors) {
        this.locationId = locationId;
        this.merchantLocationId = merchantLocationId;
        this.name = name;
        this.status = status;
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

    public List<FieldValidationError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationCreateMutationItemResult)) {
            return false;
        }
        LocationCreateMutationItemResult other = (LocationCreateMutationItemResult) obj;
        return java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.merchantLocationId, other.merchantLocationId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locationId, this.merchantLocationId, this.name, this.status,
                this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationCreateMutationItemResult[")
                .append("locationId=").append(this.locationId)
                .append(", merchantLocationId=").append(this.merchantLocationId)
                .append(", name=").append(this.name)
                .append(", status=").append(this.status)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (locationId == null) {
            throw new IllegalArgumentException("LocationCreateMutationItemResult.locationId is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("LocationCreateMutationItemResult.name is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("LocationCreateMutationItemResult.status is required");
        }

        if (errors == null) {
            throw new IllegalArgumentException("LocationCreateMutationItemResult.errors is required");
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
        private List<FieldValidationError> errors;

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

        public Builder errors(List<FieldValidationError> value) {
            this.errors = value;
            return this;
        }

        public LocationCreateMutationItemResult build() {
            return new LocationCreateMutationItemResult(locationId, merchantLocationId, name, status, errors);
        }
    }
}
