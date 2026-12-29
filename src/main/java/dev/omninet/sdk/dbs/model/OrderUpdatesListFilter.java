package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderUpdatesListFilter {

    @JsonProperty("merchant_order_id")
    private final List<String> merchantOrderId;
    @JsonProperty("status")
    private final List<OrderDbsStatus> status;
    @JsonProperty("updated_since")
    private final OffsetDateTime updatedSince;
    @JsonProperty("updated_to")
    private final OffsetDateTime updatedTo;
    @JsonProperty("changed_since")
    private final OffsetDateTime changedSince;
    @JsonProperty("changed_to")
    private final OffsetDateTime changedTo;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderUpdatesListFilter(@JsonProperty("merchant_order_id") List<String> merchantOrderId,
            @JsonProperty("status") List<OrderDbsStatus> status,
            @JsonProperty("updated_since") OffsetDateTime updatedSince,
            @JsonProperty("updated_to") OffsetDateTime updatedTo,
            @JsonProperty("changed_since") OffsetDateTime changedSince,
            @JsonProperty("changed_to") OffsetDateTime changedTo) {
        this.merchantOrderId = merchantOrderId;
        this.status = status;
        this.updatedSince = updatedSince;
        this.updatedTo = updatedTo;
        this.changedSince = changedSince;
        this.changedTo = changedTo;
    }

    public List<String> merchantOrderId() {
        return this.merchantOrderId;
    }

    public List<OrderDbsStatus> status() {
        return this.status;
    }

    public OffsetDateTime updatedSince() {
        return this.updatedSince;
    }

    public OffsetDateTime updatedTo() {
        return this.updatedTo;
    }

    public OffsetDateTime changedSince() {
        return this.changedSince;
    }

    public OffsetDateTime changedTo() {
        return this.changedTo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderUpdatesListFilter)) {
            return false;
        }
        OrderUpdatesListFilter other = (OrderUpdatesListFilter) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.updatedSince, other.updatedSince)
                && java.util.Objects.equals(this.updatedTo, other.updatedTo)
                && java.util.Objects.equals(this.changedSince, other.changedSince)
                && java.util.Objects.equals(this.changedTo, other.changedTo);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.status, this.updatedSince, this.updatedTo,
                this.changedSince, this.changedTo);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderUpdatesListFilter[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", status=").append(this.status)
                .append(", updatedSince=").append(this.updatedSince)
                .append(", updatedTo=").append(this.updatedTo)
                .append(", changedSince=").append(this.changedSince)
                .append(", changedTo=").append(this.changedTo)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> merchantOrderId;
        private List<OrderDbsStatus> status;
        private OffsetDateTime updatedSince;
        private OffsetDateTime updatedTo;
        private OffsetDateTime changedSince;
        private OffsetDateTime changedTo;

        public Builder merchantOrderId(List<String> value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder status(List<OrderDbsStatus> value) {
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

        public Builder changedSince(OffsetDateTime value) {
            this.changedSince = value;
            return this;
        }

        public Builder changedTo(OffsetDateTime value) {
            this.changedTo = value;
            return this;
        }

        public OrderUpdatesListFilter build() {
            return new OrderUpdatesListFilter(merchantOrderId, status, updatedSince, updatedTo, changedSince,
                    changedTo);
        }
    }
}
