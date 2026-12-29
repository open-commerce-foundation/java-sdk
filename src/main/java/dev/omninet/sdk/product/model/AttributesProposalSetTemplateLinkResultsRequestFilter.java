package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalSetTemplateLinkResultsRequestFilter {

    @JsonProperty("proposal_status")
    private final AttributesProposalSetTemplateLinkResultsProposalStatus proposalStatus;
    @JsonProperty("attribute_set_template_link_proposal_ids")
    private final List<String> attributeSetTemplateLinkProposalIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalSetTemplateLinkResultsRequestFilter(
            @JsonProperty("proposal_status") AttributesProposalSetTemplateLinkResultsProposalStatus proposalStatus,
            @JsonProperty("attribute_set_template_link_proposal_ids") List<String> attributeSetTemplateLinkProposalIds) {
        this.proposalStatus = proposalStatus;
        this.attributeSetTemplateLinkProposalIds = attributeSetTemplateLinkProposalIds;
    }

    public AttributesProposalSetTemplateLinkResultsProposalStatus proposalStatus() {
        return this.proposalStatus;
    }

    public List<String> attributeSetTemplateLinkProposalIds() {
        return this.attributeSetTemplateLinkProposalIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalSetTemplateLinkResultsRequestFilter)) {
            return false;
        }
        AttributesProposalSetTemplateLinkResultsRequestFilter other = (AttributesProposalSetTemplateLinkResultsRequestFilter) obj;
        return java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.attributeSetTemplateLinkProposalIds,
                        other.attributeSetTemplateLinkProposalIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.proposalStatus, this.attributeSetTemplateLinkProposalIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalSetTemplateLinkResultsRequestFilter[")
                .append("proposalStatus=").append(this.proposalStatus)
                .append(", attributeSetTemplateLinkProposalIds=")
                .append(this.attributeSetTemplateLinkProposalIds)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private AttributesProposalSetTemplateLinkResultsProposalStatus proposalStatus;
        private List<String> attributeSetTemplateLinkProposalIds;

        public Builder proposalStatus(AttributesProposalSetTemplateLinkResultsProposalStatus value) {
            this.proposalStatus = value;
            return this;
        }

        public Builder attributeSetTemplateLinkProposalIds(List<String> value) {
            this.attributeSetTemplateLinkProposalIds = value;
            return this;
        }

        public AttributesProposalSetTemplateLinkResultsRequestFilter build() {
            return new AttributesProposalSetTemplateLinkResultsRequestFilter(proposalStatus,
                    attributeSetTemplateLinkProposalIds);
        }
    }
}
