package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardSaleManageResultsProductCardSaleManageResult {

    @JsonProperty("sale_set_proposal_id")
    private final String saleSetProposalId;
    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("seller_sku_id")
    private final String sellerSkuId;
    @JsonProperty("proposal_status")
    private final ProductCardSaleManageResultsProductCardSaleManageResultProposalStatusValue proposalStatus;
    @JsonProperty("reject_reason")
    private final ProductCardSaleManageResultsRejectReason rejectReason;
    @JsonProperty("reject_comment")
    private final String rejectComment;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("reviewed_at")
    private final OffsetDateTime reviewedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardSaleManageResultsProductCardSaleManageResult(
            @JsonProperty("sale_set_proposal_id") String saleSetProposalId,
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("seller_sku_id") String sellerSkuId,
            @JsonProperty("proposal_status") ProductCardSaleManageResultsProductCardSaleManageResultProposalStatusValue proposalStatus,
            @JsonProperty("reject_reason") ProductCardSaleManageResultsRejectReason rejectReason,
            @JsonProperty("reject_comment") String rejectComment,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("reviewed_at") OffsetDateTime reviewedAt) {
        this.saleSetProposalId = saleSetProposalId;
        this.requestKey = requestKey;
        this.sellerSkuId = sellerSkuId;
        this.proposalStatus = proposalStatus;
        this.rejectReason = rejectReason;
        this.rejectComment = rejectComment;
        this.createdAt = createdAt;
        this.reviewedAt = reviewedAt;
    }

    public String saleSetProposalId() {
        return this.saleSetProposalId;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String sellerSkuId() {
        return this.sellerSkuId;
    }

    public ProductCardSaleManageResultsProductCardSaleManageResultProposalStatusValue proposalStatus() {
        return this.proposalStatus;
    }

    public ProductCardSaleManageResultsRejectReason rejectReason() {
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
        if (!(obj instanceof ProductCardSaleManageResultsProductCardSaleManageResult)) {
            return false;
        }
        ProductCardSaleManageResultsProductCardSaleManageResult other = (ProductCardSaleManageResultsProductCardSaleManageResult) obj;
        return java.util.Objects.equals(this.saleSetProposalId, other.saleSetProposalId)
                && java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.sellerSkuId, other.sellerSkuId)
                && java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.rejectReason, other.rejectReason)
                && java.util.Objects.equals(this.rejectComment, other.rejectComment)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.reviewedAt, other.reviewedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.saleSetProposalId, this.requestKey, this.sellerSkuId,
                this.proposalStatus, this.rejectReason, this.rejectComment, this.createdAt, this.reviewedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardSaleManageResultsProductCardSaleManageResult[")
                .append("saleSetProposalId=").append(this.saleSetProposalId)
                .append(", requestKey=").append(this.requestKey)
                .append(", sellerSkuId=").append(this.sellerSkuId)
                .append(", proposalStatus=").append(this.proposalStatus)
                .append(", rejectReason=").append(this.rejectReason)
                .append(", rejectComment=").append(this.rejectComment)
                .append(", createdAt=").append(this.createdAt)
                .append(", reviewedAt=").append(this.reviewedAt)
                .append(']').toString();
    }

    public void validate() {
        if (saleSetProposalId == null) {
            throw new IllegalArgumentException(
                    "ProductCardSaleManageResultsProductCardSaleManageResult.saleSetProposalId is required");
        }

        if (sellerSkuId == null) {
            throw new IllegalArgumentException(
                    "ProductCardSaleManageResultsProductCardSaleManageResult.sellerSkuId is required");
        }

        if (proposalStatus == null) {
            throw new IllegalArgumentException(
                    "ProductCardSaleManageResultsProductCardSaleManageResult.proposalStatus is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException(
                    "ProductCardSaleManageResultsProductCardSaleManageResult.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String saleSetProposalId;
        private String requestKey;
        private String sellerSkuId;
        private ProductCardSaleManageResultsProductCardSaleManageResultProposalStatusValue proposalStatus;
        private ProductCardSaleManageResultsRejectReason rejectReason;
        private String rejectComment;
        private OffsetDateTime createdAt;
        private OffsetDateTime reviewedAt;

        public Builder saleSetProposalId(String value) {
            this.saleSetProposalId = value;
            return this;
        }

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder sellerSkuId(String value) {
            this.sellerSkuId = value;
            return this;
        }

        public Builder proposalStatus(
                ProductCardSaleManageResultsProductCardSaleManageResultProposalStatusValue value) {
            this.proposalStatus = value;
            return this;
        }

        public Builder rejectReason(ProductCardSaleManageResultsRejectReason value) {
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

        public ProductCardSaleManageResultsProductCardSaleManageResult build() {
            return new ProductCardSaleManageResultsProductCardSaleManageResult(saleSetProposalId, requestKey,
                    sellerSkuId, proposalStatus, rejectReason, rejectComment, createdAt, reviewedAt);
        }
    }
}
