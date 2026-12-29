package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderHandoverCodeUpdateRequest {

    @JsonProperty("handoverCodes")
    private final List<OrderHandoverCodeUpdateItem> handoverCodes;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderHandoverCodeUpdateRequest(
            @JsonProperty("handoverCodes") List<OrderHandoverCodeUpdateItem> handoverCodes) {
        this.handoverCodes = handoverCodes;
    }

    public List<OrderHandoverCodeUpdateItem> handoverCodes() {
        return this.handoverCodes;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderHandoverCodeUpdateRequest)) {
            return false;
        }
        OrderHandoverCodeUpdateRequest other = (OrderHandoverCodeUpdateRequest) obj;
        return java.util.Objects.equals(this.handoverCodes, other.handoverCodes);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.handoverCodes);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderHandoverCodeUpdateRequest[")
                .append("handoverCodes=").append(this.handoverCodes)
                .append(']').toString();
    }

    public void validate() {
        if (handoverCodes != null && handoverCodes.size() > 200) {
            throw new IllegalArgumentException("handoverCodes maxItems 200");
        }
        if (handoverCodes != null) {
            for (var item2 : handoverCodes) {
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

        private List<OrderHandoverCodeUpdateItem> handoverCodes;

        public Builder handoverCodes(List<OrderHandoverCodeUpdateItem> value) {
            this.handoverCodes = value;
            return this;
        }

        public OrderHandoverCodeUpdateRequest build() {
            return new OrderHandoverCodeUpdateRequest(handoverCodes);
        }
    }
}
