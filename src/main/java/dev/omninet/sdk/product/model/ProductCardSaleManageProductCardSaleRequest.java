package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardSaleManageProductCardSaleRequest {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("items")
    private final List<ProductCardSaleManageProductCardSaleRequestItemsItem> items;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardSaleManageProductCardSaleRequest(@JsonProperty("request_key") String requestKey,
            @JsonProperty("items") List<ProductCardSaleManageProductCardSaleRequestItemsItem> items) {
        this.requestKey = requestKey;
        this.items = items;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public List<ProductCardSaleManageProductCardSaleRequestItemsItem> items() {
        return this.items;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardSaleManageProductCardSaleRequest)) {
            return false;
        }
        ProductCardSaleManageProductCardSaleRequest other = (ProductCardSaleManageProductCardSaleRequest) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.items, other.items);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.items);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardSaleManageProductCardSaleRequest[")
                .append("requestKey=").append(this.requestKey)
                .append(", items=").append(this.items)
                .append(']').toString();
    }

    public void validate() {
        if (items == null) {
            throw new IllegalArgumentException(
                    "ProductCardSaleManageProductCardSaleRequest.items is required");
        }
        if (items != null) {
            for (var item2 : items) {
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
        private List<ProductCardSaleManageProductCardSaleRequestItemsItem> items;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder items(List<ProductCardSaleManageProductCardSaleRequestItemsItem> value) {
            this.items = value;
            return this;
        }

        public ProductCardSaleManageProductCardSaleRequest build() {
            return new ProductCardSaleManageProductCardSaleRequest(requestKey, items);
        }
    }
}
