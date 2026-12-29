package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderDeliveryAddressUpdateResponse {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("errors")
    private final List<OrderDeliveryAddressFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderDeliveryAddressUpdateResponse(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("errors") List<OrderDeliveryAddressFieldError> errors) {
        this.merchantOrderId = merchantOrderId;
        this.errors = errors;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public List<OrderDeliveryAddressFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderDeliveryAddressUpdateResponse)) {
            return false;
        }
        OrderDeliveryAddressUpdateResponse other = (OrderDeliveryAddressUpdateResponse) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderDeliveryAddressUpdateResponse[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException(
                    "OrderDeliveryAddressUpdateResponse.merchantOrderId is required");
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

        private String merchantOrderId;
        private List<OrderDeliveryAddressFieldError> errors;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder errors(List<OrderDeliveryAddressFieldError> value) {
            this.errors = value;
            return this;
        }

        public OrderDeliveryAddressUpdateResponse build() {
            return new OrderDeliveryAddressUpdateResponse(merchantOrderId, errors);
        }
    }
}
