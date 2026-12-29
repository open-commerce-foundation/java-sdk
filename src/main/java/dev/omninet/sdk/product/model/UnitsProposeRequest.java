package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class UnitsProposeRequest {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("code")
    private final String code;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("symbol")
    private final String symbol;
    @JsonProperty("description")
    private final String description;
    @JsonProperty("quantity")
    private final UnitsProposeQuantity quantity;
    @JsonProperty("base_unit")
    private final String baseUnit;
    @JsonProperty("factor")
    private final BigDecimal factor;
    @JsonProperty("locales")
    private final List<UnitsProposeUnitLocale> locales;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UnitsProposeRequest(@JsonProperty("request_key") String requestKey,
            @JsonProperty("code") String code,
            @JsonProperty("name") String name,
            @JsonProperty("symbol") String symbol,
            @JsonProperty("description") String description,
            @JsonProperty("quantity") UnitsProposeQuantity quantity,
            @JsonProperty("base_unit") String baseUnit,
            @JsonProperty("factor") BigDecimal factor,
            @JsonProperty("locales") List<UnitsProposeUnitLocale> locales) {
        this.requestKey = requestKey;
        this.code = code;
        this.name = name;
        this.symbol = symbol;
        this.description = description;
        this.quantity = quantity;
        this.baseUnit = baseUnit;
        this.factor = factor;
        this.locales = locales;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String code() {
        return this.code;
    }

    public String name() {
        return this.name;
    }

    public String symbol() {
        return this.symbol;
    }

    public String description() {
        return this.description;
    }

    public UnitsProposeQuantity quantity() {
        return this.quantity;
    }

    public String baseUnit() {
        return this.baseUnit;
    }

    public BigDecimal factor() {
        return this.factor;
    }

    public List<UnitsProposeUnitLocale> locales() {
        return this.locales;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnitsProposeRequest)) {
            return false;
        }
        UnitsProposeRequest other = (UnitsProposeRequest) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.symbol, other.symbol)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.quantity, other.quantity)
                && java.util.Objects.equals(this.baseUnit, other.baseUnit)
                && java.util.Objects.equals(this.factor, other.factor)
                && java.util.Objects.equals(this.locales, other.locales);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.code, this.name, this.symbol, this.description,
                this.quantity, this.baseUnit, this.factor, this.locales);
    }

    @Override
    public String toString() {
        return new StringBuilder("UnitsProposeRequest[")
                .append("requestKey=").append(this.requestKey)
                .append(", code=").append(this.code)
                .append(", name=").append(this.name)
                .append(", symbol=").append(this.symbol)
                .append(", description=").append(this.description)
                .append(", quantity=").append(this.quantity)
                .append(", baseUnit=").append(this.baseUnit)
                .append(", factor=").append(this.factor)
                .append(", locales=").append(this.locales)
                .append(']').toString();
    }

    public void validate() {
        if (code == null) {
            throw new IllegalArgumentException("UnitsProposeRequest.code is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("UnitsProposeRequest.name is required");
        }

        if (symbol == null) {
            throw new IllegalArgumentException("UnitsProposeRequest.symbol is required");
        }

        if (quantity == null) {
            throw new IllegalArgumentException("UnitsProposeRequest.quantity is required");
        }

        if (baseUnit == null) {
            throw new IllegalArgumentException("UnitsProposeRequest.baseUnit is required");
        }

        if (factor == null) {
            throw new IllegalArgumentException("UnitsProposeRequest.factor is required");
        }

        if (locales != null) {
            for (var item2 : locales) {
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

        private String requestKey;
        private String code;
        private String name;
        private String symbol;
        private String description;
        private UnitsProposeQuantity quantity;
        private String baseUnit;
        private BigDecimal factor;
        private List<UnitsProposeUnitLocale> locales;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder code(String value) {
            this.code = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder symbol(String value) {
            this.symbol = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public Builder quantity(UnitsProposeQuantity value) {
            this.quantity = value;
            return this;
        }

        public Builder baseUnit(String value) {
            this.baseUnit = value;
            return this;
        }

        public Builder factor(BigDecimal value) {
            this.factor = value;
            return this;
        }

        public Builder locales(List<UnitsProposeUnitLocale> value) {
            this.locales = value;
            return this;
        }

        public UnitsProposeRequest build() {
            return new UnitsProposeRequest(requestKey, code, name, symbol, description, quantity, baseUnit,
                    factor, locales);
        }
    }
}
