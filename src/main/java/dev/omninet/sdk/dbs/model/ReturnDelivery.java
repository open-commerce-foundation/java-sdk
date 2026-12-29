package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnDelivery {

    @JsonProperty("delivery_type")
    private final ReturnDeliveryType deliveryType;
    @JsonProperty("address_tail")
    private final String addressTail;
    @JsonProperty("comment")
    private final String comment;
    @JsonProperty("return_location_id")
    private final String returnLocationId;
    @JsonProperty("return_code")
    private final String returnCode;
    @JsonProperty("return_barcode_url")
    private final String returnBarcodeUrl;
    @JsonProperty("return_barcode_base64")
    private final String returnBarcodeBase64;
    @JsonProperty("tracking_number")
    private final String trackingNumber;
    @JsonProperty("payer")
    private final ReturnDeliveryPayer payer;
    @JsonProperty("cost")
    private final ReturnMoney cost;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnDelivery(@JsonProperty("delivery_type") ReturnDeliveryType deliveryType,
            @JsonProperty("address_tail") String addressTail,
            @JsonProperty("comment") String comment,
            @JsonProperty("return_location_id") String returnLocationId,
            @JsonProperty("return_code") String returnCode,
            @JsonProperty("return_barcode_url") String returnBarcodeUrl,
            @JsonProperty("return_barcode_base64") String returnBarcodeBase64,
            @JsonProperty("tracking_number") String trackingNumber,
            @JsonProperty("payer") ReturnDeliveryPayer payer,
            @JsonProperty("cost") ReturnMoney cost) {
        this.deliveryType = deliveryType;
        this.addressTail = addressTail;
        this.comment = comment;
        this.returnLocationId = returnLocationId;
        this.returnCode = returnCode;
        this.returnBarcodeUrl = returnBarcodeUrl;
        this.returnBarcodeBase64 = returnBarcodeBase64;
        this.trackingNumber = trackingNumber;
        this.payer = payer;
        this.cost = cost;
    }

    public ReturnDeliveryType deliveryType() {
        return this.deliveryType;
    }

    public String addressTail() {
        return this.addressTail;
    }

    public String comment() {
        return this.comment;
    }

    public String returnLocationId() {
        return this.returnLocationId;
    }

    public String returnCode() {
        return this.returnCode;
    }

    public String returnBarcodeUrl() {
        return this.returnBarcodeUrl;
    }

    public String returnBarcodeBase64() {
        return this.returnBarcodeBase64;
    }

    public String trackingNumber() {
        return this.trackingNumber;
    }

    public ReturnDeliveryPayer payer() {
        return this.payer;
    }

    public ReturnMoney cost() {
        return this.cost;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnDelivery)) {
            return false;
        }
        ReturnDelivery other = (ReturnDelivery) obj;
        return java.util.Objects.equals(this.deliveryType, other.deliveryType)
                && java.util.Objects.equals(this.addressTail, other.addressTail)
                && java.util.Objects.equals(this.comment, other.comment)
                && java.util.Objects.equals(this.returnLocationId, other.returnLocationId)
                && java.util.Objects.equals(this.returnCode, other.returnCode)
                && java.util.Objects.equals(this.returnBarcodeUrl, other.returnBarcodeUrl)
                && java.util.Objects.equals(this.returnBarcodeBase64, other.returnBarcodeBase64)
                && java.util.Objects.equals(this.trackingNumber, other.trackingNumber)
                && java.util.Objects.equals(this.payer, other.payer)
                && java.util.Objects.equals(this.cost, other.cost);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.deliveryType, this.addressTail, this.comment,
                this.returnLocationId, this.returnCode, this.returnBarcodeUrl, this.returnBarcodeBase64,
                this.trackingNumber, this.payer, this.cost);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnDelivery[")
                .append("deliveryType=").append(this.deliveryType)
                .append(", addressTail=").append(this.addressTail)
                .append(", comment=").append(this.comment)
                .append(", returnLocationId=").append(this.returnLocationId)
                .append(", returnCode=").append(this.returnCode)
                .append(", returnBarcodeUrl=").append(this.returnBarcodeUrl)
                .append(", returnBarcodeBase64=").append(this.returnBarcodeBase64)
                .append(", trackingNumber=").append(this.trackingNumber)
                .append(", payer=").append(this.payer)
                .append(", cost=").append(this.cost)
                .append(']').toString();
    }

    public void validate() {
        if (deliveryType == null) {
            throw new IllegalArgumentException("ReturnDelivery.deliveryType is required");
        }

        if (payer == null) {
            throw new IllegalArgumentException("ReturnDelivery.payer is required");
        }

        if (cost != null) {
            cost.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ReturnDeliveryType deliveryType;
        private String addressTail;
        private String comment;
        private String returnLocationId;
        private String returnCode;
        private String returnBarcodeUrl;
        private String returnBarcodeBase64;
        private String trackingNumber;
        private ReturnDeliveryPayer payer;
        private ReturnMoney cost;

        public Builder deliveryType(ReturnDeliveryType value) {
            this.deliveryType = value;
            return this;
        }

        public Builder addressTail(String value) {
            this.addressTail = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public Builder returnLocationId(String value) {
            this.returnLocationId = value;
            return this;
        }

        public Builder returnCode(String value) {
            this.returnCode = value;
            return this;
        }

        public Builder returnBarcodeUrl(String value) {
            this.returnBarcodeUrl = value;
            return this;
        }

        public Builder returnBarcodeBase64(String value) {
            this.returnBarcodeBase64 = value;
            return this;
        }

        public Builder trackingNumber(String value) {
            this.trackingNumber = value;
            return this;
        }

        public Builder payer(ReturnDeliveryPayer value) {
            this.payer = value;
            return this;
        }

        public Builder cost(ReturnMoney value) {
            this.cost = value;
            return this;
        }

        public ReturnDelivery build() {
            return new ReturnDelivery(deliveryType, addressTail, comment, returnLocationId, returnCode,
                    returnBarcodeUrl, returnBarcodeBase64, trackingNumber, payer, cost);
        }
    }
}
