package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderDeliveryDate {

    @JsonProperty("delivery_date_begin")
    private final OffsetDateTime deliveryDateBegin;
    @JsonProperty("delivery_date_end")
    private final OffsetDateTime deliveryDateEnd;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderDeliveryDate(@JsonProperty("delivery_date_begin") OffsetDateTime deliveryDateBegin,
            @JsonProperty("delivery_date_end") OffsetDateTime deliveryDateEnd) {
        this.deliveryDateBegin = deliveryDateBegin;
        this.deliveryDateEnd = deliveryDateEnd;
    }

    public OffsetDateTime deliveryDateBegin() {
        return this.deliveryDateBegin;
    }

    public OffsetDateTime deliveryDateEnd() {
        return this.deliveryDateEnd;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderDeliveryDate)) {
            return false;
        }
        OrderDeliveryDate other = (OrderDeliveryDate) obj;
        return java.util.Objects.equals(this.deliveryDateBegin, other.deliveryDateBegin)
                && java.util.Objects.equals(this.deliveryDateEnd, other.deliveryDateEnd);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.deliveryDateBegin, this.deliveryDateEnd);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderDeliveryDate[")
                .append("deliveryDateBegin=").append(this.deliveryDateBegin)
                .append(", deliveryDateEnd=").append(this.deliveryDateEnd)
                .append(']').toString();
    }

    public void validate() {
        if (deliveryDateBegin == null) {
            throw new IllegalArgumentException("OrderDeliveryDate.deliveryDateBegin is required");
        }

        if (deliveryDateEnd == null) {
            throw new IllegalArgumentException("OrderDeliveryDate.deliveryDateEnd is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OffsetDateTime deliveryDateBegin;
        private OffsetDateTime deliveryDateEnd;

        public Builder deliveryDateBegin(OffsetDateTime value) {
            this.deliveryDateBegin = value;
            return this;
        }

        public Builder deliveryDateEnd(OffsetDateTime value) {
            this.deliveryDateEnd = value;
            return this;
        }

        public OrderDeliveryDate build() {
            return new OrderDeliveryDate(deliveryDateBegin, deliveryDateEnd);
        }
    }
}
