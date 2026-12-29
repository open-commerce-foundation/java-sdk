package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderLabelsGetFailedItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("error_message")
    private final String errorMessage;
    @JsonProperty("errors")
    private final List<FieldValidationError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderLabelsGetFailedItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("error_message") String errorMessage,
            @JsonProperty("errors") List<FieldValidationError> errors) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.errorMessage = errorMessage;
        this.errors = errors;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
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
        if (!(obj instanceof OrdersFbsOrderLabelsGetFailedItem)) {
            return false;
        }
        OrdersFbsOrderLabelsGetFailedItem other = (OrdersFbsOrderLabelsGetFailedItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.errorMessage, other.errorMessage)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.errorMessage,
                this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderLabelsGetFailedItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", errorMessage=").append(this.errorMessage)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsOrderLabelsGetFailedItem.merchantOrderId is required");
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
        private String clientOrderId;
        private String errorMessage;
        private List<FieldValidationError> errors;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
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

        public OrdersFbsOrderLabelsGetFailedItem build() {
            return new OrdersFbsOrderLabelsGetFailedItem(merchantOrderId, clientOrderId, errorMessage,
                    errors);
        }
    }
}
