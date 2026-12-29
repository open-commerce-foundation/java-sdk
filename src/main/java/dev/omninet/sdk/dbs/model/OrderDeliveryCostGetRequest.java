package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderDeliveryCostGetRequest {

    @JsonProperty("client_order_ids")
    private final List<String> clientOrderIds;
    @JsonProperty("merchant_order_ids")
    private final List<String> merchantOrderIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderDeliveryCostGetRequest(@JsonProperty("client_order_ids") List<String> clientOrderIds,
            @JsonProperty("merchant_order_ids") List<String> merchantOrderIds) {
        this.clientOrderIds = clientOrderIds;
        this.merchantOrderIds = merchantOrderIds;
    }

    public List<String> clientOrderIds() {
        return this.clientOrderIds;
    }

    public List<String> merchantOrderIds() {
        return this.merchantOrderIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderDeliveryCostGetRequest)) {
            return false;
        }
        OrderDeliveryCostGetRequest other = (OrderDeliveryCostGetRequest) obj;
        return java.util.Objects.equals(this.clientOrderIds, other.clientOrderIds)
                && java.util.Objects.equals(this.merchantOrderIds, other.merchantOrderIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.clientOrderIds, this.merchantOrderIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderDeliveryCostGetRequest[")
                .append("clientOrderIds=").append(this.clientOrderIds)
                .append(", merchantOrderIds=").append(this.merchantOrderIds)
                .append(']').toString();
    }

    public void validate() {
        if (clientOrderIds != null && clientOrderIds.size() > 200) {
            throw new IllegalArgumentException("clientOrderIds maxItems 200");
        }

        if (merchantOrderIds != null && merchantOrderIds.size() > 200) {
            throw new IllegalArgumentException("merchantOrderIds maxItems 200");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> clientOrderIds;
        private List<String> merchantOrderIds;

        public Builder clientOrderIds(List<String> value) {
            this.clientOrderIds = value;
            return this;
        }

        public Builder merchantOrderIds(List<String> value) {
            this.merchantOrderIds = value;
            return this;
        }

        public OrderDeliveryCostGetRequest build() {
            return new OrderDeliveryCostGetRequest(clientOrderIds, merchantOrderIds);
        }
    }
}
