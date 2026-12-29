package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetMediaInput {

    @JsonProperty("url")
    private final String url;
    @JsonProperty("alt")
    private final String alt;
    @JsonProperty("content_type")
    private final ProductCardPhysicalSetMediaInputContentTypeValue contentType;
    @JsonProperty("is_main")
    private final Boolean isMain;
    @JsonProperty("sort_order")
    private final Long sortOrder;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetMediaInput(@JsonProperty("url") String url,
            @JsonProperty("alt") String alt,
            @JsonProperty("content_type") ProductCardPhysicalSetMediaInputContentTypeValue contentType,
            @JsonProperty("is_main") Boolean isMain,
            @JsonProperty("sort_order") Long sortOrder) {
        this.url = url;
        this.alt = alt;
        this.contentType = contentType;
        this.isMain = isMain;
        this.sortOrder = sortOrder;
    }

    public String url() {
        return this.url;
    }

    public String alt() {
        return this.alt;
    }

    public ProductCardPhysicalSetMediaInputContentTypeValue contentType() {
        return this.contentType;
    }

    public Boolean isMain() {
        return this.isMain;
    }

    public Long sortOrder() {
        return this.sortOrder;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetMediaInput)) {
            return false;
        }
        ProductCardPhysicalSetMediaInput other = (ProductCardPhysicalSetMediaInput) obj;
        return java.util.Objects.equals(this.url, other.url)
                && java.util.Objects.equals(this.alt, other.alt)
                && java.util.Objects.equals(this.contentType, other.contentType)
                && java.util.Objects.equals(this.isMain, other.isMain)
                && java.util.Objects.equals(this.sortOrder, other.sortOrder);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.url, this.alt, this.contentType, this.isMain, this.sortOrder);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetMediaInput[")
                .append("url=").append(this.url)
                .append(", alt=").append(this.alt)
                .append(", contentType=").append(this.contentType)
                .append(", isMain=").append(this.isMain)
                .append(", sortOrder=").append(this.sortOrder)
                .append(']').toString();
    }

    public void validate() {
        if (url == null) {
            throw new IllegalArgumentException("ProductCardPhysicalSetMediaInput.url is required");
        }
        if (url != null && url.codePointCount(0, url.length()) < 1) {
            throw new IllegalArgumentException("url minLength 1");
        }
        if (url != null && url.codePointCount(0, url.length()) > 2000) {
            throw new IllegalArgumentException("url maxLength 2000");
        }

        if (contentType == null) {
            throw new IllegalArgumentException("ProductCardPhysicalSetMediaInput.contentType is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String url;
        private String alt;
        private ProductCardPhysicalSetMediaInputContentTypeValue contentType;
        private Boolean isMain;
        private Long sortOrder;

        public Builder url(String value) {
            this.url = value;
            return this;
        }

        public Builder alt(String value) {
            this.alt = value;
            return this;
        }

        public Builder contentType(ProductCardPhysicalSetMediaInputContentTypeValue value) {
            this.contentType = value;
            return this;
        }

        public Builder isMain(Boolean value) {
            this.isMain = value;
            return this;
        }

        public Builder sortOrder(Long value) {
            this.sortOrder = value;
            return this;
        }

        public ProductCardPhysicalSetMediaInput build() {
            return new ProductCardPhysicalSetMediaInput(url, alt, contentType, isMain, sortOrder);
        }
    }
}
