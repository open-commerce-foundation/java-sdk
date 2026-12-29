package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderPersonalDataCheckStatusRequest {

    @JsonProperty("customer_id")
    private final Long customerId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderPersonalDataCheckStatusRequest(@JsonProperty("customer_id") Long customerId) {
        this.customerId = customerId;
    }

    public Long customerId() {
        return this.customerId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderPersonalDataCheckStatusRequest)) {
            return false;
        }
        CrossBorderPersonalDataCheckStatusRequest other = (CrossBorderPersonalDataCheckStatusRequest) obj;
        return java.util.Objects.equals(this.customerId, other.customerId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.customerId);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderPersonalDataCheckStatusRequest[")
                .append("customerId=").append(this.customerId)
                .append(']').toString();
    }

    public void validate() {
        if (customerId == null) {
            throw new IllegalArgumentException(
                    "CrossBorderPersonalDataCheckStatusRequest.customerId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long customerId;

        public Builder customerId(Long value) {
            this.customerId = value;
            return this;
        }

        public CrossBorderPersonalDataCheckStatusRequest build() {
            return new CrossBorderPersonalDataCheckStatusRequest(customerId);
        }
    }
}
