package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class UnitsProposalResultsRequest {

    @JsonProperty("filter")
    private final UnitsProposalResultsRequestFilter filter;
    @JsonProperty("pagination")
    private final UnitsProposalResultsPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UnitsProposalResultsRequest(@JsonProperty("filter") UnitsProposalResultsRequestFilter filter,
            @JsonProperty("pagination") UnitsProposalResultsPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public UnitsProposalResultsRequestFilter filter() {
        return this.filter;
    }

    public UnitsProposalResultsPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnitsProposalResultsRequest)) {
            return false;
        }
        UnitsProposalResultsRequest other = (UnitsProposalResultsRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("UnitsProposalResultsRequest[")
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

        private UnitsProposalResultsRequestFilter filter;
        private UnitsProposalResultsPagination pagination;

        public Builder filter(UnitsProposalResultsRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(UnitsProposalResultsPagination value) {
            this.pagination = value;
            return this;
        }

        public UnitsProposalResultsRequest build() {
            return new UnitsProposalResultsRequest(filter, pagination);
        }
    }
}
