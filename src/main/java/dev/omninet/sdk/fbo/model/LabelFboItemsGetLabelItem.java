package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LabelFboItemsGetLabelItem {

    @JsonProperty("offer_id")
    private final String offerId;
    @JsonProperty("product_id")
    private final String productId;
    @JsonProperty("format")
    private final LabelFormat format;
    @JsonProperty("size")
    private final LabelSize size;
    @JsonProperty("content_type")
    private final String contentType;
    @JsonProperty("content_base64")
    private final String contentBase64;
    @JsonProperty("page_count")
    private final Integer pageCount;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LabelFboItemsGetLabelItem(@JsonProperty("offer_id") String offerId,
            @JsonProperty("product_id") String productId,
            @JsonProperty("format") LabelFormat format,
            @JsonProperty("size") LabelSize size,
            @JsonProperty("content_type") String contentType,
            @JsonProperty("content_base64") String contentBase64,
            @JsonProperty("page_count") Integer pageCount) {
        this.offerId = offerId;
        this.productId = productId;
        this.format = format;
        this.size = size;
        this.contentType = contentType;
        this.contentBase64 = contentBase64;
        this.pageCount = pageCount;
    }

    public String offerId() {
        return this.offerId;
    }

    public String productId() {
        return this.productId;
    }

    public LabelFormat format() {
        return this.format;
    }

    public LabelSize size() {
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
        if (!(obj instanceof LabelFboItemsGetLabelItem)) {
            return false;
        }
        LabelFboItemsGetLabelItem other = (LabelFboItemsGetLabelItem) obj;
        return java.util.Objects.equals(this.offerId, other.offerId)
                && java.util.Objects.equals(this.productId, other.productId)
                && java.util.Objects.equals(this.format, other.format)
                && java.util.Objects.equals(this.size, other.size)
                && java.util.Objects.equals(this.contentType, other.contentType)
                && java.util.Objects.equals(this.contentBase64, other.contentBase64)
                && java.util.Objects.equals(this.pageCount, other.pageCount);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.offerId, this.productId, this.format, this.size, this.contentType,
                this.contentBase64, this.pageCount);
    }

    @Override
    public String toString() {
        return new StringBuilder("LabelFboItemsGetLabelItem[")
                .append("offerId=").append(this.offerId)
                .append(", productId=").append(this.productId)
                .append(", format=").append(this.format)
                .append(", size=").append(this.size)
                .append(", contentType=").append(this.contentType)
                .append(", contentBase64=").append(this.contentBase64)
                .append(", pageCount=").append(this.pageCount)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String offerId;
        private String productId;
        private LabelFormat format;
        private LabelSize size;
        private String contentType;
        private String contentBase64;
        private Integer pageCount;

        public Builder offerId(String value) {
            this.offerId = value;
            return this;
        }

        public Builder productId(String value) {
            this.productId = value;
            return this;
        }

        public Builder format(LabelFormat value) {
            this.format = value;
            return this;
        }

        public Builder size(LabelSize value) {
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

        public LabelFboItemsGetLabelItem build() {
            return new LabelFboItemsGetLabelItem(offerId, productId, format, size, contentType, contentBase64,
                    pageCount);
        }
    }
}
