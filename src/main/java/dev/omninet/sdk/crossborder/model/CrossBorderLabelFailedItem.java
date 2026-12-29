package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderLabelFailedItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("errors")
    private final List<CrossBorderFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderLabelFailedItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("errors") List<CrossBorderFieldError> errors) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.errors = errors;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public List<CrossBorderFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderLabelFailedItem)) {
            return false;
        }
        CrossBorderLabelFailedItem other = (CrossBorderLabelFailedItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderLabelFailedItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("CrossBorderLabelFailedItem.merchantOrderId is required");
        }

        if (errors == null) {
            throw new IllegalArgumentException("CrossBorderLabelFailedItem.errors is required");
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

        private String merchantOrderId;
        private String clientOrderId;
        private List<CrossBorderFieldError> errors;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder errors(List<CrossBorderFieldError> value) {
            this.errors = value;
            return this;
        }

        public CrossBorderLabelFailedItem build() {
            return new CrossBorderLabelFailedItem(merchantOrderId, clientOrderId, errors);
        }
    }
}
