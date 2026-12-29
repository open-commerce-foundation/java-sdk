package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnMerchantAttachment {

    @JsonProperty("url")
    private final String url;
    @JsonProperty("kind")
    private final ReturnMerchantAttachmentKind kind;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnMerchantAttachment(@JsonProperty("url") String url,
            @JsonProperty("kind") ReturnMerchantAttachmentKind kind) {
        this.url = url;
        this.kind = kind;
    }

    public String url() {
        return this.url;
    }

    public ReturnMerchantAttachmentKind kind() {
        return this.kind;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnMerchantAttachment)) {
            return false;
        }
        ReturnMerchantAttachment other = (ReturnMerchantAttachment) obj;
        return java.util.Objects.equals(this.url, other.url)
                && java.util.Objects.equals(this.kind, other.kind);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.url, this.kind);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnMerchantAttachment[")
                .append("url=").append(this.url)
                .append(", kind=").append(this.kind)
                .append(']').toString();
    }

    public void validate() {
        if (url == null) {
            throw new IllegalArgumentException("ReturnMerchantAttachment.url is required");
        }

        if (kind == null) {
            throw new IllegalArgumentException("ReturnMerchantAttachment.kind is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String url;
        private ReturnMerchantAttachmentKind kind;

        public Builder url(String value) {
            this.url = value;
            return this;
        }

        public Builder kind(ReturnMerchantAttachmentKind value) {
            this.kind = value;
            return this;
        }

        public ReturnMerchantAttachment build() {
            return new ReturnMerchantAttachment(url, kind);
        }
    }
}
