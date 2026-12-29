package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionSetResponse {

    @JsonProperty("union_set_proposal_id")
    private final String unionSetProposalId;
    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("seller_spu_id")
    private final String sellerSpuId;
    @JsonProperty("items_count")
    private final Long itemsCount;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionSetResponse(@JsonProperty("union_set_proposal_id") String unionSetProposalId,
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("seller_spu_id") String sellerSpuId,
            @JsonProperty("items_count") Long itemsCount,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("idempotent") Boolean idempotent) {
        this.unionSetProposalId = unionSetProposalId;
        this.requestKey = requestKey;
        this.sellerSpuId = sellerSpuId;
        this.itemsCount = itemsCount;
        this.createdAt = createdAt;
        this.idempotent = idempotent;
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
        if (!(obj instanceof ProductCardUnionSetResponse)) {
            return false;
        }
        ProductCardUnionSetResponse other = (ProductCardUnionSetResponse) obj;
        return java.util.Objects.equals(this.unionSetProposalId, other.unionSetProposalId)
                && java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.sellerSpuId, other.sellerSpuId)
                && java.util.Objects.equals(this.itemsCount, other.itemsCount)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.unionSetProposalId, this.requestKey, this.sellerSpuId,
                this.itemsCount, this.createdAt, this.idempotent);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionSetResponse[")
                .append("unionSetProposalId=").append(this.unionSetProposalId)
                .append(", requestKey=").append(this.requestKey)
                .append(", sellerSpuId=").append(this.sellerSpuId)
                .append(", itemsCount=").append(this.itemsCount)
                .append(", createdAt=").append(this.createdAt)
                .append(", idempotent=").append(this.idempotent)
                .append(']').toString();
    }

    public void validate() {
        if (unionSetProposalId == null) {
            throw new IllegalArgumentException("ProductCardUnionSetResponse.unionSetProposalId is required");
        }

        if (sellerSpuId == null) {
            throw new IllegalArgumentException("ProductCardUnionSetResponse.sellerSpuId is required");
        }

        if (itemsCount == null) {
            throw new IllegalArgumentException("ProductCardUnionSetResponse.itemsCount is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("ProductCardUnionSetResponse.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String unionSetProposalId;
        private String requestKey;
        private String sellerSpuId;
        private Long itemsCount;
        private OffsetDateTime createdAt;
        private Boolean idempotent;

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

        public ProductCardUnionSetResponse build() {
            return new ProductCardUnionSetResponse(unionSetProposalId, requestKey, sellerSpuId, itemsCount,
                    createdAt, idempotent);
        }
    }
}
