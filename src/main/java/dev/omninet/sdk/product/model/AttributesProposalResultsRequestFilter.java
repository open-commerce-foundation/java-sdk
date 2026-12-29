package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalResultsRequestFilter {

    @JsonProperty("proposal_status")
    private final AttributesProposalResultsProposalStatus proposalStatus;
    @JsonProperty("attribute_set_proposal_ids")
    private final List<String> attributeSetProposalIds;
    @JsonProperty("request_keys")
    private final List<String> requestKeys;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalResultsRequestFilter(
            @JsonProperty("proposal_status") AttributesProposalResultsProposalStatus proposalStatus,
            @JsonProperty("attribute_set_proposal_ids") List<String> attributeSetProposalIds,
            @JsonProperty("request_keys") List<String> requestKeys) {
        this.proposalStatus = proposalStatus;
        this.attributeSetProposalIds = attributeSetProposalIds;
        this.requestKeys = requestKeys;
    }

    public AttributesProposalResultsProposalStatus proposalStatus() {
        return this.proposalStatus;
    }

    public List<String> attributeSetProposalIds() {
        return this.attributeSetProposalIds;
    }

    public List<String> requestKeys() {
        return this.requestKeys;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalResultsRequestFilter)) {
            return false;
        }
        AttributesProposalResultsRequestFilter other = (AttributesProposalResultsRequestFilter) obj;
        return java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.attributeSetProposalIds, other.attributeSetProposalIds)
                && java.util.Objects.equals(this.requestKeys, other.requestKeys);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.proposalStatus, this.attributeSetProposalIds, this.requestKeys);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalResultsRequestFilter[")
                .append("proposalStatus=").append(this.proposalStatus)
                .append(", attributeSetProposalIds=").append(this.attributeSetProposalIds)
                .append(", requestKeys=").append(this.requestKeys)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private AttributesProposalResultsProposalStatus proposalStatus;
        private List<String> attributeSetProposalIds;
        private List<String> requestKeys;

        public Builder proposalStatus(AttributesProposalResultsProposalStatus value) {
            this.proposalStatus = value;
            return this;
        }

        public Builder attributeSetProposalIds(List<String> value) {
            this.attributeSetProposalIds = value;
            return this;
        }

        public Builder requestKeys(List<String> value) {
            this.requestKeys = value;
            return this;
        }

        public AttributesProposalResultsRequestFilter build() {
            return new AttributesProposalResultsRequestFilter(proposalStatus, attributeSetProposalIds,
                    requestKeys);
        }
    }
}
