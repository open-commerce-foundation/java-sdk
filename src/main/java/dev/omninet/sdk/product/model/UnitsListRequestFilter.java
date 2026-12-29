package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class UnitsListRequestFilter {

    @JsonProperty("quantity")
    private final UnitsListQuantity quantity;
    @JsonProperty("unit_codes")
    private final List<String> unitCodes;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UnitsListRequestFilter(@JsonProperty("quantity") UnitsListQuantity quantity,
            @JsonProperty("unit_codes") List<String> unitCodes) {
        this.quantity = quantity;
        this.unitCodes = unitCodes;
    }

    public UnitsListQuantity quantity() {
        return this.quantity;
    }

    public List<String> unitCodes() {
        return this.unitCodes;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnitsListRequestFilter)) {
            return false;
        }
        UnitsListRequestFilter other = (UnitsListRequestFilter) obj;
        return java.util.Objects.equals(this.quantity, other.quantity)
                && java.util.Objects.equals(this.unitCodes, other.unitCodes);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.quantity, this.unitCodes);
    }

    @Override
    public String toString() {
        return new StringBuilder("UnitsListRequestFilter[")
                .append("quantity=").append(this.quantity)
                .append(", unitCodes=").append(this.unitCodes)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private UnitsListQuantity quantity;
        private List<String> unitCodes;

        public Builder quantity(UnitsListQuantity value) {
            this.quantity = value;
            return this;
        }

        public Builder unitCodes(List<String> value) {
            this.unitCodes = value;
            return this;
        }

        public UnitsListRequestFilter build() {
            return new UnitsListRequestFilter(quantity, unitCodes);
        }
    }
}
