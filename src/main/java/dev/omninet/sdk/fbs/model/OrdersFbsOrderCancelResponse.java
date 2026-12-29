package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderCancelResponse {

    @JsonProperty("success")
    private final Boolean success;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderCancelResponse(@JsonProperty("success") Boolean success) {
        this.success = success;
    }

    public Boolean success() {
        return this.success;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderCancelResponse)) {
            return false;
        }
        OrdersFbsOrderCancelResponse other = (OrdersFbsOrderCancelResponse) obj;
        return java.util.Objects.equals(this.success, other.success);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.success);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderCancelResponse[")
                .append("success=").append(this.success)
                .append(']').toString();
    }

    public void validate() {
        if (success == null) {
            throw new IllegalArgumentException("OrdersFbsOrderCancelResponse.success is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean success;

        public Builder success(Boolean value) {
            this.success = value;
            return this;
        }

        public OrdersFbsOrderCancelResponse build() {
            return new OrdersFbsOrderCancelResponse(success);
        }
    }
}
