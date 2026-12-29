package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalSetTemplateLinkResultsPagination {

    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Long limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalSetTemplateLinkResultsPagination(@JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Long limit) {
        this.cursor = cursor;
        this.limit = limit;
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
        if (!(obj instanceof AttributesProposalSetTemplateLinkResultsPagination)) {
            return false;
        }
        AttributesProposalSetTemplateLinkResultsPagination other = (AttributesProposalSetTemplateLinkResultsPagination) obj;
        return java.util.Objects.equals(this.cursor, other.cursor)
                && java.util.Objects.equals(this.limit, other.limit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.cursor, this.limit);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalSetTemplateLinkResultsPagination[")
                .append("cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("1000");

    public void validate() {
        if (limit == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResultsPagination.limit is required");
        }
        if (limit != null && BigDecimal.valueOf(limit.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("limit minimum 1");
        }
        if (limit != null && BigDecimal.valueOf(limit.longValue()).compareTo(BOUND_1) > 0) {
            throw new IllegalArgumentException("limit maximum 1000");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String cursor;
        private Long limit;

        public Builder cursor(String value) {
            this.cursor = value;
            return this;
        }

        public Builder limit(Long value) {
            this.limit = value;
            return this;
        }

        public AttributesProposalSetTemplateLinkResultsPagination build() {
            return new AttributesProposalSetTemplateLinkResultsPagination(cursor, limit);
        }
    }
}
