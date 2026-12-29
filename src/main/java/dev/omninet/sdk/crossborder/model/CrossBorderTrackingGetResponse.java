package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderTrackingGetResponse {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("parcels")
    private final List<CrossBorderTrackingParcel> parcels;
    @JsonProperty("errors")
    private final List<CrossBorderFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderTrackingGetResponse(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("product_id") String productId,
            @JsonProperty("offer_id") String offerId,
            @JsonProperty("parcels") List<CrossBorderTrackingParcel> parcels,
            @JsonProperty("errors") List<CrossBorderFieldError> errors) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.productId = productId;
        this.offerId = offerId;
        this.parcels = parcels;
        this.errors = errors;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public String productId() {
        return this.productId;
    }

    public String offerId() {
        return this.offerId;
    }

    public List<CrossBorderTrackingParcel> parcels() {
        return this.parcels;
    }

    public List<CrossBorderFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderTrackingGetResponse)) {
            return false;
        }
        CrossBorderTrackingGetResponse other = (CrossBorderTrackingGetResponse) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.parcels, other.parcels)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.productId, this.offerId,
                this.parcels, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderTrackingGetResponse[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", productId=").append(this.productId)
                .append(", offerId=").append(this.offerId)
                .append(", parcels=").append(this.parcels)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (parcels != null) {
            for (var item2 : parcels) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (errors == null) {
            throw new IllegalArgumentException("CrossBorderTrackingGetResponse.errors is required");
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
        private String productId;
        private String offerId;
        private List<CrossBorderTrackingParcel> parcels;
        private List<CrossBorderFieldError> errors;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder parcels(List<CrossBorderTrackingParcel> value) {
            this.parcels = value;
            return this;
        }

        public Builder errors(List<CrossBorderFieldError> value) {
            this.errors = value;
            return this;
        }

        public CrossBorderTrackingGetResponse build() {
            return new CrossBorderTrackingGetResponse(merchantOrderId, clientOrderId, productId, offerId,
                    parcels, errors);
        }
    }
}
