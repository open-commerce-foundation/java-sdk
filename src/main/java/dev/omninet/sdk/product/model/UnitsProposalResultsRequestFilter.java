package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class UnitsProposalResultsRequestFilter {

    @JsonProperty("proposal_status")
    private final UnitsProposalResultsProposalStatus proposalStatus;
    @JsonProperty("request_keys")
    private final List<String> requestKeys;
    @JsonProperty("unit_add_proposal_ids")
    private final List<String> unitAddProposalIds;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UnitsProposalResultsRequestFilter(
            @JsonProperty("proposal_status") UnitsProposalResultsProposalStatus proposalStatus,
            @JsonProperty("request_keys") List<String> requestKeys,
            @JsonProperty("unit_add_proposal_ids") List<String> unitAddProposalIds) {
        this.proposalStatus = proposalStatus;
        this.requestKeys = requestKeys;
        this.unitAddProposalIds = unitAddProposalIds;
    }

    public UnitsProposalResultsProposalStatus proposalStatus() {
        return this.proposalStatus;
    }

    public List<String> requestKeys() {
        return this.requestKeys;
    }

    public List<String> unitAddProposalIds() {
        return this.unitAddProposalIds;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnitsProposalResultsRequestFilter)) {
            return false;
        }
        UnitsProposalResultsRequestFilter other = (UnitsProposalResultsRequestFilter) obj;
        return java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.requestKeys, other.requestKeys)
                && java.util.Objects.equals(this.unitAddProposalIds, other.unitAddProposalIds);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.proposalStatus, this.requestKeys, this.unitAddProposalIds);
    }

    @Override
    public String toString() {
        return new StringBuilder("UnitsProposalResultsRequestFilter[")
                .append("proposalStatus=").append(this.proposalStatus)
                .append(", requestKeys=").append(this.requestKeys)
                .append(", unitAddProposalIds=").append(this.unitAddProposalIds)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private UnitsProposalResultsProposalStatus proposalStatus;
        private List<String> requestKeys;
        private List<String> unitAddProposalIds;

        public Builder proposalStatus(UnitsProposalResultsProposalStatus value) {
            this.proposalStatus = value;
            return this;
        }

        public Builder requestKeys(List<String> value) {
            this.requestKeys = value;
            return this;
        }

        public Builder unitAddProposalIds(List<String> value) {
            this.unitAddProposalIds = value;
            return this;
        }

        public UnitsProposalResultsRequestFilter build() {
            return new UnitsProposalResultsRequestFilter(proposalStatus, requestKeys, unitAddProposalIds);
        }
    }
}
