package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionSetResultsProductCardUnionResult {

    @JsonProperty("union_set_proposal_id")
    private final String unionSetProposalId;
    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("seller_spu_id")
    private final String sellerSpuId;
    @JsonProperty("proposal_status")
    private final ProductCardUnionSetResultsProductCardUnionResultProposalStatusValue proposalStatus;
    @JsonProperty("showcase_spu_id")
    private final String showcaseSpuId;
    @JsonProperty("reject_reason")
    private final ProductCardUnionSetResultsRejectReason rejectReason;
    @JsonProperty("reject_comment")
    private final String rejectComment;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("reviewed_at")
    private final OffsetDateTime reviewedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionSetResultsProductCardUnionResult(
            @JsonProperty("union_set_proposal_id") String unionSetProposalId,
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("seller_spu_id") String sellerSpuId,
            @JsonProperty("proposal_status") ProductCardUnionSetResultsProductCardUnionResultProposalStatusValue proposalStatus,
            @JsonProperty("showcase_spu_id") String showcaseSpuId,
            @JsonProperty("reject_reason") ProductCardUnionSetResultsRejectReason rejectReason,
            @JsonProperty("reject_comment") String rejectComment,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("reviewed_at") OffsetDateTime reviewedAt) {
        this.unionSetProposalId = unionSetProposalId;
        this.requestKey = requestKey;
        this.sellerSpuId = sellerSpuId;
        this.proposalStatus = proposalStatus;
        this.showcaseSpuId = showcaseSpuId;
        this.rejectReason = rejectReason;
        this.rejectComment = rejectComment;
        this.createdAt = createdAt;
        this.reviewedAt = reviewedAt;
    }

    public String unionSetProposalId() {
        return this.unionSetProposalId;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String sellerSpuId() {
        return this.sellerSpuId;
    }

    public ProductCardUnionSetResultsProductCardUnionResultProposalStatusValue proposalStatus() {
        return this.proposalStatus;
    }

    public String showcaseSpuId() {
        return this.showcaseSpuId;
    }

    public ProductCardUnionSetResultsRejectReason rejectReason() {
        return this.rejectReason;
    }

    public String rejectComment() {
        return this.rejectComment;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public OffsetDateTime reviewedAt() {
        return this.reviewedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardUnionSetResultsProductCardUnionResult)) {
            return false;
        }
        ProductCardUnionSetResultsProductCardUnionResult other = (ProductCardUnionSetResultsProductCardUnionResult) obj;
        return java.util.Objects.equals(this.unionSetProposalId, other.unionSetProposalId)
                && java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.sellerSpuId, other.sellerSpuId)
                && java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.showcaseSpuId, other.showcaseSpuId)
                && java.util.Objects.equals(this.rejectReason, other.rejectReason)
                && java.util.Objects.equals(this.rejectComment, other.rejectComment)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.reviewedAt, other.reviewedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.unionSetProposalId, this.requestKey, this.sellerSpuId,
                this.proposalStatus, this.showcaseSpuId, this.rejectReason, this.rejectComment,
                this.createdAt, this.reviewedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionSetResultsProductCardUnionResult[")
                .append("unionSetProposalId=").append(this.unionSetProposalId)
                .append(", requestKey=").append(this.requestKey)
                .append(", sellerSpuId=").append(this.sellerSpuId)
                .append(", proposalStatus=").append(this.proposalStatus)
                .append(", showcaseSpuId=").append(this.showcaseSpuId)
                .append(", rejectReason=").append(this.rejectReason)
                .append(", rejectComment=").append(this.rejectComment)
                .append(", createdAt=").append(this.createdAt)
                .append(", reviewedAt=").append(this.reviewedAt)
                .append(']').toString();
    }

    public void validate() {
        if (unionSetProposalId == null) {
            throw new IllegalArgumentException(
                    "ProductCardUnionSetResultsProductCardUnionResult.unionSetProposalId is required");
        }

        if (sellerSpuId == null) {
            throw new IllegalArgumentException(
                    "ProductCardUnionSetResultsProductCardUnionResult.sellerSpuId is required");
        }

        if (proposalStatus == null) {
            throw new IllegalArgumentException(
                    "ProductCardUnionSetResultsProductCardUnionResult.proposalStatus is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String unionSetProposalId;
        private String requestKey;
        private String sellerSpuId;
        private ProductCardUnionSetResultsProductCardUnionResultProposalStatusValue proposalStatus;
        private String showcaseSpuId;
        private ProductCardUnionSetResultsRejectReason rejectReason;
        private String rejectComment;
        private OffsetDateTime createdAt;
        private OffsetDateTime reviewedAt;

        public Builder unionSetProposalId(String value) {
            this.unionSetProposalId = value;
            return this;
        }

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder sellerSpuId(String value) {
            this.sellerSpuId = value;
            return this;
        }

        public Builder proposalStatus(
                ProductCardUnionSetResultsProductCardUnionResultProposalStatusValue value) {
            this.proposalStatus = value;
            return this;
        }

        public Builder showcaseSpuId(String value) {
            this.showcaseSpuId = value;
            return this;
        }

        public Builder rejectReason(ProductCardUnionSetResultsRejectReason value) {
            this.rejectReason = value;
            return this;
        }

        public Builder rejectComment(String value) {
            this.rejectComment = value;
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

        public ProductCardUnionSetResultsProductCardUnionResult build() {
            return new ProductCardUnionSetResultsProductCardUnionResult(unionSetProposalId, requestKey,
                    sellerSpuId, proposalStatus, showcaseSpuId, rejectReason, rejectComment, createdAt,
                    reviewedAt);
        }
    }
}
