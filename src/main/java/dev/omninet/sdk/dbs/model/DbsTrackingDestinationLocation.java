package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DbsTrackingDestinationLocation {

    @JsonProperty("latitude")
    private final BigDecimal latitude;
    @JsonProperty("longitude")
    private final BigDecimal longitude;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DbsTrackingDestinationLocation(@JsonProperty("latitude") BigDecimal latitude,
            @JsonProperty("longitude") BigDecimal longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public BigDecimal latitude() {
        return this.latitude;
    }

    public BigDecimal longitude() {
        return this.longitude;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DbsTrackingDestinationLocation)) {
            return false;
        }
        DbsTrackingDestinationLocation other = (DbsTrackingDestinationLocation) obj;
        return java.util.Objects.equals(this.latitude, other.latitude)
                && java.util.Objects.equals(this.longitude, other.longitude);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.latitude, this.longitude);
    }

    @Override
    public String toString() {
        return new StringBuilder("DbsTrackingDestinationLocation[")
                .append("latitude=").append(this.latitude)
                .append(", longitude=").append(this.longitude)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private BigDecimal latitude;
        private BigDecimal longitude;

        public Builder latitude(BigDecimal value) {
            this.latitude = value;
            return this;
        }

        public Builder longitude(BigDecimal value) {
            this.longitude = value;
            return this;
        }

        public DbsTrackingDestinationLocation build() {
            return new DbsTrackingDestinationLocation(latitude, longitude);
        }
    }
}
