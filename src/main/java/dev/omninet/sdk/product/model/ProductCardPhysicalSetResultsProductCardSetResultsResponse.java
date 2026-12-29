package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetResultsProductCardSetResultsResponse {

    @JsonProperty("request_id")
    private final String requestId;
    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("request_status")
    private final ProductCardPhysicalSetResultsProposalStatus requestStatus;
    @JsonProperty("request_processed_at")
    private final OffsetDateTime requestProcessedAt;
    @JsonProperty("cards")
    private final List<ProductCardPhysicalSetResultsCard> cards;
    @JsonProperty("reject_comment")
    private final String rejectComment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetResultsProductCardSetResultsResponse(
            @JsonProperty("request_id") String requestId,
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("request_status") ProductCardPhysicalSetResultsProposalStatus requestStatus,
            @JsonProperty("request_processed_at") OffsetDateTime requestProcessedAt,
            @JsonProperty("cards") List<ProductCardPhysicalSetResultsCard> cards,
            @JsonProperty("reject_comment") String rejectComment) {
        this.requestId = requestId;
        this.requestKey = requestKey;
        this.requestStatus = requestStatus;
        this.requestProcessedAt = requestProcessedAt;
        this.cards = cards;
        this.rejectComment = rejectComment;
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

    public List<ProductCardPhysicalSetResultsCard> cards() {
        return this.cards;
    }

    public String rejectComment() {
        return this.rejectComment;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetResultsProductCardSetResultsResponse)) {
            return false;
        }
        ProductCardPhysicalSetResultsProductCardSetResultsResponse other = (ProductCardPhysicalSetResultsProductCardSetResultsResponse) obj;
        return java.util.Objects.equals(this.requestId, other.requestId)
                && java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.requestStatus, other.requestStatus)
                && java.util.Objects.equals(this.requestProcessedAt, other.requestProcessedAt)
                && java.util.Objects.equals(this.cards, other.cards)
                && java.util.Objects.equals(this.rejectComment, other.rejectComment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestId, this.requestKey, this.requestStatus,
                this.requestProcessedAt, this.cards, this.rejectComment);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetResultsProductCardSetResultsResponse[")
                .append("requestId=").append(this.requestId)
                .append(", requestKey=").append(this.requestKey)
                .append(", requestStatus=").append(this.requestStatus)
                .append(", requestProcessedAt=").append(this.requestProcessedAt)
                .append(", cards=").append(this.cards)
                .append(", rejectComment=").append(this.rejectComment)
                .append(']').toString();
    }

    public void validate() {
        if (requestId == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetResultsProductCardSetResultsResponse.requestId is required");
        }

        if (requestStatus == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetResultsProductCardSetResultsResponse.requestStatus is required");
        }

        if (cards == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetResultsProductCardSetResultsResponse.cards is required");
        }
        if (cards != null) {
            for (var item2 : cards) {
                if (item2 != null) {
                    item2.validate();
                }
            }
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
        private List<ProductCardPhysicalSetResultsCard> cards;
        private String rejectComment;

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

        public Builder cards(List<ProductCardPhysicalSetResultsCard> value) {
            this.cards = value;
            return this;
        }

        public Builder rejectComment(String value) {
            this.rejectComment = value;
            return this;
        }

        public ProductCardPhysicalSetResultsProductCardSetResultsResponse build() {
            return new ProductCardPhysicalSetResultsProductCardSetResultsResponse(requestId, requestKey,
                    requestStatus, requestProcessedAt, cards, rejectComment);
        }
    }
}
