package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsLabelItem {

    @JsonProperty("merchant_order_id")
    private final String merchantOrderId;
    @JsonProperty("client_order_id")
    private final String clientOrderId;
    @JsonProperty("file_name")
    private final String fileName;
    @JsonProperty("content_base64")
    private final String contentBase64;
    @JsonProperty("content_type")
    private final String contentType;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsLabelItem(@JsonProperty("merchant_order_id") String merchantOrderId,
            @JsonProperty("client_order_id") String clientOrderId,
            @JsonProperty("file_name") String fileName,
            @JsonProperty("content_base64") String contentBase64,
            @JsonProperty("content_type") String contentType) {
        this.merchantOrderId = merchantOrderId;
        this.clientOrderId = clientOrderId;
        this.fileName = fileName;
        this.contentBase64 = contentBase64;
        this.contentType = contentType;
    }

    public String merchantOrderId() {
        return this.merchantOrderId;
    }

    public String clientOrderId() {
        return this.clientOrderId;
    }

    public String fileName() {
        return this.fileName;
    }

    public String contentBase64() {
        return this.contentBase64;
    }

    public String contentType() {
        return this.contentType;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsLabelItem)) {
            return false;
        }
        OrdersFbsLabelItem other = (OrdersFbsLabelItem) obj;
        return java.util.Objects.equals(this.merchantOrderId, other.merchantOrderId)
                && java.util.Objects.equals(this.clientOrderId, other.clientOrderId)
                && java.util.Objects.equals(this.fileName, other.fileName)
                && java.util.Objects.equals(this.contentBase64, other.contentBase64)
                && java.util.Objects.equals(this.contentType, other.contentType);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantOrderId, this.clientOrderId, this.fileName,
                this.contentBase64, this.contentType);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsLabelItem[")
                .append("merchantOrderId=").append(this.merchantOrderId)
                .append(", clientOrderId=").append(this.clientOrderId)
                .append(", fileName=").append(this.fileName)
                .append(", contentBase64=").append(this.contentBase64)
                .append(", contentType=").append(this.contentType)
                .append(']').toString();
    }

    public void validate() {
        if (merchantOrderId == null) {
            throw new IllegalArgumentException("OrdersFbsLabelItem.merchantOrderId is required");
        }

        if (clientOrderId == null) {
            throw new IllegalArgumentException("OrdersFbsLabelItem.clientOrderId is required");
        }

        if (fileName == null) {
            throw new IllegalArgumentException("OrdersFbsLabelItem.fileName is required");
        }

        if (contentBase64 == null) {
            throw new IllegalArgumentException("OrdersFbsLabelItem.contentBase64 is required");
        }

        if (contentType == null) {
            throw new IllegalArgumentException("OrdersFbsLabelItem.contentType is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String merchantOrderId;
        private String clientOrderId;
        private String fileName;
        private String contentBase64;
        private String contentType;

        public Builder merchantOrderId(String value) {
            this.merchantOrderId = value;
            return this;
        }

        public Builder clientOrderId(String value) {
            this.clientOrderId = value;
            return this;
        }

        public Builder fileName(String value) {
            this.fileName = value;
            return this;
        }

        public Builder contentBase64(String value) {
            this.contentBase64 = value;
            return this;
        }

        public Builder contentType(String value) {
            this.contentType = value;
            return this;
        }

        public OrdersFbsLabelItem build() {
            return new OrdersFbsLabelItem(merchantOrderId, clientOrderId, fileName, contentBase64,
                    contentType);
        }
    }
}
