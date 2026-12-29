package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DbsTrackingLocation {

    @JsonProperty("latitude")
    private final BigDecimal latitude;
    @JsonProperty("longitude")
    private final BigDecimal longitude;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DbsTrackingLocation(@JsonProperty("latitude") BigDecimal latitude,
            @JsonProperty("longitude") BigDecimal longitude,
            @JsonProperty("changed_at") OffsetDateTime changedAt) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.changedAt = changedAt;
    }

    public BigDecimal latitude() {
        return this.latitude;
    }

    public BigDecimal longitude() {
        return this.longitude;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DbsTrackingLocation)) {
            return false;
        }
        DbsTrackingLocation other = (DbsTrackingLocation) obj;
        return java.util.Objects.equals(this.latitude, other.latitude)
                && java.util.Objects.equals(this.longitude, other.longitude)
                && java.util.Objects.equals(this.changedAt, other.changedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.latitude, this.longitude, this.changedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("DbsTrackingLocation[")
                .append("latitude=").append(this.latitude)
                .append(", longitude=").append(this.longitude)
                .append(", changedAt=").append(this.changedAt)
                .append(']').toString();
    }

    public void validate() {
        if (latitude == null) {
            throw new IllegalArgumentException("DbsTrackingLocation.latitude is required");
        }

        if (longitude == null) {
            throw new IllegalArgumentException("DbsTrackingLocation.longitude is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private BigDecimal latitude;
        private BigDecimal longitude;
        private OffsetDateTime changedAt;

        public Builder latitude(BigDecimal value) {
            this.latitude = value;
            return this;
        }

        public Builder longitude(BigDecimal value) {
            this.longitude = value;
            return this;
        }

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public DbsTrackingLocation build() {
            return new DbsTrackingLocation(latitude, longitude, changedAt);
        }
    }
}
