package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsPackageCreateFailure {

    @JsonProperty("index")
    private final Integer index;
    @JsonProperty("errors")
    private final List<FieldValidationError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsPackageCreateFailure(@JsonProperty("index") Integer index,
            @JsonProperty("errors") List<FieldValidationError> errors) {
        this.index = index;
        this.errors = errors;
    }

    public Integer index() {
        return this.index;
    }

    public List<FieldValidationError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsPackageCreateFailure)) {
            return false;
        }
        OrdersFbsPackageCreateFailure other = (OrdersFbsPackageCreateFailure) obj;
        return java.util.Objects.equals(this.index, other.index)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.index, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsPackageCreateFailure[")
                .append("index=").append(this.index)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");

    public void validate() {
        if (index == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateFailure.index is required");
        }
        if (index != null && BigDecimal.valueOf(index.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("index minimum 0");
        }

        if (errors == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateFailure.errors is required");
        }
        if (errors != null && errors.size() < 1) {
            throw new IllegalArgumentException("errors minItems 1");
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

        private Integer index;
        private List<FieldValidationError> errors;

        public Builder index(Integer value) {
            this.index = value;
            return this;
        }

        public Builder errors(List<FieldValidationError> value) {
            this.errors = value;
            return this;
        }

        public OrdersFbsPackageCreateFailure build() {
            return new OrdersFbsPackageCreateFailure(index, errors);
        }
    }
}
