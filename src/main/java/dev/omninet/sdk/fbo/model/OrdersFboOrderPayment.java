package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFboOrderPayment {

    @JsonProperty("payment_type")
    private final OrdersFboOrderPaymentType paymentType;
    @JsonProperty("payment_status")
    private final OrdersFboOrderPaymentStatus paymentStatus;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFboOrderPayment(@JsonProperty("payment_type") OrdersFboOrderPaymentType paymentType,
            @JsonProperty("payment_status") OrdersFboOrderPaymentStatus paymentStatus) {
        this.paymentType = paymentType;
        this.paymentStatus = paymentStatus;
    }

    public OrdersFboOrderPaymentType paymentType() {
        return this.paymentType;
    }

    public OrdersFboOrderPaymentStatus paymentStatus() {
        return this.paymentStatus;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFboOrderPayment)) {
            return false;
        }
        OrdersFboOrderPayment other = (OrdersFboOrderPayment) obj;
        return java.util.Objects.equals(this.paymentType, other.paymentType)
                && java.util.Objects.equals(this.paymentStatus, other.paymentStatus);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.paymentType, this.paymentStatus);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFboOrderPayment[")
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

        private OrdersFboOrderPaymentType paymentType;
        private OrdersFboOrderPaymentStatus paymentStatus;

        public Builder paymentType(OrdersFboOrderPaymentType value) {
            this.paymentType = value;
            return this;
        }

        public Builder paymentStatus(OrdersFboOrderPaymentStatus value) {
            this.paymentStatus = value;
            return this;
        }

        public OrdersFboOrderPayment build() {
            return new OrdersFboOrderPayment(paymentType, paymentStatus);
        }
    }
}
