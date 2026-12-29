package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalListResponse {

    @JsonProperty("proposals")
    private final List<AttributesProposalListAttributeProposalItem> proposals;
    @JsonProperty("pagination")
    private final AttributesProposalListPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalListResponse(
            @JsonProperty("proposals") List<AttributesProposalListAttributeProposalItem> proposals,
            @JsonProperty("pagination") AttributesProposalListPaginationResult pagination) {
        this.proposals = proposals;
        this.pagination = pagination;
    }

    public List<AttributesProposalListAttributeProposalItem> proposals() {
        return this.proposals;
    }

    public AttributesProposalListPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalListResponse)) {
            return false;
        }
        AttributesProposalListResponse other = (AttributesProposalListResponse) obj;
        return java.util.Objects.equals(this.proposals, other.proposals)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.proposals, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalListResponse[")
                .append("proposals=").append(this.proposals)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (proposals == null) {
            throw new IllegalArgumentException("AttributesProposalListResponse.proposals is required");
        }
        if (proposals != null) {
            for (var item2 : proposals) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException("AttributesProposalListResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<AttributesProposalListAttributeProposalItem> proposals;
        private AttributesProposalListPaginationResult pagination;

        public Builder proposals(List<AttributesProposalListAttributeProposalItem> value) {
            this.proposals = value;
            return this;
        }

        public Builder pagination(AttributesProposalListPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public AttributesProposalListResponse build() {
            return new AttributesProposalListResponse(proposals, pagination);
        }
    }
}
