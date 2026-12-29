package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderCustomsCalculateResponse {

    @JsonProperty("price")
    private final Long price;
    @JsonProperty("currency")
    private final String currency;
    @JsonProperty("errors")
    private final List<CrossBorderFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderCustomsCalculateResponse(@JsonProperty("price") Long price,
            @JsonProperty("currency") String currency,
            @JsonProperty("errors") List<CrossBorderFieldError> errors) {
        this.price = price;
        this.currency = currency;
        this.errors = errors;
    }

    public Long price() {
        return this.price;
    }

    public String currency() {
        return this.currency;
    }

    public List<CrossBorderFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderCustomsCalculateResponse)) {
            return false;
        }
        CrossBorderCustomsCalculateResponse other = (CrossBorderCustomsCalculateResponse) obj;
        return java.util.Objects.equals(this.price, other.price)
                && java.util.Objects.equals(this.currency, other.currency)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.price, this.currency, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderCustomsCalculateResponse[")
                .append("price=").append(this.price)
                .append(", currency=").append(this.currency)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (currency != null && currency.codePointCount(0, currency.length()) < 3) {
            throw new IllegalArgumentException("currency minLength 3");
        }
        if (currency != null && currency.codePointCount(0, currency.length()) > 3) {
            throw new IllegalArgumentException("currency maxLength 3");
        }

        if (errors == null) {
            throw new IllegalArgumentException("CrossBorderCustomsCalculateResponse.errors is required");
        }
        if (errors != null) {
            for (var item2 : errors) {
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

        private Long price;
        private String currency;
        private List<CrossBorderFieldError> errors;

        public Builder price(Long value) {
            this.price = value;
            return this;
        }

        public Builder currency(String value) {
            this.currency = value;
            return this;
        }

        public Builder errors(List<CrossBorderFieldError> value) {
            this.errors = value;
            return this;
        }

        public CrossBorderCustomsCalculateResponse build() {
            return new CrossBorderCustomsCalculateResponse(price, currency, errors);
        }
    }
}
