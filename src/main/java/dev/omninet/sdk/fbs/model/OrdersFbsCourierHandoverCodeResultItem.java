package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsCourierHandoverCodeResultItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("code")
    private final String code;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsCourierHandoverCodeResultItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("code") String code) {
        this.merchantOrderId = merchantOrderId;
        this.code = code;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String code() {
        return this.code;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsCourierHandoverCodeResultItem)) {
            return false;
        }
        OrdersFbsCourierHandoverCodeResultItem other = (OrdersFbsCourierHandoverCodeResultItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.code, other.code);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.code);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsCourierHandoverCodeResultItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", code=").append(this.code)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsCourierHandoverCodeResultItem.merchantOrderId is required");
        }

        if (code == null) {
            throw new IllegalArgumentException("OrdersFbsCourierHandoverCodeResultItem.code is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String code;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder code(String value) {
            this.code = value;
            return this;
        }

        public OrdersFbsCourierHandoverCodeResultItem build() {
            return new OrdersFbsCourierHandoverCodeResultItem(merchantOrderId, code);
        }
    }
}
