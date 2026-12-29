package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductArchiveUpdateError {

    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("error_message")
    private final String errorMessage;
    @JsonProperty("errors")
    private final List<ProductArchiveFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductArchiveUpdateError(@JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("error_message") String errorMessage,
            @JsonProperty("errors") List<ProductArchiveFieldError> errors) {
        this.productId = productId;
        this.offerId = offerId;
        this.errorMessage = errorMessage;
        this.errors = errors;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public String errorMessage() {
        return this.errorMessage;
    }

    public List<ProductArchiveFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductArchiveUpdateError)) {
            return false;
        }
        ProductArchiveUpdateError other = (ProductArchiveUpdateError) obj;
        return java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.errorMessage, other.errorMessage)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.productId, this.offerId, this.errorMessage, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductArchiveUpdateError[")
                .append("productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", errorMessage=").append(this.errorMessage)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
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

        private String productId;
        private String offerId;
        private String errorMessage;
        private List<ProductArchiveFieldError> errors;

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        public Builder errors(List<ProductArchiveFieldError> value) {
            this.errors = value;
            return this;
        }

        public ProductArchiveUpdateError build() {
            return new ProductArchiveUpdateError(productId, offerId, errorMessage, errors);
        }
    }
}
