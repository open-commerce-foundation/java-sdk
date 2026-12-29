package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesRevokeRequest {

    @JsonProperty("attribute_set_proposal_id")
    private final String attributeSetProposalId;
    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("revoke_request_key")
    private final String revokeRequestKey;
    @JsonProperty("revoke_reason")
    private final String revokeReason;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesRevokeRequest(@JsonProperty("attribute_set_proposal_id") String attributeSetProposalId,
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("revoke_request_key") String revokeRequestKey,
            @JsonProperty("revoke_reason") String revokeReason) {
        this.attributeSetProposalId = attributeSetProposalId;
        this.requestKey = requestKey;
        this.revokeRequestKey = revokeRequestKey;
        this.revokeReason = revokeReason;
    }

    public String attributeSetProposalId() {
        return this.attributeSetProposalId;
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
        if (!(obj instanceof AttributesRevokeRequest)) {
            return false;
        }
        AttributesRevokeRequest other = (AttributesRevokeRequest) obj;
        return java.util.Objects.equals(this.attributeSetProposalId, other.attributeSetProposalId)
                && java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.revokeRequestKey, other.revokeRequestKey)
                && java.util.Objects.equals(this.revokeReason, other.revokeReason);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.attributeSetProposalId, this.requestKey, this.revokeRequestKey,
                this.revokeReason);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesRevokeRequest[")
                .append("attributeSetProposalId=").append(this.attributeSetProposalId)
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

        private String attributeSetProposalId;
        private String requestKey;
        private String revokeRequestKey;
        private String revokeReason;

        public Builder attributeSetProposalId(String value) {
            this.attributeSetProposalId = value;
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

        public AttributesRevokeRequest build() {
            return new AttributesRevokeRequest(attributeSetProposalId, requestKey, revokeRequestKey,
                    revokeReason);
        }
    }
}
