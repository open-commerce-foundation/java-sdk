package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardsCapabilitiesRequiredFields {

    @JsonProperty("physical")
    private final List<CommonCardFieldName> physical;
    @JsonProperty("digital")
    private final List<CommonCardFieldName> digital;
    @JsonProperty("service")
    private final List<CommonCardFieldName> service;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardsCapabilitiesRequiredFields(
            @JsonProperty("physical") List<CommonCardFieldName> physical,
            @JsonProperty("digital") List<CommonCardFieldName> digital,
            @JsonProperty("service") List<CommonCardFieldName> service) {
        this.physical = physical;
        this.digital = digital;
        this.service = service;
    }

    public List<CommonCardFieldName> physical() {
        return this.physical;
    }

    public List<CommonCardFieldName> digital() {
        return this.digital;
    }

    public List<CommonCardFieldName> service() {
        return this.service;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardsCapabilitiesRequiredFields)) {
            return false;
        }
        ProductCardsCapabilitiesRequiredFields other = (ProductCardsCapabilitiesRequiredFields) obj;
        return java.util.Objects.equals(this.physical, other.physical)
                && java.util.Objects.equals(this.digital, other.digital)
                && java.util.Objects.equals(this.service, other.service);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.physical, this.digital, this.service);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardsCapabilitiesRequiredFields[")
                .append("physical=").append(this.physical)
                .append(", digital=").append(this.digital)
                .append(", service=").append(this.service)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<CommonCardFieldName> physical;
        private List<CommonCardFieldName> digital;
        private List<CommonCardFieldName> service;

        public Builder physical(List<CommonCardFieldName> value) {
            this.physical = value;
            return this;
        }

        public Builder digital(List<CommonCardFieldName> value) {
            this.digital = value;
            return this;
        }

        public Builder service(List<CommonCardFieldName> value) {
            this.service = value;
            return this;
        }

        public ProductCardsCapabilitiesRequiredFields build() {
            return new ProductCardsCapabilitiesRequiredFields(physical, digital, service);
        }
    }
}
