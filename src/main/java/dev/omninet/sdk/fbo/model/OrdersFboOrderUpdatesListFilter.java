package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFboOrderUpdatesListFilter {

    @JsonProperty("merchant_order_ids")
    private final List<String> merchantOrderIds;
    @JsonProperty("status")
    private final List<OrdersFboOrderStatus> status;
    @JsonProperty("updated_since")
    private final OffsetDateTime updatedSince;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFboOrderUpdatesListFilter(@JsonProperty("merchant_order_ids") List<String> merchantOrderIds,
            @JsonProperty("status") List<OrdersFboOrderStatus> status,
            @JsonProperty("updated_since") OffsetDateTime updatedSince) {
        this.merchantOrderIds = merchantOrderIds;
        this.status = status;
        this.updatedSince = updatedSince;
    }

    public List<String> merchantOrderIds() {
        return this.merchantOrderIds;
    }

    public List<OrdersFboOrderStatus> status() {
        return this.status;
    }

    public OffsetDateTime updatedSince() {
        return this.updatedSince;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFboOrderUpdatesListFilter)) {
            return false;
        }
        OrdersFboOrderUpdatesListFilter other = (OrdersFboOrderUpdatesListFilter) obj;
        return java.util.Objects.equals(this.merchantOrderIds, other.merchantOrderIds)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.updatedSince, other.updatedSince);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderIds, this.status, this.updatedSince);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFboOrderUpdatesListFilter[")
                .append("merchantOrderIds=").append(this.merchantOrderIds)
                .append(", status=").append(this.status)
                .append(", updatedSince=").append(this.updatedSince)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderIds != null && merchantOrderIds.size() > 200) {
            throw new IllegalArgumentException("merchantOrderIds maxItems 200");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> merchantOrderIds;
        private List<OrdersFboOrderStatus> status;
        private OffsetDateTime updatedSince;

        public Builder merchantOrderIds(List<String> value) {
            this.merchantOrderIds = value;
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

        public OrdersFboOrderUpdatesListFilter build() {
            return new OrdersFboOrderUpdatesListFilter(merchantOrderIds, status, updatedSince);
        }
    }
}
