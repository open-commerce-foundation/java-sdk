package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderExemplarUpdateResponse {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("status")
    private final OrderExemplarUpdateResponseStatusValue status;
    @JsonProperty("errors")
    private final List<OrderExemplarFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderExemplarUpdateResponse(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("status") OrderExemplarUpdateResponseStatusValue status,
            @JsonProperty("errors") List<OrderExemplarFieldError> errors) {
        this.merchantOrderId = merchantOrderId;
        this.status = status;
        this.errors = errors;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public OrderExemplarUpdateResponseStatusValue status() {
        return this.status;
    }

    public List<OrderExemplarFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderExemplarUpdateResponse)) {
            return false;
        }
        OrderExemplarUpdateResponse other = (OrderExemplarUpdateResponse) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.status, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderExemplarUpdateResponse[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", status=").append(this.status)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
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
        private OrderExemplarUpdateResponseStatusValue status;
        private List<OrderExemplarFieldError> errors;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder status(OrderExemplarUpdateResponseStatusValue value) {
            this.status = value;
            return this;
        }

        public Builder errors(List<OrderExemplarFieldError> value) {
            this.errors = value;
            return this;
        }

        public OrderExemplarUpdateResponse build() {
            return new OrderExemplarUpdateResponse(merchantOrderId, status, errors);
        }
    }
}
