package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalListAttributeProposalItem {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("attribute_set_proposal_id")
    private final String attributeSetProposalId;
    @JsonProperty("attribute")
    private final AttributesProposalListAttributeProposalPayload attribute;
    @JsonProperty("justification")
    private final String justification;
    @JsonProperty("proposal_status")
    private final AttributesProposalListProposalStatus proposalStatus;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("reviewed_at")
    private final OffsetDateTime reviewedAt;
    @JsonProperty("reject_reason")
    private final AttributesProposalListAttributeRejectReason rejectReason;
    @JsonProperty("reject_comment")
    private final String rejectComment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalListAttributeProposalItem(@JsonProperty("request_key") String requestKey,
            @JsonProperty("attribute_set_proposal_id") String attributeSetProposalId,
            @JsonProperty("attribute") AttributesProposalListAttributeProposalPayload attribute,
            @JsonProperty("justification") String justification,
            @JsonProperty("proposal_status") AttributesProposalListProposalStatus proposalStatus,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("reviewed_at") OffsetDateTime reviewedAt,
            @JsonProperty("reject_reason") AttributesProposalListAttributeRejectReason rejectReason,
            @JsonProperty("reject_comment") String rejectComment) {
        this.requestKey = requestKey;
        this.attributeSetProposalId = attributeSetProposalId;
        this.attribute = attribute;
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

    public String attributeSetProposalId() {
        return this.attributeSetProposalId;
    }

    public AttributesProposalListAttributeProposalPayload attribute() {
        return this.attribute;
    }

    public String justification() {
        return this.justification;
    }

    public AttributesProposalListProposalStatus proposalStatus() {
        return this.proposalStatus;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public OffsetDateTime reviewedAt() {
        return this.reviewedAt;
    }

    public AttributesProposalListAttributeRejectReason rejectReason() {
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
        if (!(obj instanceof AttributesProposalListAttributeProposalItem)) {
            return false;
        }
        AttributesProposalListAttributeProposalItem other = (AttributesProposalListAttributeProposalItem) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.attributeSetProposalId, other.attributeSetProposalId)
                && java.util.Objects.equals(this.attribute, other.attribute)
                && java.util.Objects.equals(this.justification, other.justification)
                && java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.reviewedAt, other.reviewedAt)
                && java.util.Objects.equals(this.rejectReason, other.rejectReason)
                && java.util.Objects.equals(this.rejectComment, other.rejectComment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.attributeSetProposalId, this.attribute,
                this.justification, this.proposalStatus, this.createdAt, this.reviewedAt, this.rejectReason,
                this.rejectComment);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalListAttributeProposalItem[")
                .append("requestKey=").append(this.requestKey)
                .append(", attributeSetProposalId=").append(this.attributeSetProposalId)
                .append(", attribute=").append(this.attribute)
                .append(", justification=").append(this.justification)
                .append(", proposalStatus=").append(this.proposalStatus)
                .append(", createdAt=").append(this.createdAt)
                .append(", reviewedAt=").append(this.reviewedAt)
                .append(", rejectReason=").append(this.rejectReason)
                .append(", rejectComment=").append(this.rejectComment)
                .append(']').toString();
    }

    public void validate() {
        if (attributeSetProposalId == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalListAttributeProposalItem.attributeSetProposalId is required");
        }

        if (attribute == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalListAttributeProposalItem.attribute is required");
        }
        if (attribute != null) {
            attribute.validate();
        }

        if (justification == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalListAttributeProposalItem.justification is required");
        }

        if (proposalStatus == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalListAttributeProposalItem.proposalStatus is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalListAttributeProposalItem.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String attributeSetProposalId;
        private AttributesProposalListAttributeProposalPayload attribute;
        private String justification;
        private AttributesProposalListProposalStatus proposalStatus;
        private OffsetDateTime createdAt;
        private OffsetDateTime reviewedAt;
        private AttributesProposalListAttributeRejectReason rejectReason;
        private String rejectComment;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder attributeSetProposalId(String value) {
            this.attributeSetProposalId = value;
            return this;
        }

        public Builder attribute(AttributesProposalListAttributeProposalPayload value) {
            this.attribute = value;
            return this;
        }

        public Builder justification(String value) {
            this.justification = value;
            return this;
        }

        public Builder proposalStatus(AttributesProposalListProposalStatus value) {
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

        public Builder rejectReason(AttributesProposalListAttributeRejectReason value) {
            this.rejectReason = value;
            return this;
        }

        public Builder rejectComment(String value) {
            this.rejectComment = value;
            return this;
        }

        public AttributesProposalListAttributeProposalItem build() {
            return new AttributesProposalListAttributeProposalItem(requestKey, attributeSetProposalId,
                    attribute, justification, proposalStatus, createdAt, reviewedAt, rejectReason,
                    rejectComment);
        }
    }
}
