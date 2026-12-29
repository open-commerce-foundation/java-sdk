package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderPayment {

    @JsonProperty("payment_type")
    private final OrderPaymentType paymentType;
    @JsonProperty("payment_status")
    private final OrderPaymentStatus paymentStatus;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderPayment(@JsonProperty("payment_type") OrderPaymentType paymentType,
            @JsonProperty("payment_status") OrderPaymentStatus paymentStatus) {
        this.paymentType = paymentType;
        this.paymentStatus = paymentStatus;
    }

    public OrderPaymentType paymentType() {
        return this.paymentType;
    }

    public OrderPaymentStatus paymentStatus() {
        return this.paymentStatus;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderPayment)) {
            return false;
        }
        OrderPayment other = (OrderPayment) obj;
        return java.util.Objects.equals(this.paymentType, other.paymentType)
                && java.util.Objects.equals(this.paymentStatus, other.paymentStatus);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.paymentType, this.paymentStatus);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderPayment[")
                .append("paymentType=").append(this.paymentType)
                .append(", paymentStatus=").append(this.paymentStatus)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OrderPaymentType paymentType;
        private OrderPaymentStatus paymentStatus;

        public Builder paymentType(OrderPaymentType value) {
            this.paymentType = value;
            return this;
        }

        public Builder paymentStatus(OrderPaymentStatus value) {
            this.paymentStatus = value;
            return this;
        }

        public OrderPayment build() {
            return new OrderPayment(paymentType, paymentStatus);
        }
    }
}
