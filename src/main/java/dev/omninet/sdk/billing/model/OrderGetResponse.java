package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderGetResponse {

    @JsonProperty("sales")
    private final List<MerchantOrder> sales;
    @JsonProperty("deliveries")
    private final List<DeliveryEnvelope> deliveries;
    @JsonProperty("next_cursor")
    private final String nextCursor;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderGetResponse(@JsonProperty("sales") List<MerchantOrder> sales,
            @JsonProperty("deliveries") List<DeliveryEnvelope> deliveries,
            @JsonProperty("next_cursor") String nextCursor) {
        this.sales = sales;
        this.deliveries = deliveries;
        this.nextCursor = nextCursor;
    }

    public List<MerchantOrder> sales() {
        return this.sales;
    }

    public List<DeliveryEnvelope> deliveries() {
        return this.deliveries;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderGetResponse)) {
            return false;
        }
        OrderGetResponse other = (OrderGetResponse) obj;
        return java.util.Objects.equals(this.sales, other.sales)
                && java.util.Objects.equals(this.deliveries, other.deliveries)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.sales, this.deliveries, this.nextCursor);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderGetResponse[")
                .append("sales=").append(this.sales)
                .append(", deliveries=").append(this.deliveries)
                .append(", nextCursor=").append(this.nextCursor)
                .append(']').toString();
    }

    public void validate() {
        if (sales == null) {
            throw new IllegalArgumentException("OrderGetResponse.sales is required");
        }
        if (sales != null) {
            for (var item2 : sales) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (deliveries != null) {
            for (var item2 : deliveries) {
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

        private List<MerchantOrder> sales;
        private List<DeliveryEnvelope> deliveries;
        private String nextCursor;

        public Builder sales(List<MerchantOrder> value) {
            this.sales = value;
            return this;
        }

        public Builder deliveries(List<DeliveryEnvelope> value) {
            this.deliveries = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public OrderGetResponse build() {
            return new OrderGetResponse(sales, deliveries, nextCursor);
        }
    }
}
