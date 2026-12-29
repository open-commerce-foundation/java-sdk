package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderPostingProduct {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("product_name")
    private final String productName;
    @JsonProperty("prices")
    private final List<OrderLinePrice> prices;
    @JsonProperty("exemplar")
    private final OrderExemplar exemplar;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderPostingProduct(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("product_name") String productName,
            @JsonProperty("prices") List<OrderLinePrice> prices,
            @JsonProperty("exemplar") OrderExemplar exemplar) {
        this.productId = productId;
        this.offerId = offerId;
        this.productName = productName;
        this.prices = prices;
        this.exemplar = exemplar;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public String productName() {
        return this.productName;
    }

    public List<OrderLinePrice> prices() {
        return this.prices;
    }

    public OrderExemplar exemplar() {
        return this.exemplar;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderPostingProduct)) {
            return false;
        }
        OrderPostingProduct other = (OrderPostingProduct) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.productName, other.productName)
                && java.util.Objects.equals(this.prices, other.prices)
                && java.util.Objects.equals(this.exemplar, other.exemplar);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.productName, this.prices,
                this.exemplar);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderPostingProduct[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", productName=").append(this.productName)
                .append(", prices=").append(this.prices)
                .append(", exemplar=").append(this.exemplar)
                .append(']').toString();
    }

    public void validate() {
        if (prices != null) {
            for (var item2 : prices) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (exemplar != null) {
            exemplar.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String productId;
        private String offerId;
        private String productName;
        private List<OrderLinePrice> prices;
        private OrderExemplar exemplar;

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder productName(String value) {
            this.productName = value;
            return this;
        }

        public Builder prices(List<OrderLinePrice> value) {
            this.prices = value;
            return this;
        }

        public Builder exemplar(OrderExemplar value) {
            this.exemplar = value;
            return this;
        }

        public OrderPostingProduct build() {
            return new OrderPostingProduct(productId, offerId, productName, prices, exemplar);
        }
    }
}
