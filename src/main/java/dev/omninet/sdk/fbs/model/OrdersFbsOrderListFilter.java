package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderListFilter {

    @JsonProperty("merchant_order_id")
    private final List<String> merchantOrderId;
    @JsonProperty("status")
    private final List<OrdersFbsOrderStatus> status;
    @JsonProperty("created_since")
    private final OffsetDateTime createdSince;
    @JsonProperty("created_to")
    private final OffsetDateTime createdTo;
    @JsonProperty("updated_since")
    private final String updatedSince;
    @JsonProperty("updated_to")
    private final String updatedTo;
    @JsonProperty("market_location_id")
    private final List<String> marketLocationId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderListFilter(@JsonProperty("merchant_order_id") List<String> merchantOrderId,
            @JsonProperty("status") List<OrdersFbsOrderStatus> status,
            @JsonProperty("created_since") OffsetDateTime createdSince,
            @JsonProperty("created_to") OffsetDateTime createdTo,
            @JsonProperty("updated_since") String updatedSince,
            @JsonProperty("updated_to") String updatedTo,
            @JsonProperty("market_location_id") List<String> marketLocationId) {
        this.merchantOrderId = merchantOrderId;
        this.status = status;
        this.createdSince = createdSince;
        this.createdTo = createdTo;
        this.updatedSince = updatedSince;
        this.updatedTo = updatedTo;
        this.marketLocationId = marketLocationId;
    }

    public List<String> merchantOrderId() {
        return this.merchantOrderId;
    }

    public List<OrdersFbsOrderStatus> status() {
        return this.status;
    }

    public OffsetDateTime createdSince() {
        return this.createdSince;
    }

    public OffsetDateTime createdTo() {
        return this.createdTo;
    }

    public String updatedSince() {
        return this.updatedSince;
    }

    public String updatedTo() {
        return this.updatedTo;
    }

    public List<String> marketLocationId() {
        return this.marketLocationId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderListFilter)) {
            return false;
        }
        OrdersFbsOrderListFilter other = (OrdersFbsOrderListFilter) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.createdSince, other.createdSince)
                && java.util.Objects.equals(this.createdTo, other.createdTo)
                && java.util.Objects.equals(this.updatedSince, other.updatedSince)
                && java.util.Objects.equals(this.updatedTo, other.updatedTo)
                && java.util.Objects.equals(this.marketLocationId, other.marketLocationId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.status, this.createdSince, this.createdTo,
                this.updatedSince, this.updatedTo, this.marketLocationId);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderListFilter[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", status=").append(this.status)
                .append(", createdSince=").append(this.createdSince)
                .append(", createdTo=").append(this.createdTo)
                .append(", updatedSince=").append(this.updatedSince)
                .append(", updatedTo=").append(this.updatedTo)
                .append(", marketLocationId=").append(this.marketLocationId)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> merchantOrderId;
        private List<OrdersFbsOrderStatus> status;
        private OffsetDateTime createdSince;
        private OffsetDateTime createdTo;
        private String updatedSince;
        private String updatedTo;
        private List<String> marketLocationId;

        public Builder merchantOrderId(List<String> value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder status(List<OrdersFbsOrderStatus> value) {
            this.status = value;
            return this;
        }

        public Builder createdSince(OffsetDateTime value) {
            this.createdSince = value;
            return this;
        }

        public Builder createdTo(OffsetDateTime value) {
            this.createdTo = value;
            return this;
        }

        public Builder updatedSince(String value) {
            this.updatedSince = value;
            return this;
        }

        public Builder updatedTo(String value) {
            this.updatedTo = value;
            return this;
        }

        public Builder marketLocationId(List<String> value) {
            this.marketLocationId = value;
            return this;
        }

        public OrdersFbsOrderListFilter build() {
            return new OrdersFbsOrderListFilter(merchantOrderId, status, createdSince, createdTo,
                    updatedSince, updatedTo, marketLocationId);
        }
    }
}
