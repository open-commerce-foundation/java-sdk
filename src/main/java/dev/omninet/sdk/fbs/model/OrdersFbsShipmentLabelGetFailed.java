package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentLabelGetFailed {

    @JsonProperty("shipment_id")
    private final String shipmentId;
    @JsonProperty("error_message")
    private final String errorMessage;
    @JsonProperty("errors")
    private final List<FieldValidationError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentLabelGetFailed(@JsonProperty("shipment_id") String shipmentId,
            @JsonProperty("error_message") String errorMessage,
            @JsonProperty("errors") List<FieldValidationError> errors) {
        this.shipmentId = shipmentId;
        this.errorMessage = errorMessage;
        this.errors = errors;
    }

    public String shipmentId() {
        return this.shipmentId;
    }

    public String errorMessage() {
        return this.errorMessage;
    }

    public List<FieldValidationError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentLabelGetFailed)) {
            return false;
        }
        OrdersFbsShipmentLabelGetFailed other = (OrdersFbsShipmentLabelGetFailed) obj;
        return java.util.Objects.equals(this.shipmentId, other.shipmentId)
                && java.util.Objects.equals(this.errorMessage, other.errorMessage)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.shipmentId, this.errorMessage, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentLabelGetFailed[")
                .append("shipmentId=").append(this.shipmentId)
                .append(", errorMessage=").append(this.errorMessage)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (shipmentId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentLabelGetFailed.shipmentId is required");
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

        private String shipmentId;
        private String errorMessage;
        private List<FieldValidationError> errors;

        public Builder shipmentId(String value) {
            this.shipmentId = value;
            return this;
        }

        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        public Builder errors(List<FieldValidationError> value) {
            this.errors = value;
            return this;
        }

        public OrdersFbsShipmentLabelGetFailed build() {
            return new OrdersFbsShipmentLabelGetFailed(shipmentId, errorMessage, errors);
        }
    }
}
