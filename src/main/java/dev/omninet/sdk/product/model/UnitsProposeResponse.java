package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class UnitsProposeResponse {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("unit_add_proposal_id")
    private final String unitAddProposalId;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UnitsProposeResponse(@JsonProperty("request_key") String requestKey,
            @JsonProperty("unit_add_proposal_id") String unitAddProposalId,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("idempotent") Boolean idempotent) {
        this.requestKey = requestKey;
        this.unitAddProposalId = unitAddProposalId;
        this.createdAt = createdAt;
        this.idempotent = idempotent;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String unitAddProposalId() {
        return this.unitAddProposalId;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public Boolean idempotent() {
        return this.idempotent;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnitsProposeResponse)) {
            return false;
        }
        UnitsProposeResponse other = (UnitsProposeResponse) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.unitAddProposalId, other.unitAddProposalId)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.unitAddProposalId, this.createdAt,
                this.idempotent);
    }

    @Override
    public String toString() {
        return new StringBuilder("UnitsProposeResponse[")
                .append("requestKey=").append(this.requestKey)
                .append(", unitAddProposalId=").append(this.unitAddProposalId)
                .append(", createdAt=").append(this.createdAt)
                .append(", idempotent=").append(this.idempotent)
                .append(']').toString();
    }

    public void validate() {
        if (unitAddProposalId == null) {
            throw new IllegalArgumentException("UnitsProposeResponse.unitAddProposalId is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("UnitsProposeResponse.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String unitAddProposalId;
        private OffsetDateTime createdAt;
        private Boolean idempotent;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder unitAddProposalId(String value) {
            this.unitAddProposalId = value;
            return this;
        }

        public Builder createdAt(OffsetDateTime value) {
            this.createdAt = value;
            return this;
        }

        public Builder idempotent(Boolean value) {
            this.idempotent = value;
            return this;
        }

        public UnitsProposeResponse build() {
            return new UnitsProposeResponse(requestKey, unitAddProposalId, createdAt, idempotent);
        }
    }
}
