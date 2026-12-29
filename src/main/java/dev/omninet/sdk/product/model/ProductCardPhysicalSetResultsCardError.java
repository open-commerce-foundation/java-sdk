package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetResultsCardError {

    @JsonProperty("error_code")
    private final ProductCardPhysicalSetResultsCardErrorErrorCodeValue errorCode;
    @JsonProperty("error_message")
    private final String errorMessage;
    @JsonProperty("attribute_ids")
    private final List<String> attributeIds;
    @JsonProperty("invalid_field")
    private final CommonCardFieldName invalidField;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetResultsCardError(
            @JsonProperty("error_code") ProductCardPhysicalSetResultsCardErrorErrorCodeValue errorCode,
            @JsonProperty("error_message") String errorMessage,
            @JsonProperty("attribute_ids") List<String> attributeIds,
            @JsonProperty("invalid_field") CommonCardFieldName invalidField) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.attributeIds = attributeIds;
        this.invalidField = invalidField;
    }

    public ProductCardPhysicalSetResultsCardErrorErrorCodeValue errorCode() {
        return this.errorCode;
    }

    public String errorMessage() {
        return this.errorMessage;
    }

    public List<String> attributeIds() {
        return this.attributeIds;
    }

    public CommonCardFieldName invalidField() {
        return this.invalidField;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetResultsCardError)) {
            return false;
        }
        ProductCardPhysicalSetResultsCardError other = (ProductCardPhysicalSetResultsCardError) obj;
        return java.util.Objects.equals(this.errorCode, other.errorCode)
                && java.util.Objects.equals(this.errorMessage, other.errorMessage)
                && java.util.Objects.equals(this.attributeIds, other.attributeIds)
                && java.util.Objects.equals(this.invalidField, other.invalidField);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.errorCode, this.errorMessage, this.attributeIds,
                this.invalidField);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetResultsCardError[")
                .append("errorCode=").append(this.errorCode)
                .append(", errorMessage=").append(this.errorMessage)
                .append(", attributeIds=").append(this.attributeIds)
                .append(", invalidField=").append(this.invalidField)
                .append(']').toString();
    }

    public void validate() {
        if (errorCode == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetResultsCardError.errorCode is required");
        }

        if (errorMessage == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetResultsCardError.errorMessage is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ProductCardPhysicalSetResultsCardErrorErrorCodeValue errorCode;
        private String errorMessage;
        private List<String> attributeIds;
        private CommonCardFieldName invalidField;

        public Builder errorCode(ProductCardPhysicalSetResultsCardErrorErrorCodeValue value) {
            this.errorCode = value;
            return this;
        }

        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        public Builder attributeIds(List<String> value) {
            this.attributeIds = value;
            return this;
        }

        public Builder invalidField(CommonCardFieldName value) {
            this.invalidField = value;
            return this;
        }

        public ProductCardPhysicalSetResultsCardError build() {
            return new ProductCardPhysicalSetResultsCardError(errorCode, errorMessage, attributeIds,
                    invalidField);
        }
    }
}
