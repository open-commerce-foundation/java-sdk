package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentSlotCancelResponse {

    @JsonProperty("reservation_id")
    private final String reservationId;
    @JsonProperty("status")
    private final ShipmentSlotCancelResponseStatusValue status;
    @JsonProperty("cancelled_at")
    private final OffsetDateTime cancelledAt;
    @JsonProperty("errors")
    private final List<ShipmentSlotCancelFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentSlotCancelResponse(@JsonProperty("reservation_id") String reservationId,
            @JsonProperty("status") ShipmentSlotCancelResponseStatusValue status,
            @JsonProperty("cancelled_at") OffsetDateTime cancelledAt,
            @JsonProperty("errors") List<ShipmentSlotCancelFieldError> errors) {
        this.reservationId = reservationId;
        this.status = status;
        this.cancelledAt = cancelledAt;
        this.errors = errors;
    }

    public String reservationId() {
        return this.reservationId;
    }

    public ShipmentSlotCancelResponseStatusValue status() {
        return this.status;
    }

    public OffsetDateTime cancelledAt() {
        return this.cancelledAt;
    }

    public List<ShipmentSlotCancelFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentSlotCancelResponse)) {
            return false;
        }
        ShipmentSlotCancelResponse other = (ShipmentSlotCancelResponse) obj;
        return java.util.Objects.equals(this.reservationId, other.reservationId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.cancelledAt, other.cancelledAt)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reservationId, this.status, this.cancelledAt, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentSlotCancelResponse[")
                .append("reservationId=").append(this.reservationId)
                .append(", status=").append(this.status)
                .append(", cancelledAt=").append(this.cancelledAt)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (reservationId == null) {
            throw new IllegalArgumentException("ShipmentSlotCancelResponse.reservationId is required");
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

        private String reservationId;
        private ShipmentSlotCancelResponseStatusValue status;
        private OffsetDateTime cancelledAt;
        private List<ShipmentSlotCancelFieldError> errors;

        public Builder reservationId(String value) {
            this.reservationId = value;
            return this;
        }

        public Builder status(ShipmentSlotCancelResponseStatusValue value) {
            this.status = value;
            return this;
        }

        public Builder cancelledAt(OffsetDateTime value) {
            this.cancelledAt = value;
            return this;
        }

        public Builder errors(List<ShipmentSlotCancelFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentSlotCancelResponse build() {
            return new ShipmentSlotCancelResponse(reservationId, status, cancelledAt, errors);
        }
    }
}
