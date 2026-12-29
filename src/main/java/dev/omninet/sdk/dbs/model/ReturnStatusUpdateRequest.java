package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnStatusUpdateRequest {

    @JsonProperty("return_id")
    private final String returnId;
    @JsonProperty("status")
    private final ReturnStatus status;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;
    @JsonProperty("partial_product_amount")
    private final Long partialProductAmount;
    @JsonProperty("partial_delivery_amount")
    private final Long partialDeliveryAmount;
    @JsonProperty("partial_services")
    private final List<ReturnPartialRefundService> partialServices;
    @JsonProperty("merchant_comment")
    private final ReturnMerchantComment merchantComment;
    @JsonProperty("return_code")
    private final String returnCode;
    @JsonProperty("tracking_number")
    private final String trackingNumber;
    @JsonProperty("return_barcode_url")
    private final String returnBarcodeUrl;
    @JsonProperty("return_barcode_base64")
    private final String returnBarcodeBase64;
    @JsonProperty("merchant_attachments")
    private final List<ReturnMerchantAttachment> merchantAttachments;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnStatusUpdateRequest(@JsonProperty("return_id") String returnId,
            @JsonProperty("status") ReturnStatus status,
            @JsonProperty("changed_at") OffsetDateTime changedAt,
            @JsonProperty("partial_product_amount") Long partialProductAmount,
            @JsonProperty("partial_delivery_amount") Long partialDeliveryAmount,
            @JsonProperty("partial_services") List<ReturnPartialRefundService> partialServices,
            @JsonProperty("merchant_comment") ReturnMerchantComment merchantComment,
            @JsonProperty("return_code") String returnCode,
            @JsonProperty("tracking_number") String trackingNumber,
            @JsonProperty("return_barcode_url") String returnBarcodeUrl,
            @JsonProperty("return_barcode_base64") String returnBarcodeBase64,
            @JsonProperty("merchant_attachments") List<ReturnMerchantAttachment> merchantAttachments) {
        this.returnId = returnId;
        this.status = status;
        this.changedAt = changedAt;
        this.partialProductAmount = partialProductAmount;
        this.partialDeliveryAmount = partialDeliveryAmount;
        this.partialServices = partialServices;
        this.merchantComment = merchantComment;
        this.returnCode = returnCode;
        this.trackingNumber = trackingNumber;
        this.returnBarcodeUrl = returnBarcodeUrl;
        this.returnBarcodeBase64 = returnBarcodeBase64;
        this.merchantAttachments = merchantAttachments;
    }

    public String returnId() {
        return this.returnId;
    }

    public ReturnStatus status() {
        return this.status;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    public Long partialProductAmount() {
        return this.partialProductAmount;
    }

    public Long partialDeliveryAmount() {
        return this.partialDeliveryAmount;
    }

    public List<ReturnPartialRefundService> partialServices() {
        return this.partialServices;
    }

    public ReturnMerchantComment merchantComment() {
        return this.merchantComment;
    }

    public String returnCode() {
        return this.returnCode;
    }

    public String trackingNumber() {
        return this.trackingNumber;
    }

    public String returnBarcodeUrl() {
        return this.returnBarcodeUrl;
    }

    public String returnBarcodeBase64() {
        return this.returnBarcodeBase64;
    }

    public List<ReturnMerchantAttachment> merchantAttachments() {
        return this.merchantAttachments;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnStatusUpdateRequest)) {
            return false;
        }
        ReturnStatusUpdateRequest other = (ReturnStatusUpdateRequest) obj;
        return java.util.Objects.equals(this.returnId, other.returnId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.changedAt, other.changedAt)
                && java.util.Objects.equals(this.partialProductAmount, other.partialProductAmount)
                && java.util.Objects.equals(this.partialDeliveryAmount, other.partialDeliveryAmount)
                && java.util.Objects.equals(this.partialServices, other.partialServices)
                && java.util.Objects.equals(this.merchantComment, other.merchantComment)
                && java.util.Objects.equals(this.returnCode, other.returnCode)
                && java.util.Objects.equals(this.trackingNumber, other.trackingNumber)
                && java.util.Objects.equals(this.returnBarcodeUrl, other.returnBarcodeUrl)
                && java.util.Objects.equals(this.returnBarcodeBase64, other.returnBarcodeBase64)
                && java.util.Objects.equals(this.merchantAttachments, other.merchantAttachments);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.returnId, this.status, this.changedAt, this.partialProductAmount,
                this.partialDeliveryAmount, this.partialServices, this.merchantComment, this.returnCode,
                this.trackingNumber, this.returnBarcodeUrl, this.returnBarcodeBase64,
                this.merchantAttachments);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnStatusUpdateRequest[")
                .append("returnId=").append(this.returnId)
                .append(", status=").append(this.status)
                .append(", changedAt=").append(this.changedAt)
                .append(", partialProductAmount=").append(this.partialProductAmount)
                .append(", partialDeliveryAmount=").append(this.partialDeliveryAmount)
                .append(", partialServices=").append(this.partialServices)
                .append(", merchantComment=").append(this.merchantComment)
                .append(", returnCode=").append(this.returnCode)
                .append(", trackingNumber=").append(this.trackingNumber)
                .append(", returnBarcodeUrl=").append(this.returnBarcodeUrl)
                .append(", returnBarcodeBase64=").append(this.returnBarcodeBase64)
                .append(", merchantAttachments=").append(this.merchantAttachments)
                .append(']').toString();
    }

    public void validate() {
        if (returnId == null) {
            throw new IllegalArgumentException("ReturnStatusUpdateRequest.returnId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("ReturnStatusUpdateRequest.status is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException("ReturnStatusUpdateRequest.changedAt is required");
        }

        if (partialServices != null) {
            for (var item2 : partialServices) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (merchantComment != null) {
            merchantComment.validate();
        }

        if (merchantAttachments != null) {
            for (var item2 : merchantAttachments) {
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

        private String returnId;
        private ReturnStatus status;
        private OffsetDateTime changedAt;
        private Long partialProductAmount;
        private Long partialDeliveryAmount;
        private List<ReturnPartialRefundService> partialServices;
        private ReturnMerchantComment merchantComment;
        private String returnCode;
        private String trackingNumber;
        private String returnBarcodeUrl;
        private String returnBarcodeBase64;
        private List<ReturnMerchantAttachment> merchantAttachments;

        public Builder returnId(String value) {
            this.returnId = value;
            return this;
        }

        public Builder status(ReturnStatus value) {
            this.status = value;
            return this;
        }

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public Builder partialProductAmount(Long value) {
            this.partialProductAmount = value;
            return this;
        }

        public Builder partialDeliveryAmount(Long value) {
            this.partialDeliveryAmount = value;
            return this;
        }

        public Builder partialServices(List<ReturnPartialRefundService> value) {
            this.partialServices = value;
            return this;
        }

        public Builder merchantComment(ReturnMerchantComment value) {
            this.merchantComment = value;
            return this;
        }

        public Builder returnCode(String value) {
            this.returnCode = value;
            return this;
        }

        public Builder trackingNumber(String value) {
            this.trackingNumber = value;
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

        public Builder merchantAttachments(List<ReturnMerchantAttachment> value) {
            this.merchantAttachments = value;
            return this;
        }

        public ReturnStatusUpdateRequest build() {
            return new ReturnStatusUpdateRequest(returnId, status, changedAt, partialProductAmount,
                    partialDeliveryAmount, partialServices, merchantComment, returnCode, trackingNumber,
                    returnBarcodeUrl, returnBarcodeBase64, merchantAttachments);
        }
    }
}
