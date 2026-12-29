package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsAddResultsRequestFilter {

    @JsonProperty("proposal_status")
    private final BrandsAddResultsProposalStatus proposalStatus;
    @JsonProperty("brand_add_proposal_ids")
    private final List<String> brandAddProposalIds;
    @JsonProperty("request_keys")
    private final List<String> requestKeys;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsAddResultsRequestFilter(
            @JsonProperty("proposal_status") BrandsAddResultsProposalStatus proposalStatus,
            @JsonProperty("brand_add_proposal_ids") List<String> brandAddProposalIds,
            @JsonProperty("request_keys") List<String> requestKeys) {
        this.proposalStatus = proposalStatus;
        this.brandAddProposalIds = brandAddProposalIds;
        this.requestKeys = requestKeys;
    }

    public BrandsAddResultsProposalStatus proposalStatus() {
        return this.proposalStatus;
    }

    public List<String> brandAddProposalIds() {
        return this.brandAddProposalIds;
    }

    public List<String> requestKeys() {
        return this.requestKeys;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrandsAddResultsRequestFilter)) {
            return false;
        }
        BrandsAddResultsRequestFilter other = (BrandsAddResultsRequestFilter) obj;
        return java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.brandAddProposalIds, other.brandAddProposalIds)
                && java.util.Objects.equals(this.requestKeys, other.requestKeys);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.proposalStatus, this.brandAddProposalIds, this.requestKeys);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsAddResultsRequestFilter[")
                .append("proposalStatus=").append(this.proposalStatus)
                .append(", brandAddProposalIds=").append(this.brandAddProposalIds)
                .append(", requestKeys=").append(this.requestKeys)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private BrandsAddResultsProposalStatus proposalStatus;
        private List<String> brandAddProposalIds;
        private List<String> requestKeys;

        public Builder proposalStatus(BrandsAddResultsProposalStatus value) {
            this.proposalStatus = value;
            return this;
        }

        public Builder brandAddProposalIds(List<String> value) {
            this.brandAddProposalIds = value;
            return this;
        }

        public Builder requestKeys(List<String> value) {
            this.requestKeys = value;
            return this;
        }

        public BrandsAddResultsRequestFilter build() {
            return new BrandsAddResultsRequestFilter(proposalStatus, brandAddProposalIds, requestKeys);
        }
    }
}
