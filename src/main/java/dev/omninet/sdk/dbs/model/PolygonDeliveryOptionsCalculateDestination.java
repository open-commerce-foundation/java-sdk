package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonDeliveryOptionsCalculateDestination {

    @JsonProperty("address_tail")
    private final String addressTail;
    @JsonProperty("latitude")
    private final BigDecimal latitude;
    @JsonProperty("longitude")
    private final BigDecimal longitude;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonDeliveryOptionsCalculateDestination(@JsonProperty("address_tail") String addressTail,
            @JsonProperty("latitude") BigDecimal latitude,
            @JsonProperty("longitude") BigDecimal longitude) {
        this.addressTail = addressTail;
        this.latitude = latitude;
        this.longitude = longitude;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonDeliveryOptionsCalculateDestination)) {
            return false;
        }
        PolygonDeliveryOptionsCalculateDestination other = (PolygonDeliveryOptionsCalculateDestination) obj;
        return java.util.Objects.equals(this.addressTail, other.addressTail)
                && java.util.Objects.equals(this.latitude, other.latitude)
                && java.util.Objects.equals(this.longitude, other.longitude);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.addressTail, this.latitude, this.longitude);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonDeliveryOptionsCalculateDestination[")
                .append("addressTail=").append(this.addressTail)
                .append(", latitude=").append(this.latitude)
                .append(", longitude=").append(this.longitude)
                .append(']').toString();
    }

    public void validate() {
        if (addressTail == null) {
            throw new IllegalArgumentException(
                    "PolygonDeliveryOptionsCalculateDestination.addressTail is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String addressTail;
        private BigDecimal latitude;
        private BigDecimal longitude;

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

        public PolygonDeliveryOptionsCalculateDestination build() {
            return new PolygonDeliveryOptionsCalculateDestination(addressTail, latitude, longitude);
        }
    }
}
