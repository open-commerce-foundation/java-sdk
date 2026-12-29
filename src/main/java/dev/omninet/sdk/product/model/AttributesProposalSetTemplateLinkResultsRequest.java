package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalSetTemplateLinkResultsRequest {

    @JsonProperty("filter")
    private final AttributesProposalSetTemplateLinkResultsRequestFilter filter;
    @JsonProperty("pagination")
    private final AttributesProposalSetTemplateLinkResultsPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalSetTemplateLinkResultsRequest(
            @JsonProperty("filter") AttributesProposalSetTemplateLinkResultsRequestFilter filter,
            @JsonProperty("pagination") AttributesProposalSetTemplateLinkResultsPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public AttributesProposalSetTemplateLinkResultsRequestFilter filter() {
        return this.filter;
    }

    public AttributesProposalSetTemplateLinkResultsPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalSetTemplateLinkResultsRequest)) {
            return false;
        }
        AttributesProposalSetTemplateLinkResultsRequest other = (AttributesProposalSetTemplateLinkResultsRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalSetTemplateLinkResultsRequest[")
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

        private AttributesProposalSetTemplateLinkResultsRequestFilter filter;
        private AttributesProposalSetTemplateLinkResultsPagination pagination;

        public Builder filter(AttributesProposalSetTemplateLinkResultsRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(AttributesProposalSetTemplateLinkResultsPagination value) {
            this.pagination = value;
            return this;
        }

        public AttributesProposalSetTemplateLinkResultsRequest build() {
            return new AttributesProposalSetTemplateLinkResultsRequest(filter, pagination);
        }
    }
}
