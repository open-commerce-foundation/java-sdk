package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class UnitsRevokeResponse {

    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("unit_add_proposal_id")
    private final String unitAddProposalId;
    @JsonProperty("proposal_status")
    private final UnitsRevokeProposalStatus proposalStatus;
    @JsonProperty("revoked_at")
    private final OffsetDateTime revokedAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;
    @JsonProperty("error")
    private final UnitsRevokeError error;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UnitsRevokeResponse(@JsonProperty("unit_add_proposal_id") String unitAddProposalId,
            @JsonProperty("proposal_status") UnitsRevokeProposalStatus proposalStatus,
            @JsonProperty("revoked_at") OffsetDateTime revokedAt,
            @JsonProperty("idempotent") Boolean idempotent,
            @JsonProperty("error") UnitsRevokeError error) {
        this.unitAddProposalId = unitAddProposalId;
        this.proposalStatus = proposalStatus;
        this.revokedAt = revokedAt;
        this.idempotent = idempotent;
        this.error = error;
    }

    public String unitAddProposalId() {
        return this.unitAddProposalId;
    }

    public UnitsRevokeProposalStatus proposalStatus() {
        return this.proposalStatus;
    }

    public OffsetDateTime revokedAt() {
        return this.revokedAt;
    }

    public Boolean idempotent() {
        return this.idempotent;
    }

    public UnitsRevokeError error() {
        return this.error;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnitsRevokeResponse)) {
            return false;
        }
        UnitsRevokeResponse other = (UnitsRevokeResponse) obj;
        return java.util.Objects.equals(this.unitAddProposalId, other.unitAddProposalId)
                && java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.revokedAt, other.revokedAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent)
                && java.util.Objects.equals(this.error, other.error);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.unitAddProposalId, this.proposalStatus, this.revokedAt,
                this.idempotent, this.error);
    }

    @Override
    public String toString() {
        return new StringBuilder("UnitsRevokeResponse[")
                .append("unitAddProposalId=").append(this.unitAddProposalId)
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

        private String unitAddProposalId;
        private UnitsRevokeProposalStatus proposalStatus;
        private OffsetDateTime revokedAt;
        private Boolean idempotent;
        private UnitsRevokeError error;

        public Builder unitAddProposalId(String value) {
            this.unitAddProposalId = value;
            return this;
        }

        public Builder proposalStatus(UnitsRevokeProposalStatus value) {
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

        public Builder error(UnitsRevokeError value) {
            this.error = value;
            return this;
        }

        public UnitsRevokeResponse build() {
            return new UnitsRevokeResponse(unitAddProposalId, proposalStatus, revokedAt, idempotent, error);
        }
    }
}
