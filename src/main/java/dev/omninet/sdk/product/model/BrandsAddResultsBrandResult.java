package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsAddResultsBrandResult {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("brand_add_proposal_id")
    private final String brandAddProposalId;
    @JsonProperty("brand_id")
    private final String brandId;
    @JsonProperty("brand_name")
    private final String brandName;
    @JsonProperty("brand_slug")
    private final String brandSlug;
    @JsonProperty("brand_logo_url")
    private final String brandLogoUrl;
    @JsonProperty("brand_country")
    private final String brandCountry;
    @JsonProperty("brand_website")
    private final String brandWebsite;
    @JsonProperty("proposal_status")
    private final BrandsAddResultsProposalStatus proposalStatus;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("reviewed_at")
    private final OffsetDateTime reviewedAt;
    @JsonProperty("reject_reason")
    private final BrandsAddResultsBrandRejectReason rejectReason;
    @JsonProperty("reject_comment")
    private final String rejectComment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsAddResultsBrandResult(@JsonProperty("request_key") String requestKey,
            @JsonProperty("brand_add_proposal_id") String brandAddProposalId,
            @JsonProperty("brand_id") String brandId,
            @JsonProperty("brand_name") String brandName,
            @JsonProperty("brand_slug") String brandSlug,
            @JsonProperty("brand_logo_url") String brandLogoUrl,
            @JsonProperty("brand_country") String brandCountry,
            @JsonProperty("brand_website") String brandWebsite,
            @JsonProperty("proposal_status") BrandsAddResultsProposalStatus proposalStatus,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("reviewed_at") OffsetDateTime reviewedAt,
            @JsonProperty("reject_reason") BrandsAddResultsBrandRejectReason rejectReason,
            @JsonProperty("reject_comment") String rejectComment) {
        this.requestKey = requestKey;
        this.brandAddProposalId = brandAddProposalId;
        this.brandId = brandId;
        this.brandName = brandName;
        this.brandSlug = brandSlug;
        this.brandLogoUrl = brandLogoUrl;
        this.brandCountry = brandCountry;
        this.brandWebsite = brandWebsite;
        this.proposalStatus = proposalStatus;
        this.createdAt = createdAt;
        this.reviewedAt = reviewedAt;
        this.rejectReason = rejectReason;
        this.rejectComment = rejectComment;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String brandAddProposalId() {
        return this.brandAddProposalId;
    }

    public String brandId() {
        return this.brandId;
    }

    public String brandName() {
        return this.brandName;
    }

    public String brandSlug() {
        return this.brandSlug;
    }

    public String brandLogoUrl() {
        return this.brandLogoUrl;
    }

    public String brandCountry() {
        return this.brandCountry;
    }

    public String brandWebsite() {
        return this.brandWebsite;
    }

    public BrandsAddResultsProposalStatus proposalStatus() {
        return this.proposalStatus;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public OffsetDateTime reviewedAt() {
        return this.reviewedAt;
    }

    public BrandsAddResultsBrandRejectReason rejectReason() {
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
        if (!(obj instanceof BrandsAddResultsBrandResult)) {
            return false;
        }
        BrandsAddResultsBrandResult other = (BrandsAddResultsBrandResult) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.brandAddProposalId, other.brandAddProposalId)
                && java.util.Objects.equals(this.brandId, other.brandId)
                && java.util.Objects.equals(this.brandName, other.brandName)
                && java.util.Objects.equals(this.brandSlug, other.brandSlug)
                && java.util.Objects.equals(this.brandLogoUrl, other.brandLogoUrl)
                && java.util.Objects.equals(this.brandCountry, other.brandCountry)
                && java.util.Objects.equals(this.brandWebsite, other.brandWebsite)
                && java.util.Objects.equals(this.proposalStatus, other.proposalStatus)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.reviewedAt, other.reviewedAt)
                && java.util.Objects.equals(this.rejectReason, other.rejectReason)
                && java.util.Objects.equals(this.rejectComment, other.rejectComment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.brandAddProposalId, this.brandId, this.brandName,
                this.brandSlug, this.brandLogoUrl, this.brandCountry, this.brandWebsite, this.proposalStatus,
                this.createdAt, this.reviewedAt, this.rejectReason, this.rejectComment);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsAddResultsBrandResult[")
                .append("requestKey=").append(this.requestKey)
                .append(", brandAddProposalId=").append(this.brandAddProposalId)
                .append(", brandId=").append(this.brandId)
                .append(", brandName=").append(this.brandName)
                .append(", brandSlug=").append(this.brandSlug)
                .append(", brandLogoUrl=").append(this.brandLogoUrl)
                .append(", brandCountry=").append(this.brandCountry)
                .append(", brandWebsite=").append(this.brandWebsite)
                .append(", proposalStatus=").append(this.proposalStatus)
                .append(", createdAt=").append(this.createdAt)
                .append(", reviewedAt=").append(this.reviewedAt)
                .append(", rejectReason=").append(this.rejectReason)
                .append(", rejectComment=").append(this.rejectComment)
                .append(']').toString();
    }

    public void validate() {
        if (brandAddProposalId == null) {
            throw new IllegalArgumentException("BrandsAddResultsBrandResult.brandAddProposalId is required");
        }

        if (brandName == null) {
            throw new IllegalArgumentException("BrandsAddResultsBrandResult.brandName is required");
        }

        if (brandLogoUrl != null && brandLogoUrl.codePointCount(0, brandLogoUrl.length()) < 1) {
            throw new IllegalArgumentException("brandLogoUrl minLength 1");
        }
        if (brandLogoUrl != null && brandLogoUrl.codePointCount(0, brandLogoUrl.length()) > 2000) {
            throw new IllegalArgumentException("brandLogoUrl maxLength 2000");
        }

        if (brandWebsite != null && brandWebsite.codePointCount(0, brandWebsite.length()) < 1) {
            throw new IllegalArgumentException("brandWebsite minLength 1");
        }
        if (brandWebsite != null && brandWebsite.codePointCount(0, brandWebsite.length()) > 2000) {
            throw new IllegalArgumentException("brandWebsite maxLength 2000");
        }

        if (proposalStatus == null) {
            throw new IllegalArgumentException("BrandsAddResultsBrandResult.proposalStatus is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("BrandsAddResultsBrandResult.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String brandAddProposalId;
        private String brandId;
        private String brandName;
        private String brandSlug;
        private String brandLogoUrl;
        private String brandCountry;
        private String brandWebsite;
        private BrandsAddResultsProposalStatus proposalStatus;
        private OffsetDateTime createdAt;
        private OffsetDateTime reviewedAt;
        private BrandsAddResultsBrandRejectReason rejectReason;
        private String rejectComment;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder brandAddProposalId(String value) {
            this.brandAddProposalId = value;
            return this;
        }

        public Builder brandId(String value) {
            this.brandId = value;
            return this;
        }

        public Builder brandName(String value) {
            this.brandName = value;
            return this;
        }

        public Builder brandSlug(String value) {
            this.brandSlug = value;
            return this;
        }

        public Builder brandLogoUrl(String value) {
            this.brandLogoUrl = value;
            return this;
        }

        public Builder brandCountry(String value) {
            this.brandCountry = value;
            return this;
        }

        public Builder brandWebsite(String value) {
            this.brandWebsite = value;
            return this;
        }

        public Builder proposalStatus(BrandsAddResultsProposalStatus value) {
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

        public Builder rejectReason(BrandsAddResultsBrandRejectReason value) {
            this.rejectReason = value;
            return this;
        }

        public Builder rejectComment(String value) {
            this.rejectComment = value;
            return this;
        }

        public BrandsAddResultsBrandResult build() {
            return new BrandsAddResultsBrandResult(requestKey, brandAddProposalId, brandId, brandName,
                    brandSlug, brandLogoUrl, brandCountry, brandWebsite, proposalStatus, createdAt,
                    reviewedAt, rejectReason, rejectComment);
        }
    }
}
