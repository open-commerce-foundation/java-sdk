package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalListRequestFilter {

    @JsonProperty("proposal_status")
    private final AttributesProposalListProposalStatus proposalStatus;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalListRequestFilter(
            @JsonProperty("proposal_status") AttributesProposalListProposalStatus proposalStatus) {
        this.proposalStatus = proposalStatus;
    }

    public AttributesProposalListProposalStatus proposalStatus() {
        return this.proposalStatus;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalListRequestFilter)) {
            return false;
        }
        AttributesProposalListRequestFilter other = (AttributesProposalListRequestFilter) obj;
        return java.util.Objects.equals(this.proposalStatus, other.proposalStatus);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.proposalStatus);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalListRequestFilter[")
                .append("proposalStatus=").append(this.proposalStatus)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private AttributesProposalListProposalStatus proposalStatus;

        public Builder proposalStatus(AttributesProposalListProposalStatus value) {
            this.proposalStatus = value;
            return this;
        }

        public AttributesProposalListRequestFilter build() {
            return new AttributesProposalListRequestFilter(proposalStatus);
        }
    }
}
