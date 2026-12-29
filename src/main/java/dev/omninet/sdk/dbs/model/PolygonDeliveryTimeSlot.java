package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonDeliveryTimeSlot {

    @JsonProperty("from")
    private final String from;
    @JsonProperty("to")
    private final String to;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonDeliveryTimeSlot(@JsonProperty("from") String from,
            @JsonProperty("to") String to) {
        this.from = from;
        this.to = to;
    }

    public String from() {
        return this.from;
    }

    public String to() {
        return this.to;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonDeliveryTimeSlot)) {
            return false;
        }
        PolygonDeliveryTimeSlot other = (PolygonDeliveryTimeSlot) obj;
        return java.util.Objects.equals(this.from, other.from)
                && java.util.Objects.equals(this.to, other.to);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.from, this.to);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonDeliveryTimeSlot[")
                .append("from=").append(this.from)
                .append(", to=").append(this.to)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String from;
        private String to;

        public Builder from(String value) {
            this.from = value;
            return this;
        }

        public Builder to(String value) {
            this.to = value;
            return this;
        }

        public PolygonDeliveryTimeSlot build() {
            return new PolygonDeliveryTimeSlot(from, to);
        }
    }
}
