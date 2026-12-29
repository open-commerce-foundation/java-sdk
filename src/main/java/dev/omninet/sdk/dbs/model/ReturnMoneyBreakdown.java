package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnMoneyBreakdown {

    @JsonProperty("currency_code")
    private final CommonCurrency currencyCode;
    @JsonProperty("product")
    private final Long product;
    @JsonProperty("original_delivery")
    private final Long originalDelivery;
    @JsonProperty("services")
    private final List<ReturnPartialRefundService> services;
    @JsonProperty("partial_product")
    private final Long partialProduct;
    @JsonProperty("partial_delivery")
    private final Long partialDelivery;
    @JsonProperty("partial_services")
    private final List<ReturnPartialRefundService> partialServices;
    @JsonProperty("total")
    private final Long total;
    @JsonProperty("money_returned")
    private final Long moneyReturned;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnMoneyBreakdown(@JsonProperty("currency_code") CommonCurrency currencyCode,
            @JsonProperty("product") Long product,
            @JsonProperty("original_delivery") Long originalDelivery,
            @JsonProperty("services") List<ReturnPartialRefundService> services,
            @JsonProperty("partial_product") Long partialProduct,
            @JsonProperty("partial_delivery") Long partialDelivery,
            @JsonProperty("partial_services") List<ReturnPartialRefundService> partialServices,
            @JsonProperty("total") Long total,
            @JsonProperty("money_returned") Long moneyReturned) {
        this.currencyCode = currencyCode;
        this.product = product;
        this.originalDelivery = originalDelivery;
        this.services = services;
        this.partialProduct = partialProduct;
        this.partialDelivery = partialDelivery;
        this.partialServices = partialServices;
        this.total = total;
        this.moneyReturned = moneyReturned;
    }

    public CommonCurrency currencyCode() {
        return this.currencyCode;
    }

    public Long product() {
        return this.product;
    }

    public Long originalDelivery() {
        return this.originalDelivery;
    }

    public List<ReturnPartialRefundService> services() {
        return this.services;
    }

    public Long partialProduct() {
        return this.partialProduct;
    }

    public Long partialDelivery() {
        return this.partialDelivery;
    }

    public List<ReturnPartialRefundService> partialServices() {
        return this.partialServices;
    }

    public Long total() {
        return this.total;
    }

    public Long moneyReturned() {
        return this.moneyReturned;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnMoneyBreakdown)) {
            return false;
        }
        ReturnMoneyBreakdown other = (ReturnMoneyBreakdown) obj;
        return java.util.Objects.equals(this.currencyCode, other.currencyCode)
                && java.util.Objects.equals(this.product, other.product)
                && java.util.Objects.equals(this.originalDelivery, other.originalDelivery)
                && java.util.Objects.equals(this.services, other.services)
                && java.util.Objects.equals(this.partialProduct, other.partialProduct)
                && java.util.Objects.equals(this.partialDelivery, other.partialDelivery)
                && java.util.Objects.equals(this.partialServices, other.partialServices)
                && java.util.Objects.equals(this.total, other.total)
                && java.util.Objects.equals(this.moneyReturned, other.moneyReturned);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.currencyCode, this.product, this.originalDelivery, this.services,
                this.partialProduct, this.partialDelivery, this.partialServices, this.total,
                this.moneyReturned);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnMoneyBreakdown[")
                .append("currencyCode=").append(this.currencyCode)
                .append(", product=").append(this.product)
                .append(", originalDelivery=").append(this.originalDelivery)
                .append(", services=").append(this.services)
                .append(", partialProduct=").append(this.partialProduct)
                .append(", partialDelivery=").append(this.partialDelivery)
                .append(", partialServices=").append(this.partialServices)
                .append(", total=").append(this.total)
                .append(", moneyReturned=").append(this.moneyReturned)
                .append(']').toString();
    }

    public void validate() {
        if (currencyCode == null) {
            throw new IllegalArgumentException("ReturnMoneyBreakdown.currencyCode is required");
        }

        if (services != null) {
            for (var item2 : services) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (partialServices != null) {
            for (var item2 : partialServices) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (total == null) {
            throw new IllegalArgumentException("ReturnMoneyBreakdown.total is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private CommonCurrency currencyCode;
        private Long product;
        private Long originalDelivery;
        private List<ReturnPartialRefundService> services;
        private Long partialProduct;
        private Long partialDelivery;
        private List<ReturnPartialRefundService> partialServices;
        private Long total;
        private Long moneyReturned;

        public Builder currencyCode(CommonCurrency value) {
            this.currencyCode = value;
            return this;
        }

        public Builder product(Long value) {
            this.product = value;
            return this;
        }

        public Builder originalDelivery(Long value) {
            this.originalDelivery = value;
            return this;
        }

        public Builder services(List<ReturnPartialRefundService> value) {
            this.services = value;
            return this;
        }

        public Builder partialProduct(Long value) {
            this.partialProduct = value;
            return this;
        }

        public Builder partialDelivery(Long value) {
            this.partialDelivery = value;
            return this;
        }

        public Builder partialServices(List<ReturnPartialRefundService> value) {
            this.partialServices = value;
            return this;
        }

        public Builder total(Long value) {
            this.total = value;
            return this;
        }

        public Builder moneyReturned(Long value) {
            this.moneyReturned = value;
            return this;
        }

        public ReturnMoneyBreakdown build() {
            return new ReturnMoneyBreakdown(currencyCode, product, originalDelivery, services, partialProduct,
                    partialDelivery, partialServices, total, moneyReturned);
        }
    }
}
