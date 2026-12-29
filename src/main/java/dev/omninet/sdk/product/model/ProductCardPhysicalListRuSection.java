package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListRuSection {

    @JsonProperty("okpd2")
    private final String okpd2;
    @JsonProperty("tnved")
    private final String tnved;
    @JsonProperty("gtin")
    private final String gtin;
    @JsonProperty("vat")
    private final BigDecimal vat;
    @JsonProperty("marking_mode")
    private final ProductCardPhysicalListRuSectionMarkingModeValue markingMode;
    @JsonProperty("fire_hazard_class")
    private final ProductCardPhysicalListFireHazardClass fireHazardClass;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListRuSection(@JsonProperty("okpd2") String okpd2,
            @JsonProperty("tnved") String tnved,
            @JsonProperty("gtin") String gtin,
            @JsonProperty("vat") BigDecimal vat,
            @JsonProperty("marking_mode") ProductCardPhysicalListRuSectionMarkingModeValue markingMode,
            @JsonProperty("fire_hazard_class") ProductCardPhysicalListFireHazardClass fireHazardClass) {
        this.okpd2 = okpd2;
        this.tnved = tnved;
        this.gtin = gtin;
        this.vat = vat;
        this.markingMode = markingMode;
        this.fireHazardClass = fireHazardClass;
    }

    public String okpd2() {
        return this.okpd2;
    }

    public String tnved() {
        return this.tnved;
    }

    public String gtin() {
        return this.gtin;
    }

    public BigDecimal vat() {
        return this.vat;
    }

    public ProductCardPhysicalListRuSectionMarkingModeValue markingMode() {
        return this.markingMode;
    }

    public ProductCardPhysicalListFireHazardClass fireHazardClass() {
        return this.fireHazardClass;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListRuSection)) {
            return false;
        }
        ProductCardPhysicalListRuSection other = (ProductCardPhysicalListRuSection) obj;
        return java.util.Objects.equals(this.okpd2, other.okpd2)
                && java.util.Objects.equals(this.tnved, other.tnved)
                && java.util.Objects.equals(this.gtin, other.gtin)
                && java.util.Objects.equals(this.vat, other.vat)
                && java.util.Objects.equals(this.markingMode, other.markingMode)
                && java.util.Objects.equals(this.fireHazardClass, other.fireHazardClass);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.okpd2, this.tnved, this.gtin, this.vat, this.markingMode,
                this.fireHazardClass);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListRuSection[")
                .append("okpd2=").append(this.okpd2)
                .append(", tnved=").append(this.tnved)
                .append(", gtin=").append(this.gtin)
                .append(", vat=").append(this.vat)
                .append(", markingMode=").append(this.markingMode)
                .append(", fireHazardClass=").append(this.fireHazardClass)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String okpd2;
        private String tnved;
        private String gtin;
        private BigDecimal vat;
        private ProductCardPhysicalListRuSectionMarkingModeValue markingMode;
        private ProductCardPhysicalListFireHazardClass fireHazardClass;

        public Builder okpd2(String value) {
            this.okpd2 = value;
            return this;
        }

        public Builder tnved(String value) {
            this.tnved = value;
            return this;
        }

        public Builder gtin(String value) {
            this.gtin = value;
            return this;
        }

        public Builder vat(BigDecimal value) {
            this.vat = value;
            return this;
        }

        public Builder markingMode(ProductCardPhysicalListRuSectionMarkingModeValue value) {
            this.markingMode = value;
            return this;
        }

        public Builder fireHazardClass(ProductCardPhysicalListFireHazardClass value) {
            this.fireHazardClass = value;
            return this;
        }

        public ProductCardPhysicalListRuSection build() {
            return new ProductCardPhysicalListRuSection(okpd2, tnved, gtin, vat, markingMode,
                    fireHazardClass);
        }
    }
}
