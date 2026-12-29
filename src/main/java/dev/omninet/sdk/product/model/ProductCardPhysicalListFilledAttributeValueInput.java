package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListFilledAttributeValueInput {

    @JsonProperty("value_id")
    private final String valueId;
    @JsonProperty("text")
    private final String text;
    @JsonProperty("number")
    private final BigDecimal number;
    @JsonProperty("unit_code")
    private final String unitCode;
    @JsonProperty("bool")
    private final Boolean bool;
    @JsonProperty("color_hex")
    private final String colorHex;
    @JsonProperty("locales")
    private final List<CommonFilledAttributeValueInputLocale> locales;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListFilledAttributeValueInput(@JsonProperty("value_id") String valueId,
            @JsonProperty("text") String text,
            @JsonProperty("number") BigDecimal number,
            @JsonProperty("unit_code") String unitCode,
            @JsonProperty("bool") Boolean bool,
            @JsonProperty("color_hex") String colorHex,
            @JsonProperty("locales") List<CommonFilledAttributeValueInputLocale> locales) {
        this.valueId = valueId;
        this.text = text;
        this.number = number;
        this.unitCode = unitCode;
        this.bool = bool;
        this.colorHex = colorHex;
        this.locales = locales;
    }

    public String valueId() {
        return this.valueId;
    }

    public String text() {
        return this.text;
    }

    public BigDecimal number() {
        return this.number;
    }

    public String unitCode() {
        return this.unitCode;
    }

    public Boolean bool() {
        return this.bool;
    }

    public String colorHex() {
        return this.colorHex;
    }

    public List<CommonFilledAttributeValueInputLocale> locales() {
        return this.locales;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListFilledAttributeValueInput)) {
            return false;
        }
        ProductCardPhysicalListFilledAttributeValueInput other = (ProductCardPhysicalListFilledAttributeValueInput) obj;
        return java.util.Objects.equals(this.valueId, other.valueId)
                && java.util.Objects.equals(this.text, other.text)
                && java.util.Objects.equals(this.number, other.number)
                && java.util.Objects.equals(this.unitCode, other.unitCode)
                && java.util.Objects.equals(this.bool, other.bool)
                && java.util.Objects.equals(this.colorHex, other.colorHex)
                && java.util.Objects.equals(this.locales, other.locales);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.valueId, this.text, this.number, this.unitCode, this.bool,
                this.colorHex, this.locales);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListFilledAttributeValueInput[")
                .append("valueId=").append(this.valueId)
                .append(", text=").append(this.text)
                .append(", number=").append(this.number)
                .append(", unitCode=").append(this.unitCode)
                .append(", bool=").append(this.bool)
                .append(", colorHex=").append(this.colorHex)
                .append(", locales=").append(this.locales)
                .append(']').toString();
    }

    public void validate() {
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

        private String valueId;
        private String text;
        private BigDecimal number;
        private String unitCode;
        private Boolean bool;
        private String colorHex;
        private List<CommonFilledAttributeValueInputLocale> locales;

        public Builder valueId(String value) {
            this.valueId = value;
            return this;
        }

        public Builder text(String value) {
            this.text = value;
            return this;
        }

        public Builder number(BigDecimal value) {
            this.number = value;
            return this;
        }

        public Builder unitCode(String value) {
            this.unitCode = value;
            return this;
        }

        public Builder bool(Boolean value) {
            this.bool = value;
            return this;
        }

        public Builder colorHex(String value) {
            this.colorHex = value;
            return this;
        }

        public Builder locales(List<CommonFilledAttributeValueInputLocale> value) {
            this.locales = value;
            return this;
        }

        public ProductCardPhysicalListFilledAttributeValueInput build() {
            return new ProductCardPhysicalListFilledAttributeValueInput(valueId, text, number, unitCode, bool,
                    colorHex, locales);
        }
    }
}
