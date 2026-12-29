package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BalanceDetails {

    @JsonProperty("sales")
    private final BalanceSales sales;
    @JsonProperty("returns")
    private final BalanceReturns returns;
    @JsonProperty("other")
    private final List<BalanceOtherAccrual> other;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BalanceDetails(@JsonProperty("sales") BalanceSales sales,
            @JsonProperty("returns") BalanceReturns returns,
            @JsonProperty("other") List<BalanceOtherAccrual> other) {
        this.sales = sales;
        this.returns = returns;
        this.other = other;
    }

    public BalanceSales sales() {
        return this.sales;
    }

    public BalanceReturns returns() {
        return this.returns;
    }

    public List<BalanceOtherAccrual> other() {
        return this.other;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BalanceDetails)) {
            return false;
        }
        BalanceDetails other = (BalanceDetails) obj;
        return java.util.Objects.equals(this.sales, other.sales)
                && java.util.Objects.equals(this.returns, other.returns)
                && java.util.Objects.equals(this.other, other.other);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.sales, this.returns, this.other);
    }

    @Override
    public String toString() {
        return new StringBuilder("BalanceDetails[")
                .append("sales=").append(this.sales)
                .append(", returns=").append(this.returns)
                .append(", other=").append(this.other)
                .append(']').toString();
    }

    public void validate() {
        if (sales == null) {
            throw new IllegalArgumentException("BalanceDetails.sales is required");
        }
        if (sales != null) {
            sales.validate();
        }

        if (returns == null) {
            throw new IllegalArgumentException("BalanceDetails.returns is required");
        }
        if (returns != null) {
            returns.validate();
        }

        if (other == null) {
            throw new IllegalArgumentException("BalanceDetails.other is required");
        }
        if (other != null) {
            for (var item2 : other) {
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

        private BalanceSales sales;
        private BalanceReturns returns;
        private List<BalanceOtherAccrual> other;

        public Builder sales(BalanceSales value) {
            this.sales = value;
            return this;
        }

        public Builder returns(BalanceReturns value) {
            this.returns = value;
            return this;
        }

        public Builder other(List<BalanceOtherAccrual> value) {
            this.other = value;
            return this;
        }

        public BalanceDetails build() {
            return new BalanceDetails(sales, returns, other);
        }
    }
}
