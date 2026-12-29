package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsRevokeRequest {

    @JsonProperty("brand_add_proposal_id")
    private final String brandAddProposalId;
    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("revoke_request_key")
    private final String revokeRequestKey;
    @JsonProperty("revoke_reason")
    private final String revokeReason;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsRevokeRequest(@JsonProperty("brand_add_proposal_id") String brandAddProposalId,
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("revoke_request_key") String revokeRequestKey,
            @JsonProperty("revoke_reason") String revokeReason) {
        this.brandAddProposalId = brandAddProposalId;
        this.requestKey = requestKey;
        this.revokeRequestKey = revokeRequestKey;
        this.revokeReason = revokeReason;
    }

    public String brandAddProposalId() {
        return this.brandAddProposalId;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String revokeRequestKey() {
        return this.revokeRequestKey;
    }

    public String revokeReason() {
        return this.revokeReason;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrandsRevokeRequest)) {
            return false;
        }
        BrandsRevokeRequest other = (BrandsRevokeRequest) obj;
        return java.util.Objects.equals(this.brandAddProposalId, other.brandAddProposalId)
                && java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.revokeRequestKey, other.revokeRequestKey)
                && java.util.Objects.equals(this.revokeReason, other.revokeReason);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.brandAddProposalId, this.requestKey, this.revokeRequestKey,
                this.revokeReason);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsRevokeRequest[")
                .append("brandAddProposalId=").append(this.brandAddProposalId)
                .append(", requestKey=").append(this.requestKey)
                .append(", revokeRequestKey=").append(this.revokeRequestKey)
                .append(", revokeReason=").append(this.revokeReason)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String brandAddProposalId;
        private String requestKey;
        private String revokeRequestKey;
        private String revokeReason;

        public Builder brandAddProposalId(String value) {
            this.brandAddProposalId = value;
            return this;
        }

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder revokeRequestKey(String value) {
            this.revokeRequestKey = value;
            return this;
        }

        public Builder revokeReason(String value) {
            this.revokeReason = value;
            return this;
        }

        public BrandsRevokeRequest build() {
            return new BrandsRevokeRequest(brandAddProposalId, requestKey, revokeRequestKey, revokeReason);
        }
    }
}
