package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardSaleManageProductCardSaleResponse {

    @JsonProperty("sale_set_proposal_id")
    private final String saleSetProposalId;
    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("items_count")
    private final Long itemsCount;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("idempotent")
    private final Boolean idempotent;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardSaleManageProductCardSaleResponse(
            @JsonProperty("sale_set_proposal_id") String saleSetProposalId,
            @JsonProperty("request_key") String requestKey,
            @JsonProperty("items_count") Long itemsCount,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("idempotent") Boolean idempotent) {
        this.saleSetProposalId = saleSetProposalId;
        this.requestKey = requestKey;
        this.itemsCount = itemsCount;
        this.createdAt = createdAt;
        this.idempotent = idempotent;
    }

    public String saleSetProposalId() {
        return this.saleSetProposalId;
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
        if (!(obj instanceof ProductCardSaleManageProductCardSaleResponse)) {
            return false;
        }
        ProductCardSaleManageProductCardSaleResponse other = (ProductCardSaleManageProductCardSaleResponse) obj;
        return java.util.Objects.equals(this.saleSetProposalId, other.saleSetProposalId)
                && java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.itemsCount, other.itemsCount)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.idempotent, other.idempotent);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.saleSetProposalId, this.requestKey, this.itemsCount,
                this.createdAt, this.idempotent);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardSaleManageProductCardSaleResponse[")
                .append("saleSetProposalId=").append(this.saleSetProposalId)
                .append(", requestKey=").append(this.requestKey)
                .append(", itemsCount=").append(this.itemsCount)
                .append(", createdAt=").append(this.createdAt)
                .append(", idempotent=").append(this.idempotent)
                .append(']').toString();
    }

    public void validate() {
        if (saleSetProposalId == null) {
            throw new IllegalArgumentException(
                    "ProductCardSaleManageProductCardSaleResponse.saleSetProposalId is required");
        }

        if (itemsCount == null) {
            throw new IllegalArgumentException(
                    "ProductCardSaleManageProductCardSaleResponse.itemsCount is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException(
                    "ProductCardSaleManageProductCardSaleResponse.createdAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String saleSetProposalId;
        private String requestKey;
        private Long itemsCount;
        private OffsetDateTime createdAt;
        private Boolean idempotent;

        public Builder saleSetProposalId(String value) {
            this.saleSetProposalId = value;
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

        public ProductCardSaleManageProductCardSaleResponse build() {
            return new ProductCardSaleManageProductCardSaleResponse(saleSetProposalId, requestKey, itemsCount,
                    createdAt, idempotent);
        }
    }
}
