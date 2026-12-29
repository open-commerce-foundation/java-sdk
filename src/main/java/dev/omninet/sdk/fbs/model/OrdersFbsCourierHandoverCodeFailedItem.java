package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsCourierHandoverCodeFailedItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("error_message")
    private final String errorMessage;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsCourierHandoverCodeFailedItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("error_message") String errorMessage) {
        this.merchantOrderId = merchantOrderId;
        this.errorMessage = errorMessage;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String errorMessage() {
        return this.errorMessage;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsCourierHandoverCodeFailedItem)) {
            return false;
        }
        OrdersFbsCourierHandoverCodeFailedItem other = (OrdersFbsCourierHandoverCodeFailedItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.errorMessage, other.errorMessage);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.errorMessage);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsCourierHandoverCodeFailedItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", errorMessage=").append(this.errorMessage)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsCourierHandoverCodeFailedItem.merchantOrderId is required");
        }

        if (errorMessage == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsCourierHandoverCodeFailedItem.errorMessage is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String errorMessage;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        public OrdersFbsCourierHandoverCodeFailedItem build() {
            return new OrdersFbsCourierHandoverCodeFailedItem(merchantOrderId, errorMessage);
        }
    }
}
