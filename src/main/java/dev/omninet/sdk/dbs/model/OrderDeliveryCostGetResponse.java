package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderDeliveryCostGetResponse {

    @JsonProperty("deliveries")
    private final List<OrderDeliveryCostDelivery> deliveries;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderDeliveryCostGetResponse(
            @JsonProperty("deliveries") List<OrderDeliveryCostDelivery> deliveries) {
        this.deliveries = deliveries;
    }

    public List<OrderDeliveryCostDelivery> deliveries() {
        return this.deliveries;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderDeliveryCostGetResponse)) {
            return false;
        }
        OrderDeliveryCostGetResponse other = (OrderDeliveryCostGetResponse) obj;
        return java.util.Objects.equals(this.deliveries, other.deliveries);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.deliveries);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderDeliveryCostGetResponse[")
                .append("deliveries=").append(this.deliveries)
                .append(']').toString();
    }

    public void validate() {
        if (deliveries == null) {
            throw new IllegalArgumentException("OrderDeliveryCostGetResponse.deliveries is required");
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

        private List<OrderDeliveryCostDelivery> deliveries;

        public Builder deliveries(List<OrderDeliveryCostDelivery> value) {
            this.deliveries = value;
            return this;
        }

        public OrderDeliveryCostGetResponse build() {
            return new OrderDeliveryCostGetResponse(deliveries);
        }
    }
}
