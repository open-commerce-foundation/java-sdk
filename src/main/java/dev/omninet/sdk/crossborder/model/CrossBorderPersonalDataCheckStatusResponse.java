package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderPersonalDataCheckStatusResponse {

    @JsonProperty("customer_id")
    private final Long customerId;
    @JsonProperty("status")
    private final CrossBorderKycStatus status;
    @JsonProperty("errors")
    private final List<CrossBorderFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderPersonalDataCheckStatusResponse(@JsonProperty("customer_id") Long customerId,
            @JsonProperty("status") CrossBorderKycStatus status,
            @JsonProperty("errors") List<CrossBorderFieldError> errors) {
        this.customerId = customerId;
        this.status = status;
        this.errors = errors;
    }

    public Long customerId() {
        return this.customerId;
    }

    public CrossBorderKycStatus status() {
        return this.status;
    }

    public List<CrossBorderFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderPersonalDataCheckStatusResponse)) {
            return false;
        }
        CrossBorderPersonalDataCheckStatusResponse other = (CrossBorderPersonalDataCheckStatusResponse) obj;
        return java.util.Objects.equals(this.customerId, other.customerId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.customerId, this.status, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderPersonalDataCheckStatusResponse[")
                .append("customerId=").append(this.customerId)
                .append(", status=").append(this.status)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (customerId == null) {
            throw new IllegalArgumentException(
                    "CrossBorderPersonalDataCheckStatusResponse.customerId is required");
        }

        if (errors == null) {
            throw new IllegalArgumentException(
                    "CrossBorderPersonalDataCheckStatusResponse.errors is required");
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

        private Long customerId;
        private CrossBorderKycStatus status;
        private List<CrossBorderFieldError> errors;

        public Builder customerId(Long value) {
            this.customerId = value;
            return this;
        }

        public Builder status(CrossBorderKycStatus value) {
            this.status = value;
            return this;
        }

        public Builder errors(List<CrossBorderFieldError> value) {
            this.errors = value;
            return this;
        }

        public CrossBorderPersonalDataCheckStatusResponse build() {
            return new CrossBorderPersonalDataCheckStatusResponse(customerId, status, errors);
        }
    }
}
