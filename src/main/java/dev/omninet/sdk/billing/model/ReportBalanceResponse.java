package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReportBalanceResponse {

    @JsonProperty("opening_balance")
    private final Money openingBalance;
    @JsonProperty("closing_balance")
    private final Money closingBalance;
    @JsonProperty("accrued_amount")
    private final Money accruedAmount;
    @JsonProperty("paid_amount")
    private final Money paidAmount;
    @JsonProperty("details")
    private final BalanceDetails details;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReportBalanceResponse(@JsonProperty("opening_balance") Money openingBalance,
            @JsonProperty("closing_balance") Money closingBalance,
            @JsonProperty("accrued_amount") Money accruedAmount,
            @JsonProperty("paid_amount") Money paidAmount,
            @JsonProperty("details") BalanceDetails details) {
        this.openingBalance = openingBalance;
        this.closingBalance = closingBalance;
        this.accruedAmount = accruedAmount;
        this.paidAmount = paidAmount;
        this.details = details;
    }

    public Money openingBalance() {
        return this.openingBalance;
    }

    public Money closingBalance() {
        return this.closingBalance;
    }

    public Money accruedAmount() {
        return this.accruedAmount;
    }

    public Money paidAmount() {
        return this.paidAmount;
    }

    public BalanceDetails details() {
        return this.details;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportBalanceResponse)) {
            return false;
        }
        ReportBalanceResponse other = (ReportBalanceResponse) obj;
        return java.util.Objects.equals(this.openingBalance, other.openingBalance)
                && java.util.Objects.equals(this.closingBalance, other.closingBalance)
                && java.util.Objects.equals(this.accruedAmount, other.accruedAmount)
                && java.util.Objects.equals(this.paidAmount, other.paidAmount)
                && java.util.Objects.equals(this.details, other.details);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.openingBalance, this.closingBalance, this.accruedAmount,
                this.paidAmount, this.details);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReportBalanceResponse[")
                .append("openingBalance=").append(this.openingBalance)
                .append(", closingBalance=").append(this.closingBalance)
                .append(", accruedAmount=").append(this.accruedAmount)
                .append(", paidAmount=").append(this.paidAmount)
                .append(", details=").append(this.details)
                .append(']').toString();
    }

    public void validate() {
        if (openingBalance == null) {
            throw new IllegalArgumentException("ReportBalanceResponse.openingBalance is required");
        }
        if (openingBalance != null) {
            openingBalance.validate();
        }

        if (closingBalance == null) {
            throw new IllegalArgumentException("ReportBalanceResponse.closingBalance is required");
        }
        if (closingBalance != null) {
            closingBalance.validate();
        }

        if (accruedAmount == null) {
            throw new IllegalArgumentException("ReportBalanceResponse.accruedAmount is required");
        }
        if (accruedAmount != null) {
            accruedAmount.validate();
        }

        if (paidAmount == null) {
            throw new IllegalArgumentException("ReportBalanceResponse.paidAmount is required");
        }
        if (paidAmount != null) {
            paidAmount.validate();
        }

        if (details == null) {
            throw new IllegalArgumentException("ReportBalanceResponse.details is required");
        }
        if (details != null) {
            details.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Money openingBalance;
        private Money closingBalance;
        private Money accruedAmount;
        private Money paidAmount;
        private BalanceDetails details;

        public Builder openingBalance(Money value) {
            this.openingBalance = value;
            return this;
        }

        public Builder closingBalance(Money value) {
            this.closingBalance = value;
            return this;
        }

        public Builder accruedAmount(Money value) {
            this.accruedAmount = value;
            return this;
        }

        public Builder paidAmount(Money value) {
            this.paidAmount = value;
            return this;
        }

        public Builder details(BalanceDetails value) {
            this.details = value;
            return this;
        }

        public ReportBalanceResponse build() {
            return new ReportBalanceResponse(openingBalance, closingBalance, accruedAmount, paidAmount,
                    details);
        }
    }
}
