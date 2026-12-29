package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnGetRequest {

    @JsonProperty("return_ids")
    private final List<String> returnIds;
    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Long limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnGetRequest(@JsonProperty("return_ids") List<String> returnIds,
            @JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Long limit) {
        this.returnIds = returnIds;
        this.cursor = cursor;
        this.limit = limit;
    }

    public List<String> returnIds() {
        return this.returnIds;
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
        if (!(obj instanceof ReturnGetRequest)) {
            return false;
        }
        ReturnGetRequest other = (ReturnGetRequest) obj;
        return java.util.Objects.equals(this.returnIds, other.returnIds)
                && java.util.Objects.equals(this.cursor, other.cursor)
                && java.util.Objects.equals(this.limit, other.limit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.returnIds, this.cursor, this.limit);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnGetRequest[")
                .append("returnIds=").append(this.returnIds)
                .append(", cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("300");

    public void validate() {
        if (returnIds == null) {
            throw new IllegalArgumentException("ReturnGetRequest.returnIds is required");
        }
        if (returnIds != null && returnIds.size() < 1) {
            throw new IllegalArgumentException("returnIds minItems 1");
        }
        if (returnIds != null && returnIds.size() > 1000) {
            throw new IllegalArgumentException("returnIds maxItems 1000");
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

        private List<String> returnIds;
        private String cursor;
        private Long limit;

        public Builder returnIds(List<String> value) {
            this.returnIds = value;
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

        public ReturnGetRequest build() {
            return new ReturnGetRequest(returnIds, cursor, limit);
        }
    }
}
