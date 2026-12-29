package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationUpdateResponse {

    @JsonProperty("location_id")
    private final String locationId;
    @JsonProperty("merchant_location_id")
    private final String merchantLocationId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationUpdateResponse(@JsonProperty("location_id") String locationId,
            @JsonProperty("merchant_location_id") String merchantLocationId) {
        this.locationId = locationId;
        this.merchantLocationId = merchantLocationId;
    }

    public String locationId() {
        return this.locationId;
    }

    public String merchantLocationId() {
        return this.merchantLocationId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationUpdateResponse)) {
            return false;
        }
        LocationUpdateResponse other = (LocationUpdateResponse) obj;
        return java.util.Objects.equals(this.locationId, other.locationId)
                && java.util.Objects.equals(this.merchantLocationId, other.merchantLocationId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locationId, this.merchantLocationId);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationUpdateResponse[")
                .append("locationId=").append(this.locationId)
                .append(", merchantLocationId=").append(this.merchantLocationId)
                .append(']').toString();
    }

    public void validate() {
        if (locationId == null) {
            throw new IllegalArgumentException("LocationUpdateResponse.locationId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String locationId;
        private String merchantLocationId;

        public Builder locationId(String value) {
            this.locationId = value;
            return this;
        }

        public Builder merchantLocationId(String value) {
            this.merchantLocationId = value;
            return this;
        }

        public LocationUpdateResponse build() {
            return new LocationUpdateResponse(locationId, merchantLocationId);
        }
    }
}
