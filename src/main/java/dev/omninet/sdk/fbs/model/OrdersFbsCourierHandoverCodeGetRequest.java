package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsCourierHandoverCodeGetRequest {

    @JsonProperty("merchant_order_id")
    private final List<String> merchantOrderId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsCourierHandoverCodeGetRequest(
            @JsonProperty("merchant_order_id") List<String> merchantOrderId) {
        this.merchantOrderId = merchantOrderId;
    }

    public List<String> merchantOrderId() {
        return this.merchantOrderId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsCourierHandoverCodeGetRequest)) {
            return false;
        }
        OrdersFbsCourierHandoverCodeGetRequest other = (OrdersFbsCourierHandoverCodeGetRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsCourierHandoverCodeGetRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsCourierHandoverCodeGetRequest.merchantOrderId is required");
        }
        if (merchantOrderId != null && merchantOrderId.size() < 1) {
            throw new IllegalArgumentException("merchantOrderId minItems 1");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> merchantOrderId;

        public Builder merchantOrderId(List<String> value) {
            this.merchantOrderId = value;
            return this;
        }

        public OrdersFbsCourierHandoverCodeGetRequest build() {
            return new OrdersFbsCourierHandoverCodeGetRequest(merchantOrderId);
        }
    }
}
