package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderExemplarUpdateRequest {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("exemplars")
    private final List<OrdersFbsOrderExemplar> exemplars;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderExemplarUpdateRequest(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("exemplars") List<OrdersFbsOrderExemplar> exemplars) {
        this.merchantOrderId = merchantOrderId;
        this.productId = productId;
        this.offerId = offerId;
        this.exemplars = exemplars;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public List<OrdersFbsOrderExemplar> exemplars() {
        return this.exemplars;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderExemplarUpdateRequest)) {
            return false;
        }
        OrdersFbsOrderExemplarUpdateRequest other = (OrdersFbsOrderExemplarUpdateRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.exemplars, other.exemplars);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.productId, this.offerId, this.exemplars);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderExemplarUpdateRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", exemplars=").append(this.exemplars)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsOrderExemplarUpdateRequest.merchantOrderId is required");
        }

        if (exemplars == null) {
            throw new IllegalArgumentException("OrdersFbsOrderExemplarUpdateRequest.exemplars is required");
        }
        if (exemplars != null) {
            for (var item2 : exemplars) {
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
        private String productId;
        private String offerId;
        private List<OrdersFbsOrderExemplar> exemplars;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder exemplars(List<OrdersFbsOrderExemplar> value) {
            this.exemplars = value;
            return this;
        }

        public OrdersFbsOrderExemplarUpdateRequest build() {
            return new OrdersFbsOrderExemplarUpdateRequest(merchantOrderId, productId, offerId, exemplars);
        }
    }
}
