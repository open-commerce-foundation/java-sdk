package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderPriceByDateResponse {

    @JsonProperty("date")
    private final OffsetDateTime date;
    @JsonProperty("prices")
    private final List<CrossBorderPriceByDateItem> prices;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Integer total;
    @JsonProperty("errors")
    private final List<CrossBorderFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderPriceByDateResponse(@JsonProperty("date") OffsetDateTime date,
            @JsonProperty("prices") List<CrossBorderPriceByDateItem> prices,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Integer total,
            @JsonProperty("errors") List<CrossBorderFieldError> errors) {
        this.date = date;
        this.prices = prices;
        this.nextCursor = nextCursor;
        this.total = total;
        this.errors = errors;
    }

    public OffsetDateTime date() {
        return this.date;
    }

    public List<CrossBorderPriceByDateItem> prices() {
        return this.prices;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Integer total() {
        return this.total;
    }

    public List<CrossBorderFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderPriceByDateResponse)) {
            return false;
        }
        CrossBorderPriceByDateResponse other = (CrossBorderPriceByDateResponse) obj;
        return java.util.Objects.equals(this.date, other.date)
                && java.util.Objects.equals(this.prices, other.prices)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.date, this.prices, this.nextCursor, this.total, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderPriceByDateResponse[")
                .append("date=").append(this.date)
                .append(", prices=").append(this.prices)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(", errors=").append(this.errors)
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

        private OffsetDateTime date;
        private List<CrossBorderPriceByDateItem> prices;
        private String nextCursor;
        private Integer total;
        private List<CrossBorderFieldError> errors;

        public Builder date(OffsetDateTime value) {
            this.date = value;
            return this;
        }

        public Builder prices(List<CrossBorderPriceByDateItem> value) {
            this.prices = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder total(Integer value) {
            this.total = value;
            return this;
        }

        public Builder errors(List<CrossBorderFieldError> value) {
            this.errors = value;
            return this;
        }

        public CrossBorderPriceByDateResponse build() {
            return new CrossBorderPriceByDateResponse(date, prices, nextCursor, total, errors);
        }
    }
}
