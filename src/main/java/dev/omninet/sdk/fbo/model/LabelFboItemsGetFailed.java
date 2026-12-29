package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LabelFboItemsGetFailed {

    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("errors")
    private final List<LabelItemsGetFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LabelFboItemsGetFailed(@JsonProperty("offer_id") String offerId,
            @JsonProperty("product_id") String productId,
            @JsonProperty("errors") List<LabelItemsGetFieldError> errors) {
        this.offerId = offerId;
        this.productId = productId;
        this.errors = errors;
    }

    public String offerId() {
        return this.offerId;
    }

    public String productId() {
        return this.productId;
    }

    public List<LabelItemsGetFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelFboItemsGetFailed)) {
            return false;
        }
        LabelFboItemsGetFailed other = (LabelFboItemsGetFailed) obj;
        return java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.offerId, this.productId, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("LabelFboItemsGetFailed[")
                .append("offerId=").append(this.offerId)
                .append(", productId=").append(this.productId)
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

        private String offerId;
        private String productId;
        private List<LabelItemsGetFieldError> errors;

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder errors(List<LabelItemsGetFieldError> value) {
            this.errors = value;
            return this;
        }

        public LabelFboItemsGetFailed build() {
            return new LabelFboItemsGetFailed(offerId, productId, errors);
        }
    }
}
