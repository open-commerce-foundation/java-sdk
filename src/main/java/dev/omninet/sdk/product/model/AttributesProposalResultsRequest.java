package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalResultsRequest {

    @JsonProperty("filter")
    private final AttributesProposalResultsRequestFilter filter;
    @JsonProperty("pagination")
    private final AttributesProposalResultsPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalResultsRequest(
            @JsonProperty("filter") AttributesProposalResultsRequestFilter filter,
            @JsonProperty("pagination") AttributesProposalResultsPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public AttributesProposalResultsRequestFilter filter() {
        return this.filter;
    }

    public AttributesProposalResultsPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalResultsRequest)) {
            return false;
        }
        AttributesProposalResultsRequest other = (AttributesProposalResultsRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalResultsRequest[")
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

        private AttributesProposalResultsRequestFilter filter;
        private AttributesProposalResultsPagination pagination;

        public Builder filter(AttributesProposalResultsRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(AttributesProposalResultsPagination value) {
            this.pagination = value;
            return this;
        }

        public AttributesProposalResultsRequest build() {
            return new AttributesProposalResultsRequest(filter, pagination);
        }
    }
}
