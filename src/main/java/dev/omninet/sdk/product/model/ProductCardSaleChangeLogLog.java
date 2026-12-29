package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardSaleChangeLogLog {

    @JsonProperty("on_sale")
    private final Boolean onSale;
    @JsonProperty("who_changed_on_sale")
    private final ProductCardSaleChangeLogLogWhoChangedOnSaleValue whoChangedOnSale;
    @JsonProperty("on_sale_changed_at")
    private final OffsetDateTime onSaleChangedAt;
    @JsonProperty("on_sale_change_reason")
    private final String onSaleChangeReason;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardSaleChangeLogLog(@JsonProperty("on_sale") Boolean onSale,
            @JsonProperty("who_changed_on_sale") ProductCardSaleChangeLogLogWhoChangedOnSaleValue whoChangedOnSale,
            @JsonProperty("on_sale_changed_at") OffsetDateTime onSaleChangedAt,
            @JsonProperty("on_sale_change_reason") String onSaleChangeReason) {
        this.onSale = onSale;
        this.whoChangedOnSale = whoChangedOnSale;
        this.onSaleChangedAt = onSaleChangedAt;
        this.onSaleChangeReason = onSaleChangeReason;
    }

    public Boolean onSale() {
        return this.onSale;
    }

    public ProductCardSaleChangeLogLogWhoChangedOnSaleValue whoChangedOnSale() {
        return this.whoChangedOnSale;
    }

    public OffsetDateTime onSaleChangedAt() {
        return this.onSaleChangedAt;
    }

    public String onSaleChangeReason() {
        return this.onSaleChangeReason;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardSaleChangeLogLog)) {
            return false;
        }
        ProductCardSaleChangeLogLog other = (ProductCardSaleChangeLogLog) obj;
        return java.util.Objects.equals(this.onSale, other.onSale)
                && java.util.Objects.equals(this.whoChangedOnSale, other.whoChangedOnSale)
                && java.util.Objects.equals(this.onSaleChangedAt, other.onSaleChangedAt)
                && java.util.Objects.equals(this.onSaleChangeReason, other.onSaleChangeReason);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.onSale, this.whoChangedOnSale, this.onSaleChangedAt,
                this.onSaleChangeReason);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardSaleChangeLogLog[")
                .append("onSale=").append(this.onSale)
                .append(", whoChangedOnSale=").append(this.whoChangedOnSale)
                .append(", onSaleChangedAt=").append(this.onSaleChangedAt)
                .append(", onSaleChangeReason=").append(this.onSaleChangeReason)
                .append(']').toString();
    }

    public void validate() {
        if (onSale == null) {
            throw new IllegalArgumentException("ProductCardSaleChangeLogLog.onSale is required");
        }

        if (whoChangedOnSale == null) {
            throw new IllegalArgumentException("ProductCardSaleChangeLogLog.whoChangedOnSale is required");
        }

        if (onSaleChangedAt == null) {
            throw new IllegalArgumentException("ProductCardSaleChangeLogLog.onSaleChangedAt is required");
        }

        if (onSaleChangeReason == null) {
            throw new IllegalArgumentException("ProductCardSaleChangeLogLog.onSaleChangeReason is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean onSale;
        private ProductCardSaleChangeLogLogWhoChangedOnSaleValue whoChangedOnSale;
        private OffsetDateTime onSaleChangedAt;
        private String onSaleChangeReason;

        public Builder onSale(Boolean value) {
            this.onSale = value;
            return this;
        }

        public Builder whoChangedOnSale(ProductCardSaleChangeLogLogWhoChangedOnSaleValue value) {
            this.whoChangedOnSale = value;
            return this;
        }

        public Builder onSaleChangedAt(OffsetDateTime value) {
            this.onSaleChangedAt = value;
            return this;
        }

        public Builder onSaleChangeReason(String value) {
            this.onSaleChangeReason = value;
            return this;
        }

        public ProductCardSaleChangeLogLog build() {
            return new ProductCardSaleChangeLogLog(onSale, whoChangedOnSale, onSaleChangedAt,
                    onSaleChangeReason);
        }
    }
}
