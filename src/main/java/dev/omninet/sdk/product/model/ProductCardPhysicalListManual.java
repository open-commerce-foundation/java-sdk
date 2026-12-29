package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListManual {

    @JsonProperty("url")
    private final String url;
    @JsonProperty("title")
    private final String title;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListManual(@JsonProperty("url") String url,
            @JsonProperty("title") String title) {
        this.url = url;
        this.title = title;
    }

    public String url() {
        return this.url;
    }

    public String title() {
        return this.title;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListManual)) {
            return false;
        }
        ProductCardPhysicalListManual other = (ProductCardPhysicalListManual) obj;
        return java.util.Objects.equals(this.url, other.url)
                && java.util.Objects.equals(this.title, other.title);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.url, this.title);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListManual[")
                .append("url=").append(this.url)
                .append(", title=").append(this.title)
                .append(']').toString();
    }

    public void validate() {
        if (url == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListManual.url is required");
        }
        if (url != null && url.codePointCount(0, url.length()) < 1) {
            throw new IllegalArgumentException("url minLength 1");
        }
        if (url != null && url.codePointCount(0, url.length()) > 2000) {
            throw new IllegalArgumentException("url maxLength 2000");
        }

        if (title == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListManual.title is required");
        }
        if (title != null && title.codePointCount(0, title.length()) < 1) {
            throw new IllegalArgumentException("title minLength 1");
        }
        if (title != null && title.codePointCount(0, title.length()) > 2000) {
            throw new IllegalArgumentException("title maxLength 2000");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String url;
        private String title;

        public Builder url(String value) {
            this.url = value;
            return this;
        }

        public Builder title(String value) {
            this.title = value;
            return this;
        }

        public ProductCardPhysicalListManual build() {
            return new ProductCardPhysicalListManual(url, title);
        }
    }
}
