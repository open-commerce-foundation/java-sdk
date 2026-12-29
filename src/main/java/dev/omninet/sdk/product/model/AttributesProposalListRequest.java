package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalListRequest {

    @JsonProperty("filter")
    private final AttributesProposalListRequestFilter filter;
    @JsonProperty("pagination")
    private final AttributesProposalListPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalListRequest(@JsonProperty("filter") AttributesProposalListRequestFilter filter,
            @JsonProperty("pagination") AttributesProposalListPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public AttributesProposalListRequestFilter filter() {
        return this.filter;
    }

    public AttributesProposalListPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalListRequest)) {
            return false;
        }
        AttributesProposalListRequest other = (AttributesProposalListRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalListRequest[")
                .append("filter=").append(this.filter)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (filter != null) {
            filter.validate();
        }

        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private AttributesProposalListRequestFilter filter;
        private AttributesProposalListPagination pagination;

        public Builder filter(AttributesProposalListRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(AttributesProposalListPagination value) {
            this.pagination = value;
            return this;
        }

        public AttributesProposalListRequest build() {
            return new AttributesProposalListRequest(filter, pagination);
        }
    }
}
