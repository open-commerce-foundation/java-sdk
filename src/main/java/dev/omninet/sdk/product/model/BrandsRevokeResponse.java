package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsRevokeResponse {

    @JsonProperty("brand_add_proposal_id")
    private final String brandAddProposalId;
    @JsonProperty("proposal_status")
    private final BrandsRevokeBrandStatus proposalStatus;
    @JsonProperty("revoked_at")
    private final OffsetDateTime revokedAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;
    @JsonProperty("error")
    private final BrandsRevokeError error;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsRevokeResponse(@JsonProperty("brand_add_proposal_id") String brandAddProposalId,
            @JsonProperty("proposal_status") BrandsRevokeBrandStatus proposalStatus,
            @JsonProperty("revoked_at") OffsetDateTime revokedAt,
            @JsonProperty("idempotent") Boolean idempotent,
            @JsonProperty("error") BrandsRevokeError error) {
        this.brandAddProposalId = brandAddProposalId;
        this.proposalStatus = proposalStatus;
        this.revokedAt = revokedAt;
        this.idempotent = idempotent;
        this.error = error;
    }

    public String brandAddProposalId() {
        return this.brandAddProposalId;
    }

    public BrandsRevokeBrandStatus proposalStatus() {
        return this.proposalStatus;
    }

    public OffsetDateTime revokedAt() {
        return this.revokedAt;
    }

    public Boolean idempotent() {
        return this.idempotent;
    }

    public BrandsRevokeError error() {
        return this.error;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrandsRevokeResponse)) {
            return false;
        }
        BrandsRevokeResponse other = (BrandsRevokeResponse) obj;
        return java.util.Objects.equals(this.brandAddProposalId, other.brandAddProposalId)
                && java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.revokedAt, other.revokedAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent)
                && java.util.Objects.equals(this.error, other.error);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.brandAddProposalId, this.proposalStatus, this.revokedAt,
                this.idempotent, this.error);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsRevokeResponse[")
                .append("brandAddProposalId=").append(this.brandAddProposalId)
                .append(", proposalStatus=").append(this.proposalStatus)
                .append(", revokedAt=").append(this.revokedAt)
                .append(", idempotent=").append(this.idempotent)
                .append(", error=").append(this.error)
                .append(']').toString();
    }

    public void validate() {
        if (brandAddProposalId == null) {
            throw new IllegalArgumentException("BrandsRevokeResponse.brandAddProposalId is required");
        }

        if (error != null) {
            error.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String brandAddProposalId;
        private BrandsRevokeBrandStatus proposalStatus;
        private OffsetDateTime revokedAt;
        private Boolean idempotent;
        private BrandsRevokeError error;

        public Builder brandAddProposalId(String value) {
            this.brandAddProposalId = value;
            return this;
        }

        public Builder proposalStatus(BrandsRevokeBrandStatus value) {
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

        public Builder error(BrandsRevokeError value) {
            this.error = value;
            return this;
        }

        public BrandsRevokeResponse build() {
            return new BrandsRevokeResponse(brandAddProposalId, proposalStatus, revokedAt, idempotent, error);
        }
    }
}
