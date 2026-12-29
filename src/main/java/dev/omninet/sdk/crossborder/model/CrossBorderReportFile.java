package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderReportFile {

    @JsonProperty("file_id")
    private final String fileId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("url")
    private final String url;
    @JsonProperty("expires_at")
    private final OffsetDateTime expiresAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderReportFile(@JsonProperty("file_id") String fileId,
            @JsonProperty("name") String name,
            @JsonProperty("url") String url,
            @JsonProperty("expires_at") OffsetDateTime expiresAt) {
        this.fileId = fileId;
        this.name = name;
        this.url = url;
        this.expiresAt = expiresAt;
    }

    public String fileId() {
        return this.fileId;
    }

    public String name() {
        return this.name;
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
        if (!(obj instanceof CrossBorderReportFile)) {
            return false;
        }
        CrossBorderReportFile other = (CrossBorderReportFile) obj;
        return java.util.Objects.equals(this.fileId, other.fileId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.url, other.url)
                && java.util.Objects.equals(this.expiresAt, other.expiresAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.fileId, this.name, this.url, this.expiresAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderReportFile[")
                .append("fileId=").append(this.fileId)
                .append(", name=").append(this.name)
                .append(", url=").append(this.url)
                .append(", expiresAt=").append(this.expiresAt)
                .append(']').toString();
    }

    public void validate() {
        if (fileId == null) {
            throw new IllegalArgumentException("CrossBorderReportFile.fileId is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("CrossBorderReportFile.name is required");
        }

        if (url == null) {
            throw new IllegalArgumentException("CrossBorderReportFile.url is required");
        }

        if (expiresAt == null) {
            throw new IllegalArgumentException("CrossBorderReportFile.expiresAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String fileId;
        private String name;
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

        public Builder url(String value) {
            this.url = value;
            return this;
        }

        public Builder expiresAt(OffsetDateTime value) {
            this.expiresAt = value;
            return this;
        }

        public CrossBorderReportFile build() {
            return new CrossBorderReportFile(fileId, name, url, expiresAt);
        }
    }
}
