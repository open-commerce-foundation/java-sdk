package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class UnitsProposalResultsUnitProposalResult {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("unit_add_proposal_id")
    private final String unitAddProposalId;
    @JsonProperty("proposal_status")
    private final UnitsProposalResultsProposalStatus proposalStatus;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("reviewed_at")
    private final OffsetDateTime reviewedAt;
    @JsonProperty("reject_reason")
    private final UnitsProposalResultsUnitRejectReason rejectReason;
    @JsonProperty("reject_comment")
    private final String rejectComment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UnitsProposalResultsUnitProposalResult(@JsonProperty("request_key") String requestKey,
            @JsonProperty("unit_add_proposal_id") String unitAddProposalId,
            @JsonProperty("proposal_status") UnitsProposalResultsProposalStatus proposalStatus,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("reviewed_at") OffsetDateTime reviewedAt,
            @JsonProperty("reject_reason") UnitsProposalResultsUnitRejectReason rejectReason,
            @JsonProperty("reject_comment") String rejectComment) {
        this.requestKey = requestKey;
        this.unitAddProposalId = unitAddProposalId;
        this.proposalStatus = proposalStatus;
        this.createdAt = createdAt;
        this.reviewedAt = reviewedAt;
        this.rejectReason = rejectReason;
        this.rejectComment = rejectComment;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String unitAddProposalId() {
        return this.unitAddProposalId;
    }

    public UnitsProposalResultsProposalStatus proposalStatus() {
        return this.proposalStatus;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public OffsetDateTime reviewedAt() {
        return this.reviewedAt;
    }

    public UnitsProposalResultsUnitRejectReason rejectReason() {
        return this.rejectReason;
    }

    public String rejectComment() {
        return this.rejectComment;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnitsProposalResultsUnitProposalResult)) {
            return false;
        }
        UnitsProposalResultsUnitProposalResult other = (UnitsProposalResultsUnitProposalResult) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.unitAddProposalId, other.unitAddProposalId)
                && java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.reviewedAt, other.reviewedAt)
                && java.util.Objects.equals(this.rejectReason, other.rejectReason)
                && java.util.Objects.equals(this.rejectComment, other.rejectComment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.unitAddProposalId, this.proposalStatus,
                this.createdAt, this.reviewedAt, this.rejectReason, this.rejectComment);
    }

    @Override
    public String toString() {
        return new StringBuilder("UnitsProposalResultsUnitProposalResult[")
                .append("requestKey=").append(this.requestKey)
                .append(", unitAddProposalId=").append(this.unitAddProposalId)
                .append(", proposalStatus=").append(this.proposalStatus)
                .append(", createdAt=").append(this.createdAt)
                .append(", reviewedAt=").append(this.reviewedAt)
                .append(", rejectReason=").append(this.rejectReason)
                .append(", rejectComment=").append(this.rejectComment)
                .append(']').toString();
    }

    public void validate() {
        if (unitAddProposalId == null) {
            throw new IllegalArgumentException(
                    "UnitsProposalResultsUnitProposalResult.unitAddProposalId is required");
        }

        if (proposalStatus == null) {
            throw new IllegalArgumentException(
                    "UnitsProposalResultsUnitProposalResult.proposalStatus is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException(
                    "UnitsProposalResultsUnitProposalResult.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String unitAddProposalId;
        private UnitsProposalResultsProposalStatus proposalStatus;
        private OffsetDateTime createdAt;
        private OffsetDateTime reviewedAt;
        private UnitsProposalResultsUnitRejectReason rejectReason;
        private String rejectComment;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder unitAddProposalId(String value) {
            this.unitAddProposalId = value;
            return this;
        }

        public Builder proposalStatus(UnitsProposalResultsProposalStatus value) {
            this.proposalStatus = value;
            return this;
        }

        public Builder createdAt(OffsetDateTime value) {
            this.createdAt = value;
            return this;
        }

        public Builder reviewedAt(OffsetDateTime value) {
            this.reviewedAt = value;
            return this;
        }

        public Builder rejectReason(UnitsProposalResultsUnitRejectReason value) {
            this.rejectReason = value;
            return this;
        }

        public Builder rejectComment(String value) {
            this.rejectComment = value;
            return this;
        }

        public UnitsProposalResultsUnitProposalResult build() {
            return new UnitsProposalResultsUnitProposalResult(requestKey, unitAddProposalId, proposalStatus,
                    createdAt, reviewedAt, rejectReason, rejectComment);
        }
    }
}
