package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesRevokeResponse {

    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("attribute_set_proposal_id")
    private final String attributeSetProposalId;
    @JsonProperty("proposal_status")
    private final AttributesRevokeProposalStatus proposalStatus;
    @JsonProperty("revoked_at")
    private final OffsetDateTime revokedAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;
    @JsonProperty("error")
    private final AttributesRevokeError error;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesRevokeResponse(@JsonProperty("attribute_set_proposal_id") String attributeSetProposalId,
            @JsonProperty("proposal_status") AttributesRevokeProposalStatus proposalStatus,
            @JsonProperty("revoked_at") OffsetDateTime revokedAt,
            @JsonProperty("idempotent") Boolean idempotent,
            @JsonProperty("error") AttributesRevokeError error) {
        this.attributeSetProposalId = attributeSetProposalId;
        this.proposalStatus = proposalStatus;
        this.revokedAt = revokedAt;
        this.idempotent = idempotent;
        this.error = error;
    }

    public String attributeSetProposalId() {
        return this.attributeSetProposalId;
    }

    public AttributesRevokeProposalStatus proposalStatus() {
        return this.proposalStatus;
    }

    public OffsetDateTime revokedAt() {
        return this.revokedAt;
    }

    public Boolean idempotent() {
        return this.idempotent;
    }

    public AttributesRevokeError error() {
        return this.error;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesRevokeResponse)) {
            return false;
        }
        AttributesRevokeResponse other = (AttributesRevokeResponse) obj;
        return java.util.Objects.equals(this.attributeSetProposalId, other.attributeSetProposalId)
                && java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.revokedAt, other.revokedAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent)
                && java.util.Objects.equals(this.error, other.error);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.attributeSetProposalId, this.proposalStatus, this.revokedAt,
                this.idempotent, this.error);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesRevokeResponse[")
                .append("attributeSetProposalId=").append(this.attributeSetProposalId)
                .append(", proposalStatus=").append(this.proposalStatus)
                .append(", revokedAt=").append(this.revokedAt)
                .append(", idempotent=").append(this.idempotent)
                .append(", error=").append(this.error)
                .append(']').toString();
    }

    public void validate() {
        if (error != null) {
            error.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String attributeSetProposalId;
        private AttributesRevokeProposalStatus proposalStatus;
        private OffsetDateTime revokedAt;
        private Boolean idempotent;
        private AttributesRevokeError error;

        public Builder attributeSetProposalId(String value) {
            this.attributeSetProposalId = value;
            return this;
        }

        public Builder proposalStatus(AttributesRevokeProposalStatus value) {
            this.proposalStatus = value;
            return this;
        }

        public Builder revokedAt(OffsetDateTime value) {
            this.revokedAt = value;
            return this;
        }

        public Builder idempotent(Boolean value) {
            this.idempotent = value;
            return this;
        }

        public Builder error(AttributesRevokeError value) {
            this.error = value;
            return this;
        }

        public AttributesRevokeResponse build() {
            return new AttributesRevokeResponse(attributeSetProposalId, proposalStatus, revokedAt, idempotent,
                    error);
        }
    }
}
