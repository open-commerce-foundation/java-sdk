package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalDeleteProductCardDeleteResponse {

    @JsonProperty("card_delete_proposal_id")
    private final String cardDeleteProposalId;
    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("items_count")
    private final Long itemsCount;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalDeleteProductCardDeleteResponse(
            @JsonProperty("card_delete_proposal_id") String cardDeleteProposalId,
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("items_count") Long itemsCount,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("idempotent") Boolean idempotent) {
        this.cardDeleteProposalId = cardDeleteProposalId;
        this.requestKey = requestKey;
        this.itemsCount = itemsCount;
        this.createdAt = createdAt;
        this.idempotent = idempotent;
    }

    public String cardDeleteProposalId() {
        return this.cardDeleteProposalId;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public Long itemsCount() {
        return this.itemsCount;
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
        if (!(obj instanceof ProductCardPhysicalDeleteProductCardDeleteResponse)) {
            return false;
        }
        ProductCardPhysicalDeleteProductCardDeleteResponse other = (ProductCardPhysicalDeleteProductCardDeleteResponse) obj;
        return java.util.Objects.equals(this.cardDeleteProposalId, other.cardDeleteProposalId)
                && java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.itemsCount, other.itemsCount)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.cardDeleteProposalId, this.requestKey, this.itemsCount,
                this.createdAt, this.idempotent);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalDeleteProductCardDeleteResponse[")
                .append("cardDeleteProposalId=").append(this.cardDeleteProposalId)
                .append(", requestKey=").append(this.requestKey)
                .append(", itemsCount=").append(this.itemsCount)
                .append(", createdAt=").append(this.createdAt)
                .append(", idempotent=").append(this.idempotent)
                .append(']').toString();
    }

    public void validate() {
        if (cardDeleteProposalId == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalDeleteProductCardDeleteResponse.cardDeleteProposalId is required");
        }

        if (itemsCount == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalDeleteProductCardDeleteResponse.itemsCount is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalDeleteProductCardDeleteResponse.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String cardDeleteProposalId;
        private String requestKey;
        private Long itemsCount;
        private OffsetDateTime createdAt;
        private Boolean idempotent;

        public Builder cardDeleteProposalId(String value) {
            this.cardDeleteProposalId = value;
            return this;
        }

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder itemsCount(Long value) {
            this.itemsCount = value;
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

        public ProductCardPhysicalDeleteProductCardDeleteResponse build() {
            return new ProductCardPhysicalDeleteProductCardDeleteResponse(cardDeleteProposalId, requestKey,
                    itemsCount, createdAt, idempotent);
        }
    }
}
