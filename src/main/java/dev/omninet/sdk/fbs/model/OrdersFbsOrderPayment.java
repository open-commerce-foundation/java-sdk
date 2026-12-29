package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderPayment {

    @JsonProperty("payment_type")
    private final OrdersFbsOrderPaymentType paymentType;
    @JsonProperty("payment_status")
    private final OrdersFbsOrderPaymentStatus paymentStatus;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderPayment(@JsonProperty("payment_type") OrdersFbsOrderPaymentType paymentType,
            @JsonProperty("payment_status") OrdersFbsOrderPaymentStatus paymentStatus) {
        this.paymentType = paymentType;
        this.paymentStatus = paymentStatus;
    }

    public OrdersFbsOrderPaymentType paymentType() {
        return this.paymentType;
    }

    public OrdersFbsOrderPaymentStatus paymentStatus() {
        return this.paymentStatus;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderPayment)) {
            return false;
        }
        OrdersFbsOrderPayment other = (OrdersFbsOrderPayment) obj;
        return java.util.Objects.equals(this.paymentType, other.paymentType)
                && java.util.Objects.equals(this.paymentStatus, other.paymentStatus);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.paymentType, this.paymentStatus);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderPayment[")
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

        private OrdersFbsOrderPaymentType paymentType;
        private OrdersFbsOrderPaymentStatus paymentStatus;

        public Builder paymentType(OrdersFbsOrderPaymentType value) {
            this.paymentType = value;
            return this;
        }

        public Builder paymentStatus(OrdersFbsOrderPaymentStatus value) {
            this.paymentStatus = value;
            return this;
        }

        public OrdersFbsOrderPayment build() {
            return new OrdersFbsOrderPayment(paymentType, paymentStatus);
        }
    }
}
