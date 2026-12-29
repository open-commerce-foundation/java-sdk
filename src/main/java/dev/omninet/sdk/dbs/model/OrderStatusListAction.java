package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderStatusListAction {

    @JsonProperty("type")
    private final OrderActionType type;
    @JsonProperty("enabled")
    private final Boolean enabled;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderStatusListAction(@JsonProperty("type") OrderActionType type,
            @JsonProperty("enabled") Boolean enabled) {
        this.type = type;
        this.enabled = enabled;
    }

    public OrderActionType type() {
        return this.type;
    }

    public Boolean enabled() {
        return this.enabled;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusListAction)) {
            return false;
        }
        OrderStatusListAction other = (OrderStatusListAction) obj;
        return java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.enabled, other.enabled);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.type, this.enabled);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderStatusListAction[")
                .append("type=").append(this.type)
                .append(", enabled=").append(this.enabled)
                .append(']').toString();
    }

    public void validate() {
        if (type == null) {
            throw new IllegalArgumentException("OrderStatusListAction.type is required");
        }

        if (enabled == null) {
            throw new IllegalArgumentException("OrderStatusListAction.enabled is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OrderActionType type;
        private Boolean enabled;

        public Builder type(OrderActionType value) {
            this.type = value;
            return this;
        }

        public Builder enabled(Boolean value) {
            this.enabled = value;
            return this;
        }

        public OrderStatusListAction build() {
            return new OrderStatusListAction(type, enabled);
        }
    }
}
