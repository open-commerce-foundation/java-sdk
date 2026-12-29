package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderHandoverCodeUpdateFailedItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("error_message")
    private final String errorMessage;
    @JsonProperty("errors")
    private final List<OrderHandoverFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderHandoverCodeUpdateFailedItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("error_message") String errorMessage,
            @JsonProperty("errors") List<OrderHandoverFieldError> errors) {
        this.merchantOrderId = merchantOrderId;
        this.errorMessage = errorMessage;
        this.errors = errors;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String errorMessage() {
        return this.errorMessage;
    }

    public List<OrderHandoverFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderHandoverCodeUpdateFailedItem)) {
            return false;
        }
        OrderHandoverCodeUpdateFailedItem other = (OrderHandoverCodeUpdateFailedItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.errorMessage, other.errorMessage)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.errorMessage, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderHandoverCodeUpdateFailedItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", errorMessage=").append(this.errorMessage)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException(
                    "OrderHandoverCodeUpdateFailedItem.merchantOrderId is required");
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
        private String errorMessage;
        private List<OrderHandoverFieldError> errors;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        public Builder errors(List<OrderHandoverFieldError> value) {
            this.errors = value;
            return this;
        }

        public OrderHandoverCodeUpdateFailedItem build() {
            return new OrderHandoverCodeUpdateFailedItem(merchantOrderId, errorMessage, errors);
        }
    }
}
