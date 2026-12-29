package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AccrualApplicability {

    @JsonProperty("category_ids")
    private final List<String> categoryIds;
    @JsonProperty("reversible_on_return")
    private final Boolean reversibleOnReturn;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AccrualApplicability(@JsonProperty("category_ids") List<String> categoryIds,
            @JsonProperty("reversible_on_return") Boolean reversibleOnReturn) {
        this.categoryIds = categoryIds;
        this.reversibleOnReturn = reversibleOnReturn;
    }

    public List<String> categoryIds() {
        return this.categoryIds;
    }

    public Boolean reversibleOnReturn() {
        return this.reversibleOnReturn;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccrualApplicability)) {
            return false;
        }
        AccrualApplicability other = (AccrualApplicability) obj;
        return java.util.Objects.equals(this.categoryIds, other.categoryIds)
                && java.util.Objects.equals(this.reversibleOnReturn, other.reversibleOnReturn);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.categoryIds, this.reversibleOnReturn);
    }

    @Override
    public String toString() {
        return new StringBuilder("AccrualApplicability[")
                .append("categoryIds=").append(this.categoryIds)
                .append(", reversibleOnReturn=").append(this.reversibleOnReturn)
                .append(']').toString();
    }

    public void validate() {
        if (reversibleOnReturn == null) {
            throw new IllegalArgumentException("AccrualApplicability.reversibleOnReturn is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<String> categoryIds;
        private Boolean reversibleOnReturn;

        public Builder categoryIds(List<String> value) {
            this.categoryIds = value;
            return this;
        }

        public Builder reversibleOnReturn(Boolean value) {
            this.reversibleOnReturn = value;
            return this;
        }

        public AccrualApplicability build() {
            return new AccrualApplicability(categoryIds, reversibleOnReturn);
        }
    }
}
