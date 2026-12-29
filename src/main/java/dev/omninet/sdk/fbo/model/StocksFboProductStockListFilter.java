package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class StocksFboProductStockListFilter {

    @JsonProperty("product_id")
    private final List<String> productId;
    @JsonProperty("offer_id")
    private final List<String> offerId;
    @JsonProperty("is_archived")
    private final Boolean isArchived;
    @JsonProperty("market_location_ids")
    private final List<String> marketLocationIds;
    @JsonProperty("updated_since")
    private final OffsetDateTime updatedSince;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public StocksFboProductStockListFilter(@JsonProperty("product_id") List<String> productId,
            @JsonProperty("offer_id") List<String> offerId,
            @JsonProperty("is_archived") Boolean isArchived,
            @JsonProperty("market_location_ids") List<String> marketLocationIds,
            @JsonProperty("updated_since") OffsetDateTime updatedSince) {
        this.productId = productId;
        this.offerId = offerId;
        this.isArchived = isArchived;
        this.marketLocationIds = marketLocationIds;
        this.updatedSince = updatedSince;
    }

    public List<String> productId() {
        return this.productId;
    }

    public List<String> offerId() {
        return this.offerId;
    }

    public Boolean isArchived() {
        return this.isArchived;
    }

    public List<String> marketLocationIds() {
        return this.marketLocationIds;
    }

    public OffsetDateTime updatedSince() {
        return this.updatedSince;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StocksFboProductStockListFilter)) {
            return false;
        }
        StocksFboProductStockListFilter other = (StocksFboProductStockListFilter) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.isArchived, other.isArchived)
                && java.util.Objects.equals(this.marketLocationIds, other.marketLocationIds)
                && java.util.Objects.equals(this.updatedSince, other.updatedSince);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.isArchived, this.marketLocationIds,
                this.updatedSince);
    }

    @Override
    public String toString() {
        return new StringBuilder("StocksFboProductStockListFilter[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", isArchived=").append(this.isArchived)
                .append(", marketLocationIds=").append(this.marketLocationIds)
                .append(", updatedSince=").append(this.updatedSince)
                .append(']').toString();
    }

    public void validate() {
        if (productId != null && new java.util.HashSet<>(productId).size() != productId.size()) {
            throw new IllegalArgumentException("productId must contain unique items");
        }

        if (offerId != null && new java.util.HashSet<>(offerId).size() != offerId.size()) {
            throw new IllegalArgumentException("offerId must contain unique items");
        }

        if (marketLocationIds != null
                && new java.util.HashSet<>(marketLocationIds).size() != marketLocationIds.size()) {
            throw new IllegalArgumentException("marketLocationIds must contain unique items");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> productId;
        private List<String> offerId;
        private Boolean isArchived;
        private List<String> marketLocationIds;
        private OffsetDateTime updatedSince;

        public Builder productId(List<String> value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(List<String> value) {
            this.offerId = value;
            return this;
        }

        public Builder isArchived(Boolean value) {
            this.isArchived = value;
            return this;
        }

        public Builder marketLocationIds(List<String> value) {
            this.marketLocationIds = value;
            return this;
        }

        public Builder updatedSince(OffsetDateTime value) {
            this.updatedSince = value;
            return this;
        }

        public StocksFboProductStockListFilter build() {
            return new StocksFboProductStockListFilter(productId, offerId, isArchived, marketLocationIds,
                    updatedSince);
        }
    }
}
