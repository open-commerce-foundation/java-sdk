package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderListFilter {

    @JsonProperty("merchant_order_id")
    private final List<String> merchantOrderId;
    @JsonProperty("since")
    private final OffsetDateTime since;
    @JsonProperty("to")
    private final OffsetDateTime to;
    @JsonProperty("status")
    private final List<OrderDbsStatus> status;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderListFilter(@JsonProperty("merchant_order_id") List<String> merchantOrderId,
            @JsonProperty("since") OffsetDateTime since,
            @JsonProperty("to") OffsetDateTime to,
            @JsonProperty("status") List<OrderDbsStatus> status) {
        this.merchantOrderId = merchantOrderId;
        this.since = since;
        this.to = to;
        this.status = status;
    }

    public List<String> merchantOrderId() {
        return this.merchantOrderId;
    }

    public OffsetDateTime since() {
        return this.since;
    }

    public OffsetDateTime to() {
        return this.to;
    }

    public List<OrderDbsStatus> status() {
        return this.status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderListFilter)) {
            return false;
        }
        OrderListFilter other = (OrderListFilter) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.since, other.since)
                && java.util.Objects.equals(this.to, other.to)
                && java.util.Objects.equals(this.status, other.status);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.since, this.to, this.status);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderListFilter[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", since=").append(this.since)
                .append(", to=").append(this.to)
                .append(", status=").append(this.status)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> merchantOrderId;
        private OffsetDateTime since;
        private OffsetDateTime to;
        private List<OrderDbsStatus> status;

        public Builder merchantOrderId(List<String> value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder since(OffsetDateTime value) {
            this.since = value;
            return this;
        }

        public Builder to(OffsetDateTime value) {
            this.to = value;
            return this;
        }

        public Builder status(List<OrderDbsStatus> value) {
            this.status = value;
            return this;
        }

        public OrderListFilter build() {
            return new OrderListFilter(merchantOrderId, since, to, status);
        }
    }
}
