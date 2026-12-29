package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListSampleInput {

    @JsonProperty("src_seller_sku_id")
    private final String srcSellerSkuId;
    @JsonProperty("sample_type")
    private final ProductCardPhysicalListSampleType sampleType;
    @JsonProperty("name_suffix")
    private final String nameSuffix;
    @JsonProperty("condition_notes")
    private final String conditionNotes;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListSampleInput(@JsonProperty("src_seller_sku_id") String srcSellerSkuId,
            @JsonProperty("sample_type") ProductCardPhysicalListSampleType sampleType,
            @JsonProperty("name_suffix") String nameSuffix,
            @JsonProperty("condition_notes") String conditionNotes) {
        this.srcSellerSkuId = srcSellerSkuId;
        this.sampleType = sampleType;
        this.nameSuffix = nameSuffix;
        this.conditionNotes = conditionNotes;
    }

    public String srcSellerSkuId() {
        return this.srcSellerSkuId;
    }

    public ProductCardPhysicalListSampleType sampleType() {
        return this.sampleType;
    }

    public String nameSuffix() {
        return this.nameSuffix;
    }

    public String conditionNotes() {
        return this.conditionNotes;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListSampleInput)) {
            return false;
        }
        ProductCardPhysicalListSampleInput other = (ProductCardPhysicalListSampleInput) obj;
        return java.util.Objects.equals(this.srcSellerSkuId, other.srcSellerSkuId)
                && java.util.Objects.equals(this.sampleType, other.sampleType)
                && java.util.Objects.equals(this.nameSuffix, other.nameSuffix)
                && java.util.Objects.equals(this.conditionNotes, other.conditionNotes);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.srcSellerSkuId, this.sampleType, this.nameSuffix,
                this.conditionNotes);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListSampleInput[")
                .append("srcSellerSkuId=").append(this.srcSellerSkuId)
                .append(", sampleType=").append(this.sampleType)
                .append(", nameSuffix=").append(this.nameSuffix)
                .append(", conditionNotes=").append(this.conditionNotes)
                .append(']').toString();
    }

    public void validate() {
        if (srcSellerSkuId == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalListSampleInput.srcSellerSkuId is required");
        }

        if (sampleType == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListSampleInput.sampleType is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String srcSellerSkuId;
        private ProductCardPhysicalListSampleType sampleType;
        private String nameSuffix;
        private String conditionNotes;

        public Builder srcSellerSkuId(String value) {
            this.srcSellerSkuId = value;
            return this;
        }

        public Builder sampleType(ProductCardPhysicalListSampleType value) {
            this.sampleType = value;
            return this;
        }

        public Builder nameSuffix(String value) {
            this.nameSuffix = value;
            return this;
        }

        public Builder conditionNotes(String value) {
            this.conditionNotes = value;
            return this;
        }

        public ProductCardPhysicalListSampleInput build() {
            return new ProductCardPhysicalListSampleInput(srcSellerSkuId, sampleType, nameSuffix,
                    conditionNotes);
        }
    }
}
