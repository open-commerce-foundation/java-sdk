package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderOrderDelivery {

    @JsonProperty("address_tail")
    private final String addressTail;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderOrderDelivery(@JsonProperty("address_tail") String addressTail) {
        this.addressTail = addressTail;
    }

    public String addressTail() {
        return this.addressTail;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderOrderDelivery)) {
            return false;
        }
        CrossBorderOrderDelivery other = (CrossBorderOrderDelivery) obj;
        return java.util.Objects.equals(this.addressTail, other.addressTail);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.addressTail);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderOrderDelivery[")
                .append("addressTail=").append(this.addressTail)
                .append(']').toString();
    }

    public void validate() {
        if (addressTail == null) {
            throw new IllegalArgumentException("CrossBorderOrderDelivery.addressTail is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String addressTail;

        public Builder addressTail(String value) {
            this.addressTail = value;
            return this;
        }

        public CrossBorderOrderDelivery build() {
            return new CrossBorderOrderDelivery(addressTail);
        }
    }
}
