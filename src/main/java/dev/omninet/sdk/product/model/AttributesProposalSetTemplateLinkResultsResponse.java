package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalSetTemplateLinkResultsResponse {

    @JsonProperty("results")
    private final List<AttributesProposalSetTemplateLinkResultsProposalResult> results;
    @JsonProperty("pagination")
    private final AttributesProposalSetTemplateLinkResultsPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalSetTemplateLinkResultsResponse(
            @JsonProperty("results") List<AttributesProposalSetTemplateLinkResultsProposalResult> results,
            @JsonProperty("pagination") AttributesProposalSetTemplateLinkResultsPaginationResult pagination) {
        this.results = results;
        this.pagination = pagination;
    }

    public List<AttributesProposalSetTemplateLinkResultsProposalResult> results() {
        return this.results;
    }

    public AttributesProposalSetTemplateLinkResultsPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalSetTemplateLinkResultsResponse)) {
            return false;
        }
        AttributesProposalSetTemplateLinkResultsResponse other = (AttributesProposalSetTemplateLinkResultsResponse) obj;
        return java.util.Objects.equals(this.results, other.results)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.results, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalSetTemplateLinkResultsResponse[")
                .append("results=").append(this.results)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (results == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResultsResponse.results is required");
        }
        if (results != null) {
            for (var item2 : results) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResultsResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<AttributesProposalSetTemplateLinkResultsProposalResult> results;
        private AttributesProposalSetTemplateLinkResultsPaginationResult pagination;

        public Builder results(List<AttributesProposalSetTemplateLinkResultsProposalResult> value) {
            this.results = value;
            return this;
        }

        public Builder pagination(AttributesProposalSetTemplateLinkResultsPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public AttributesProposalSetTemplateLinkResultsResponse build() {
            return new AttributesProposalSetTemplateLinkResultsResponse(results, pagination);
        }
    }
}
