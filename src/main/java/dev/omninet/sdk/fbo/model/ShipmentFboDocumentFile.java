package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboDocumentFile {

    @JsonProperty("file_id")
    private final String fileId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "format")
    private final ShipmentFboDocumentFormat format;
    @JsonProperty("url")
    private final String url;
    @JsonProperty("expires_at")
    private final OffsetDateTime expiresAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboDocumentFile(@JsonProperty("file_id") String fileId,
            @JsonProperty("name") String name,
            @JsonProperty("format") ShipmentFboDocumentFormat format,
            @JsonProperty("url") String url,
            @JsonProperty("expires_at") OffsetDateTime expiresAt) {
        this.fileId = fileId;
        this.name = name;
        this.format = format;
        this.url = url;
        this.expiresAt = expiresAt;
    }

    public String fileId() {
        return this.fileId;
    }

    public String name() {
        return this.name;
    }

    public ShipmentFboDocumentFormat format() {
        return this.format;
    }

    public String url() {
        return this.url;
    }

    public OffsetDateTime expiresAt() {
        return this.expiresAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboDocumentFile)) {
            return false;
        }
        ShipmentFboDocumentFile other = (ShipmentFboDocumentFile) obj;
        return java.util.Objects.equals(this.fileId, other.fileId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.format, other.format)
                && java.util.Objects.equals(this.url, other.url)
                && java.util.Objects.equals(this.expiresAt, other.expiresAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.fileId, this.name, this.format, this.url, this.expiresAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboDocumentFile[")
                .append("fileId=").append(this.fileId)
                .append(", name=").append(this.name)
                .append(", format=").append(this.format)
                .append(", url=").append(this.url)
                .append(", expiresAt=").append(this.expiresAt)
                .append(']').toString();
    }

    public void validate() {
        if (url == null) {
            throw new IllegalArgumentException("ShipmentFboDocumentFile.url is required");
        }

        if (expiresAt == null) {
            throw new IllegalArgumentException("ShipmentFboDocumentFile.expiresAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String fileId;
        private String name;
        private ShipmentFboDocumentFormat format;
        private String url;
        private OffsetDateTime expiresAt;

        public Builder fileId(String value) {
            this.fileId = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder format(ShipmentFboDocumentFormat value) {
            this.format = value;
            return this;
        }

        public Builder url(String value) {
            this.url = value;
            return this;
        }

        public Builder expiresAt(OffsetDateTime value) {
            this.expiresAt = value;
            return this;
        }

        public ShipmentFboDocumentFile build() {
            return new ShipmentFboDocumentFile(fileId, name, format, url, expiresAt);
        }
    }
}
