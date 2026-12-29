package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalProposalSetListProposal {

    @JsonProperty("request_id")
    private final String requestId;
    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("request_status")
    private final ProductCardPhysicalSetResultsProposalStatus requestStatus;
    @JsonProperty("request_processed_at")
    private final OffsetDateTime requestProcessedAt;
    @JsonProperty("reject_comment")
    private final String rejectComment;
    @JsonProperty("cards")
    private final Object cards;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalProposalSetListProposal(@JsonProperty("request_id") String requestId,
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("request_status") ProductCardPhysicalSetResultsProposalStatus requestStatus,
            @JsonProperty("request_processed_at") OffsetDateTime requestProcessedAt,
            @JsonProperty("reject_comment") String rejectComment,
            @JsonProperty("cards") Object cards) {
        this.requestId = requestId;
        this.requestKey = requestKey;
        this.requestStatus = requestStatus;
        this.requestProcessedAt = requestProcessedAt;
        this.rejectComment = rejectComment;
        this.cards = cards;
    }

    public String requestId() {
        return this.requestId;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public ProductCardPhysicalSetResultsProposalStatus requestStatus() {
        return this.requestStatus;
    }

    public OffsetDateTime requestProcessedAt() {
        return this.requestProcessedAt;
    }

    public String rejectComment() {
        return this.rejectComment;
    }

    public Object cards() {
        return this.cards;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalProposalSetListProposal)) {
            return false;
        }
        ProductCardPhysicalProposalSetListProposal other = (ProductCardPhysicalProposalSetListProposal) obj;
        return java.util.Objects.equals(this.requestId, other.requestId)
                && java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.requestStatus, other.requestStatus)
                && java.util.Objects.equals(this.requestProcessedAt, other.requestProcessedAt)
                && java.util.Objects.equals(this.rejectComment, other.rejectComment)
                && java.util.Objects.equals(this.cards, other.cards);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestId, this.requestKey, this.requestStatus,
                this.requestProcessedAt, this.rejectComment, this.cards);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalProposalSetListProposal[")
                .append("requestId=").append(this.requestId)
                .append(", requestKey=").append(this.requestKey)
                .append(", requestStatus=").append(this.requestStatus)
                .append(", requestProcessedAt=").append(this.requestProcessedAt)
                .append(", rejectComment=").append(this.rejectComment)
                .append(", cards=").append(this.cards)
                .append(']').toString();
    }

    public void validate() {
        if (requestId == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalProposalSetListProposal.requestId is required");
        }

        if (requestStatus == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalProposalSetListProposal.requestStatus is required");
        }

        if (cards == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalProposalSetListProposal.cards is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestId;
        private String requestKey;
        private ProductCardPhysicalSetResultsProposalStatus requestStatus;
        private OffsetDateTime requestProcessedAt;
        private String rejectComment;
        private Object cards;

        public Builder requestId(String value) {
            this.requestId = value;
            return this;
        }

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder requestStatus(ProductCardPhysicalSetResultsProposalStatus value) {
            this.requestStatus = value;
            return this;
        }

        public Builder requestProcessedAt(OffsetDateTime value) {
            this.requestProcessedAt = value;
            return this;
        }

        public Builder rejectComment(String value) {
            this.rejectComment = value;
            return this;
        }

        public Builder cards(Object value) {
            this.cards = value;
            return this;
        }

        public ProductCardPhysicalProposalSetListProposal build() {
            return new ProductCardPhysicalProposalSetListProposal(requestId, requestKey, requestStatus,
                    requestProcessedAt, rejectComment, cards);
        }
    }
}
