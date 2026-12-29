package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderGetRequest {

    @JsonProperty("merchant_order_ids")
    private final List<String> merchantOrderIds;
    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Long limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderGetRequest(@JsonProperty("merchant_order_ids") List<String> merchantOrderIds,
            @JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Long limit) {
        this.merchantOrderIds = merchantOrderIds;
        this.cursor = cursor;
        this.limit = limit;
    }

    public List<String> merchantOrderIds() {
        return this.merchantOrderIds;
    }

    public String cursor() {
        return this.cursor;
    }

    public Long limit() {
        return this.limit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderGetRequest)) {
            return false;
        }
        OrderGetRequest other = (OrderGetRequest) obj;
        return java.util.Objects.equals(this.merchantOrderIds, other.merchantOrderIds)
                && java.util.Objects.equals(this.cursor, other.cursor)
                && java.util.Objects.equals(this.limit, other.limit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderIds, this.cursor, this.limit);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderGetRequest[")
                .append("merchantOrderIds=").append(this.merchantOrderIds)
                .append(", cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("300");

    public void validate() {
        if (merchantOrderIds == null) {
            throw new IllegalArgumentException("OrderGetRequest.merchantOrderIds is required");
        }
        if (merchantOrderIds != null && merchantOrderIds.size() < 1) {
            throw new IllegalArgumentException("merchantOrderIds minItems 1");
        }
        if (merchantOrderIds != null && merchantOrderIds.size() > 1000) {
            throw new IllegalArgumentException("merchantOrderIds maxItems 1000");
        }

        if (limit != null && BigDecimal.valueOf(limit.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("limit minimum 1");
        }
        if (limit != null && BigDecimal.valueOf(limit.longValue()).compareTo(BOUND_1) > 0) {
            throw new IllegalArgumentException("limit maximum 300");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> merchantOrderIds;
        private String cursor;
        private Long limit;

        public Builder merchantOrderIds(List<String> value) {
            this.merchantOrderIds = value;
            return this;
        }

        public Builder cursor(String value) {
            this.cursor = value;
            return this;
        }

        public Builder limit(Long value) {
            this.limit = value;
            return this;
        }

        public OrderGetRequest build() {
            return new OrderGetRequest(merchantOrderIds, cursor, limit);
        }
    }
}
