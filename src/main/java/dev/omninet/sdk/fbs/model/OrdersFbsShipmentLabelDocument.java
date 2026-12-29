package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentLabelDocument {

    @JsonProperty("format")
    private final OrdersFbsShipmentLabelFormat format;
    @JsonProperty("size")
    private final OrdersFbsShipmentLabelSize size;
    @JsonProperty("content_type")
    private final String contentType;
    @JsonProperty("content_base64")
    private final String contentBase64;
    @JsonProperty("page_count")
    private final Integer pageCount;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentLabelDocument(@JsonProperty("format") OrdersFbsShipmentLabelFormat format,
            @JsonProperty("size") OrdersFbsShipmentLabelSize size,
            @JsonProperty("content_type") String contentType,
            @JsonProperty("content_base64") String contentBase64,
            @JsonProperty("page_count") Integer pageCount) {
        this.format = format;
        this.size = size;
        this.contentType = contentType;
        this.contentBase64 = contentBase64;
        this.pageCount = pageCount;
    }

    public OrdersFbsShipmentLabelFormat format() {
        return this.format;
    }

    public OrdersFbsShipmentLabelSize size() {
        return this.size;
    }

    public String contentType() {
        return this.contentType;
    }

    public String contentBase64() {
        return this.contentBase64;
    }

    public Integer pageCount() {
        return this.pageCount;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentLabelDocument)) {
            return false;
        }
        OrdersFbsShipmentLabelDocument other = (OrdersFbsShipmentLabelDocument) obj;
        return java.util.Objects.equals(this.format, other.format)
                && java.util.Objects.equals(this.size, other.size)
                && java.util.Objects.equals(this.contentType, other.contentType)
                && java.util.Objects.equals(this.contentBase64, other.contentBase64)
                && java.util.Objects.equals(this.pageCount, other.pageCount);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.format, this.size, this.contentType, this.contentBase64,
                this.pageCount);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentLabelDocument[")
                .append("format=").append(this.format)
                .append(", size=").append(this.size)
                .append(", contentType=").append(this.contentType)
                .append(", contentBase64=").append(this.contentBase64)
                .append(", pageCount=").append(this.pageCount)
                .append(']').toString();
    }

    public void validate() {
        if (format == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentLabelDocument.format is required");
        }

        if (size == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentLabelDocument.size is required");
        }

        if (contentType == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentLabelDocument.contentType is required");
        }

        if (contentBase64 == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentLabelDocument.contentBase64 is required");
        }

        if (pageCount == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentLabelDocument.pageCount is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OrdersFbsShipmentLabelFormat format;
        private OrdersFbsShipmentLabelSize size;
        private String contentType;
        private String contentBase64;
        private Integer pageCount;

        public Builder format(OrdersFbsShipmentLabelFormat value) {
            this.format = value;
            return this;
        }

        public Builder size(OrdersFbsShipmentLabelSize value) {
            this.size = value;
            return this;
        }

        public Builder contentType(String value) {
            this.contentType = value;
            return this;
        }

        public Builder contentBase64(String value) {
            this.contentBase64 = value;
            return this;
        }

        public Builder pageCount(Integer value) {
            this.pageCount = value;
            return this;
        }

        public OrdersFbsShipmentLabelDocument build() {
            return new OrdersFbsShipmentLabelDocument(format, size, contentType, contentBase64, pageCount);
        }
    }
}
