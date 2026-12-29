package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListProductCardsListResponse {

    @JsonProperty("cards")
    private final List<ProductCardPhysicalListCardData> cards;
    @JsonProperty("pagination")
    private final ProductCardPhysicalListPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListProductCardsListResponse(
            @JsonProperty("cards") List<ProductCardPhysicalListCardData> cards,
            @JsonProperty("pagination") ProductCardPhysicalListPaginationResult pagination) {
        this.cards = cards;
        this.pagination = pagination;
    }

    public List<ProductCardPhysicalListCardData> cards() {
        return this.cards;
    }

    public ProductCardPhysicalListPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListProductCardsListResponse)) {
            return false;
        }
        ProductCardPhysicalListProductCardsListResponse other = (ProductCardPhysicalListProductCardsListResponse) obj;
        return java.util.Objects.equals(this.cards, other.cards)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.cards, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListProductCardsListResponse[")
                .append("cards=").append(this.cards)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (cards == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalListProductCardsListResponse.cards is required");
        }
        if (cards != null) {
            for (var item2 : cards) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalListProductCardsListResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ProductCardPhysicalListCardData> cards;
        private ProductCardPhysicalListPaginationResult pagination;

        public Builder cards(List<ProductCardPhysicalListCardData> value) {
            this.cards = value;
            return this;
        }

        public Builder pagination(ProductCardPhysicalListPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public ProductCardPhysicalListProductCardsListResponse build() {
            return new ProductCardPhysicalListProductCardsListResponse(cards, pagination);
        }
    }
}
