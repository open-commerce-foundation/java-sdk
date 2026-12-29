package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalResultsResponse {

    @JsonProperty("results")
    private final List<AttributesProposalResultsAttributeProposalResult> results;
    @JsonProperty("pagination")
    private final AttributesProposalResultsPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalResultsResponse(
            @JsonProperty("results") List<AttributesProposalResultsAttributeProposalResult> results,
            @JsonProperty("pagination") AttributesProposalResultsPaginationResult pagination) {
        this.results = results;
        this.pagination = pagination;
    }

    public List<AttributesProposalResultsAttributeProposalResult> results() {
        return this.results;
    }

    public AttributesProposalResultsPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalResultsResponse)) {
            return false;
        }
        AttributesProposalResultsResponse other = (AttributesProposalResultsResponse) obj;
        return java.util.Objects.equals(this.results, other.results)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.results, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalResultsResponse[")
                .append("results=").append(this.results)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (results == null) {
            throw new IllegalArgumentException("AttributesProposalResultsResponse.results is required");
        }
        if (results != null) {
            for (var item2 : results) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException("AttributesProposalResultsResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<AttributesProposalResultsAttributeProposalResult> results;
        private AttributesProposalResultsPaginationResult pagination;

        public Builder results(List<AttributesProposalResultsAttributeProposalResult> value) {
            this.results = value;
            return this;
        }

        public Builder pagination(AttributesProposalResultsPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public AttributesProposalResultsResponse build() {
            return new AttributesProposalResultsResponse(results, pagination);
        }
    }
}
