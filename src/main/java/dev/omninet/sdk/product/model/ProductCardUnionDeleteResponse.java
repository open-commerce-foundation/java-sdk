package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardUnionDeleteResponse {

    @JsonProperty("union_delete_proposal_id")
    private final String unionDeleteProposalId;
    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("items_count")
    private final Long itemsCount;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardUnionDeleteResponse(
            @JsonProperty("union_delete_proposal_id") String unionDeleteProposalId,
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("items_count") Long itemsCount,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("idempotent") Boolean idempotent) {
        this.unionDeleteProposalId = unionDeleteProposalId;
        this.requestKey = requestKey;
        this.itemsCount = itemsCount;
        this.createdAt = createdAt;
        this.idempotent = idempotent;
    }

    public String unionDeleteProposalId() {
        return this.unionDeleteProposalId;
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
        if (!(obj instanceof ProductCardUnionDeleteResponse)) {
            return false;
        }
        ProductCardUnionDeleteResponse other = (ProductCardUnionDeleteResponse) obj;
        return java.util.Objects.equals(this.unionDeleteProposalId, other.unionDeleteProposalId)
                && java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.itemsCount, other.itemsCount)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.unionDeleteProposalId, this.requestKey, this.itemsCount,
                this.createdAt, this.idempotent);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardUnionDeleteResponse[")
                .append("unionDeleteProposalId=").append(this.unionDeleteProposalId)
                .append(", requestKey=").append(this.requestKey)
                .append(", itemsCount=").append(this.itemsCount)
                .append(", createdAt=").append(this.createdAt)
                .append(", idempotent=").append(this.idempotent)
                .append(']').toString();
    }

    public void validate() {
        if (unionDeleteProposalId == null) {
            throw new IllegalArgumentException(
                    "ProductCardUnionDeleteResponse.unionDeleteProposalId is required");
        }

        if (itemsCount == null) {
            throw new IllegalArgumentException("ProductCardUnionDeleteResponse.itemsCount is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("ProductCardUnionDeleteResponse.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String unionDeleteProposalId;
        private String requestKey;
        private Long itemsCount;
        private OffsetDateTime createdAt;
        private Boolean idempotent;

        public Builder unionDeleteProposalId(String value) {
            this.unionDeleteProposalId = value;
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

        public ProductCardUnionDeleteResponse build() {
            return new ProductCardUnionDeleteResponse(unionDeleteProposalId, requestKey, itemsCount,
                    createdAt, idempotent);
        }
    }
}
