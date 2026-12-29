package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LabelFboPackagesGetLabelItem {

    @JsonProperty("package_id")
    private final String packageId;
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
    public LabelFboPackagesGetLabelItem(@JsonProperty("package_id") String packageId,
            @JsonProperty("format") LabelFormat format,
            @JsonProperty("size") LabelSize size,
            @JsonProperty("content_type") String contentType,
            @JsonProperty("content_base64") String contentBase64,
            @JsonProperty("page_count") Integer pageCount) {
        this.packageId = packageId;
        this.format = format;
        this.size = size;
        this.contentType = contentType;
        this.contentBase64 = contentBase64;
        this.pageCount = pageCount;
    }

    public String packageId() {
        return this.packageId;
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
        if (!(obj instanceof LabelFboPackagesGetLabelItem)) {
            return false;
        }
        LabelFboPackagesGetLabelItem other = (LabelFboPackagesGetLabelItem) obj;
        return java.util.Objects.equals(this.packageId, other.packageId)
                && java.util.Objects.equals(this.format, other.format)
                && java.util.Objects.equals(this.size, other.size)
                && java.util.Objects.equals(this.contentType, other.contentType)
                && java.util.Objects.equals(this.contentBase64, other.contentBase64)
                && java.util.Objects.equals(this.pageCount, other.pageCount);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageId, this.format, this.size, this.contentType,
                this.contentBase64, this.pageCount);
    }

    @Override
    public String toString() {
        return new StringBuilder("LabelFboPackagesGetLabelItem[")
                .append("packageId=").append(this.packageId)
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

        private String packageId;
        private LabelFormat format;
        private LabelSize size;
        private String contentType;
        private String contentBase64;
        private Integer pageCount;

        public Builder packageId(String value) {
            this.packageId = value;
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

        public LabelFboPackagesGetLabelItem build() {
            return new LabelFboPackagesGetLabelItem(packageId, format, size, contentType, contentBase64,
                    pageCount);
        }
    }
}
