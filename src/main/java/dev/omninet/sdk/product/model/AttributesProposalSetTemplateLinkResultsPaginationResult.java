package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalSetTemplateLinkResultsPaginationResult {

    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("has_next")
    private final Boolean hasNext;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalSetTemplateLinkResultsPaginationResult(
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("has_next") Boolean hasNext,
            @JsonProperty("total") Long total) {
        this.nextCursor = nextCursor;
        this.hasNext = hasNext;
        this.total = total;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Boolean hasNext() {
        return this.hasNext;
    }

    public Long total() {
        return this.total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalSetTemplateLinkResultsPaginationResult)) {
            return false;
        }
        AttributesProposalSetTemplateLinkResultsPaginationResult other = (AttributesProposalSetTemplateLinkResultsPaginationResult) obj;
        return java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.hasNext, other.hasNext)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.nextCursor, this.hasNext, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalSetTemplateLinkResultsPaginationResult[")
                .append("nextCursor=").append(this.nextCursor)
                .append(", hasNext=").append(this.hasNext)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");

    public void validate() {
        if (hasNext == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResultsPaginationResult.hasNext is required");
        }

        if (total != null && BigDecimal.valueOf(total.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("total minimum 0");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String nextCursor;
        private Boolean hasNext;
        private Long total;

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder hasNext(Boolean value) {
            this.hasNext = value;
            return this;
        }

        public Builder total(Long value) {
            this.total = value;
            return this;
        }

        public AttributesProposalSetTemplateLinkResultsPaginationResult build() {
            return new AttributesProposalSetTemplateLinkResultsPaginationResult(nextCursor, hasNext, total);
        }
    }
}
