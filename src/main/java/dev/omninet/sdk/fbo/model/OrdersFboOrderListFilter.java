package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFboOrderListFilter {

    @JsonProperty("merchant_order_ids")
    private final List<String> merchantOrderIds;
    @JsonProperty("client_order_ids")
    private final List<String> clientOrderIds;
    @JsonProperty("status")
    private final List<OrdersFboOrderStatus> status;
    @JsonProperty("updated_since")
    private final OffsetDateTime updatedSince;
    @JsonProperty("updated_to")
    private final OffsetDateTime updatedTo;
    @JsonProperty("market_location_ids")
    private final List<String> marketLocationIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFboOrderListFilter(@JsonProperty("merchant_order_ids") List<String> merchantOrderIds,
            @JsonProperty("client_order_ids") List<String> clientOrderIds,
            @JsonProperty("status") List<OrdersFboOrderStatus> status,
            @JsonProperty("updated_since") OffsetDateTime updatedSince,
            @JsonProperty("updated_to") OffsetDateTime updatedTo,
            @JsonProperty("market_location_ids") List<String> marketLocationIds) {
        this.merchantOrderIds = merchantOrderIds;
        this.clientOrderIds = clientOrderIds;
        this.status = status;
        this.updatedSince = updatedSince;
        this.updatedTo = updatedTo;
        this.marketLocationIds = marketLocationIds;
    }

    public List<String> merchantOrderIds() {
        return this.merchantOrderIds;
    }

    public List<String> clientOrderIds() {
        return this.clientOrderIds;
    }

    public List<OrdersFboOrderStatus> status() {
        return this.status;
    }

    public OffsetDateTime updatedSince() {
        return this.updatedSince;
    }

    public OffsetDateTime updatedTo() {
        return this.updatedTo;
    }

    public List<String> marketLocationIds() {
        return this.marketLocationIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFboOrderListFilter)) {
            return false;
        }
        OrdersFboOrderListFilter other = (OrdersFboOrderListFilter) obj;
        return java.util.Objects.equals(this.merchantOrderIds, other.merchantOrderIds)
                && java.util.Objects.equals(this.clientOrderIds, other.clientOrderIds)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.updatedSince, other.updatedSince)
                && java.util.Objects.equals(this.updatedTo, other.updatedTo)
                && java.util.Objects.equals(this.marketLocationIds, other.marketLocationIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderIds, this.clientOrderIds, this.status,
                this.updatedSince, this.updatedTo, this.marketLocationIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFboOrderListFilter[")
                .append("merchantOrderIds=").append(this.merchantOrderIds)
                .append(", clientOrderIds=").append(this.clientOrderIds)
                .append(", status=").append(this.status)
                .append(", updatedSince=").append(this.updatedSince)
                .append(", updatedTo=").append(this.updatedTo)
                .append(", marketLocationIds=").append(this.marketLocationIds)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderIds != null && merchantOrderIds.size() > 200) {
            throw new IllegalArgumentException("merchantOrderIds maxItems 200");
        }

        if (clientOrderIds != null && clientOrderIds.size() > 200) {
            throw new IllegalArgumentException("clientOrderIds maxItems 200");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> merchantOrderIds;
        private List<String> clientOrderIds;
        private List<OrdersFboOrderStatus> status;
        private OffsetDateTime updatedSince;
        private OffsetDateTime updatedTo;
        private List<String> marketLocationIds;

        public Builder merchantOrderIds(List<String> value) {
            this.merchantOrderIds = value;
            return this;
        }

        public Builder clientOrderIds(List<String> value) {
            this.clientOrderIds = value;
            return this;
        }

        public Builder status(List<OrdersFboOrderStatus> value) {
            this.status = value;
            return this;
        }

        public Builder updatedSince(OffsetDateTime value) {
            this.updatedSince = value;
            return this;
        }

        public Builder updatedTo(OffsetDateTime value) {
            this.updatedTo = value;
            return this;
        }

        public Builder marketLocationIds(List<String> value) {
            this.marketLocationIds = value;
            return this;
        }

        public OrdersFboOrderListFilter build() {
            return new OrdersFboOrderListFilter(merchantOrderIds, clientOrderIds, status, updatedSince,
                    updatedTo, marketLocationIds);
        }
    }
}
