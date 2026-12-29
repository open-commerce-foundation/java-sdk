package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboDocument {

    @JsonProperty("document_id")
    private final String documentId;
    @JsonProperty("type")
    private final ShipmentFboDocumentType type;
    @JsonProperty("status")
    private final ShipmentFboDocumentStatus status;
    @JsonProperty("created_at")
    private final OffsetDateTime createdAt;
    @JsonProperty("file")
    private final ShipmentFboDocumentFile file;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "failure_reason")
    private final String failureReason;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "upd")
    private final ShipmentFboUpd upd;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboDocument(@JsonProperty("document_id") String documentId,
            @JsonProperty("type") ShipmentFboDocumentType type,
            @JsonProperty("status") ShipmentFboDocumentStatus status,
            @JsonProperty("created_at") OffsetDateTime createdAt,
            @JsonProperty("file") ShipmentFboDocumentFile file,
            @JsonProperty("failure_reason") String failureReason,
            @JsonProperty("upd") ShipmentFboUpd upd) {
        this.documentId = documentId;
        this.type = type;
        this.status = status;
        this.createdAt = createdAt;
        this.file = file;
        this.failureReason = failureReason;
        this.upd = upd;
    }

    public String documentId() {
        return this.documentId;
    }

    public ShipmentFboDocumentType type() {
        return this.type;
    }

    public ShipmentFboDocumentStatus status() {
        return this.status;
    }

    public OffsetDateTime createdAt() {
        return this.createdAt;
    }

    public ShipmentFboDocumentFile file() {
        return this.file;
    }

    public String failureReason() {
        return this.failureReason;
    }

    public ShipmentFboUpd upd() {
        return this.upd;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboDocument)) {
            return false;
        }
        ShipmentFboDocument other = (ShipmentFboDocument) obj;
        return java.util.Objects.equals(this.documentId, other.documentId)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.createdAt, other.createdAt)
                && java.util.Objects.equals(this.file, other.file)
                && java.util.Objects.equals(this.failureReason, other.failureReason)
                && java.util.Objects.equals(this.upd, other.upd);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.documentId, this.type, this.status, this.createdAt, this.file,
                this.failureReason, this.upd);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboDocument[")
                .append("documentId=").append(this.documentId)
                .append(", type=").append(this.type)
                .append(", status=").append(this.status)
                .append(", createdAt=").append(this.createdAt)
                .append(", file=").append(this.file)
                .append(", failureReason=").append(this.failureReason)
                .append(", upd=").append(this.upd)
                .append(']').toString();
    }

    public void validate() {
        if (documentId == null) {
            throw new IllegalArgumentException("ShipmentFboDocument.documentId is required");
        }

        if (type == null) {
            throw new IllegalArgumentException("ShipmentFboDocument.type is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("ShipmentFboDocument.status is required");
        }

        if (createdAt == null) {
            throw new IllegalArgumentException("ShipmentFboDocument.createdAt is required");
        }

        if (file != null) {
            file.validate();
        }

        if (upd != null) {
            upd.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String documentId;
        private ShipmentFboDocumentType type;
        private ShipmentFboDocumentStatus status;
        private OffsetDateTime createdAt;
        private ShipmentFboDocumentFile file;
        private String failureReason;
        private ShipmentFboUpd upd;

        public Builder documentId(String value) {
            this.documentId = value;
            return this;
        }

        public Builder type(ShipmentFboDocumentType value) {
            this.type = value;
            return this;
        }

        public Builder status(ShipmentFboDocumentStatus value) {
            this.status = value;
            return this;
        }

        public Builder createdAt(OffsetDateTime value) {
            this.createdAt = value;
            return this;
        }

        public Builder file(ShipmentFboDocumentFile value) {
            this.file = value;
            return this;
        }

        public Builder failureReason(String value) {
            this.failureReason = value;
            return this;
        }

        public Builder upd(ShipmentFboUpd value) {
            this.upd = value;
            return this;
        }

        public ShipmentFboDocument build() {
            return new ShipmentFboDocument(documentId, type, status, createdAt, file, failureReason, upd);
        }
    }
}
