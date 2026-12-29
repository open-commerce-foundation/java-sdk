package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalSetTemplateLinkResultsProposalResult {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("attribute_set_template_link_proposal_id")
    private final String attributeSetTemplateLinkProposalId;
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("attribute_id")
    private final String attributeId;
    @JsonProperty("operationType")
    private final AttributesProposalSetTemplateLinkResultsProposalResultOperationTypeValue operationType;
    @JsonProperty("category_ids")
    private final List<String> categoryIds;
    @JsonProperty("justification")
    private final String justification;
    @JsonProperty("proposal_status")
    private final AttributesProposalSetTemplateLinkResultsProposalStatus proposalStatus;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("reviewed_at")
    private final OffsetDateTime reviewedAt;
    @JsonProperty("reject_reason")
    private final AttributesProposalSetTemplateLinkResultsRejectReason rejectReason;
    @JsonProperty("reject_comment")
    private final String rejectComment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalSetTemplateLinkResultsProposalResult(
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("attribute_set_template_link_proposal_id") String attributeSetTemplateLinkProposalId,
            @JsonProperty("attribute_id") String attributeId,
            @JsonProperty("operationType") AttributesProposalSetTemplateLinkResultsProposalResultOperationTypeValue operationType,
            @JsonProperty("category_ids") List<String> categoryIds,
            @JsonProperty("justification") String justification,
            @JsonProperty("proposal_status") AttributesProposalSetTemplateLinkResultsProposalStatus proposalStatus,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("reviewed_at") OffsetDateTime reviewedAt,
            @JsonProperty("reject_reason") AttributesProposalSetTemplateLinkResultsRejectReason rejectReason,
            @JsonProperty("reject_comment") String rejectComment) {
        this.requestKey = requestKey;
        this.attributeSetTemplateLinkProposalId = attributeSetTemplateLinkProposalId;
        this.attributeId = attributeId;
        this.operationType = operationType;
        this.categoryIds = categoryIds;
        this.justification = justification;
        this.proposalStatus = proposalStatus;
        this.createdAt = createdAt;
        this.reviewedAt = reviewedAt;
        this.rejectReason = rejectReason;
        this.rejectComment = rejectComment;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String attributeSetTemplateLinkProposalId() {
        return this.attributeSetTemplateLinkProposalId;
    }

    public String attributeId() {
        return this.attributeId;
    }

    public AttributesProposalSetTemplateLinkResultsProposalResultOperationTypeValue operationType() {
        return this.operationType;
    }

    public List<String> categoryIds() {
        return this.categoryIds;
    }

    public String justification() {
        return this.justification;
    }

    public AttributesProposalSetTemplateLinkResultsProposalStatus proposalStatus() {
        return this.proposalStatus;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public OffsetDateTime reviewedAt() {
        return this.reviewedAt;
    }

    public AttributesProposalSetTemplateLinkResultsRejectReason rejectReason() {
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
        if (!(obj instanceof AttributesProposalSetTemplateLinkResultsProposalResult)) {
            return false;
        }
        AttributesProposalSetTemplateLinkResultsProposalResult other = (AttributesProposalSetTemplateLinkResultsProposalResult) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.attributeSetTemplateLinkProposalId,
                        other.attributeSetTemplateLinkProposalId)
                && java.util.Objects.equals(this.attributeId, other.attributeId)
                && java.util.Objects.equals(this.operationType, other.operationType)
                && java.util.Objects.equals(this.categoryIds, other.categoryIds)
                && java.util.Objects.equals(this.justification, other.justification)
                && java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.reviewedAt, other.reviewedAt)
                && java.util.Objects.equals(this.rejectReason, other.rejectReason)
                && java.util.Objects.equals(this.rejectComment, other.rejectComment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.attributeSetTemplateLinkProposalId,
                this.attributeId, this.operationType, this.categoryIds, this.justification,
                this.proposalStatus, this.createdAt, this.reviewedAt, this.rejectReason, this.rejectComment);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalSetTemplateLinkResultsProposalResult[")
                .append("requestKey=").append(this.requestKey)
                .append(", attributeSetTemplateLinkProposalId=")
                .append(this.attributeSetTemplateLinkProposalId)
                .append(", attributeId=").append(this.attributeId)
                .append(", operationType=").append(this.operationType)
                .append(", categoryIds=").append(this.categoryIds)
                .append(", justification=").append(this.justification)
                .append(", proposalStatus=").append(this.proposalStatus)
                .append(", createdAt=").append(this.createdAt)
                .append(", reviewedAt=").append(this.reviewedAt)
                .append(", rejectReason=").append(this.rejectReason)
                .append(", rejectComment=").append(this.rejectComment)
                .append(']').toString();
    }

    public void validate() {
        if (attributeSetTemplateLinkProposalId == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResultsProposalResult.attributeSetTemplateLinkProposalId is required");
        }

        if (operationType == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResultsProposalResult.operationType is required");
        }

        if (categoryIds == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResultsProposalResult.categoryIds is required");
        }

        if (justification == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResultsProposalResult.justification is required");
        }

        if (proposalStatus == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResultsProposalResult.proposalStatus is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkResultsProposalResult.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String attributeSetTemplateLinkProposalId;
        private String attributeId;
        private AttributesProposalSetTemplateLinkResultsProposalResultOperationTypeValue operationType;
        private List<String> categoryIds;
        private String justification;
        private AttributesProposalSetTemplateLinkResultsProposalStatus proposalStatus;
        private OffsetDateTime createdAt;
        private OffsetDateTime reviewedAt;
        private AttributesProposalSetTemplateLinkResultsRejectReason rejectReason;
        private String rejectComment;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder attributeSetTemplateLinkProposalId(String value) {
            this.attributeSetTemplateLinkProposalId = value;
            return this;
        }

        public Builder attributeId(String value) {
            this.attributeId = value;
            return this;
        }

        public Builder operationType(
                AttributesProposalSetTemplateLinkResultsProposalResultOperationTypeValue value) {
            this.operationType = value;
            return this;
        }

        public Builder categoryIds(List<String> value) {
            this.categoryIds = value;
            return this;
        }

        public Builder justification(String value) {
            this.justification = value;
            return this;
        }

        public Builder proposalStatus(AttributesProposalSetTemplateLinkResultsProposalStatus value) {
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

        public Builder rejectReason(AttributesProposalSetTemplateLinkResultsRejectReason value) {
            this.rejectReason = value;
            return this;
        }

        public Builder rejectComment(String value) {
            this.rejectComment = value;
            return this;
        }

        public AttributesProposalSetTemplateLinkResultsProposalResult build() {
            return new AttributesProposalSetTemplateLinkResultsProposalResult(requestKey,
                    attributeSetTemplateLinkProposalId, attributeId, operationType, categoryIds,
                    justification, proposalStatus, createdAt, reviewedAt, rejectReason, rejectComment);
        }
    }
}
