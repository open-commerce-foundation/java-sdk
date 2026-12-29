package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetRequest {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("cards")
    private final List<ProductCardPhysicalSetProductCardItem> cards;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetRequest(@JsonProperty("request_key") String requestKey,
            @JsonProperty("cards") List<ProductCardPhysicalSetProductCardItem> cards) {
        this.requestKey = requestKey;
        this.cards = cards;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public List<ProductCardPhysicalSetProductCardItem> cards() {
        return this.cards;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetRequest)) {
            return false;
        }
        ProductCardPhysicalSetRequest other = (ProductCardPhysicalSetRequest) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.cards, other.cards);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.cards);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetRequest[")
                .append("requestKey=").append(this.requestKey)
                .append(", cards=").append(this.cards)
                .append(']').toString();
    }

    public void validate() {
        if (cards == null) {
            throw new IllegalArgumentException("ProductCardPhysicalSetRequest.cards is required");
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

        private String requestKey;
        private List<ProductCardPhysicalSetProductCardItem> cards;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder cards(List<ProductCardPhysicalSetProductCardItem> value) {
            this.cards = value;
            return this;
        }

        public ProductCardPhysicalSetRequest build() {
            return new ProductCardPhysicalSetRequest(requestKey, cards);
        }
    }
}
