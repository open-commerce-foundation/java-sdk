package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderExemplarUpdateRequest {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("exemplar")
    private final OrderExemplar exemplar;
    @JsonProperty("merchant_price")
    private final Long merchantPrice;
    @JsonProperty("currency_code")
    private final CommonCurrency currencyCode;
    @JsonProperty("vat")
    private final CommonVat vat;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderExemplarUpdateRequest(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("exemplar") OrderExemplar exemplar,
            @JsonProperty("merchant_price") Long merchantPrice,
            @JsonProperty("currency_code") CommonCurrency currencyCode,
            @JsonProperty("vat") CommonVat vat) {
        this.merchantOrderId = merchantOrderId;
        this.productId = productId;
        this.offerId = offerId;
        this.exemplar = exemplar;
        this.merchantPrice = merchantPrice;
        this.currencyCode = currencyCode;
        this.vat = vat;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public OrderExemplar exemplar() {
        return this.exemplar;
    }

    public Long merchantPrice() {
        return this.merchantPrice;
    }

    public CommonCurrency currencyCode() {
        return this.currencyCode;
    }

    public CommonVat vat() {
        return this.vat;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderExemplarUpdateRequest)) {
            return false;
        }
        OrderExemplarUpdateRequest other = (OrderExemplarUpdateRequest) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.exemplar, other.exemplar)
                && java.util.Objects.equals(this.merchantPrice, other.merchantPrice)
                && java.util.Objects.equals(this.currencyCode, other.currencyCode)
                && java.util.Objects.equals(this.vat, other.vat);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.productId, this.offerId, this.exemplar,
                this.merchantPrice, this.currencyCode, this.vat);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderExemplarUpdateRequest[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", exemplar=").append(this.exemplar)
                .append(", merchantPrice=").append(this.merchantPrice)
                .append(", currencyCode=").append(this.currencyCode)
                .append(", vat=").append(this.vat)
                .append(']').toString();
    }

    public void validate() {
        if (exemplar != null) {
            exemplar.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String productId;
        private String offerId;
        private OrderExemplar exemplar;
        private Long merchantPrice;
        private CommonCurrency currencyCode;
        private CommonVat vat;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder exemplar(OrderExemplar value) {
            this.exemplar = value;
            return this;
        }

        public Builder merchantPrice(Long value) {
            this.merchantPrice = value;
            return this;
        }

        public Builder currencyCode(CommonCurrency value) {
            this.currencyCode = value;
            return this;
        }

        public Builder vat(CommonVat value) {
            this.vat = value;
            return this;
        }

        public OrderExemplarUpdateRequest build() {
            return new OrderExemplarUpdateRequest(merchantOrderId, productId, offerId, exemplar,
                    merchantPrice, currencyCode, vat);
        }
    }
}
