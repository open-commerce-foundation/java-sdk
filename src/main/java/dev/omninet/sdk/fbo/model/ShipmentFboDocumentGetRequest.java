package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboDocumentGetRequest {

    @JsonProperty("document_id")
    private final String documentId;
    @JsonProperty("format")
    private final ShipmentFboDocumentFormat format;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboDocumentGetRequest(@JsonProperty("document_id") String documentId,
            @JsonProperty("format") ShipmentFboDocumentFormat format) {
        this.documentId = documentId;
        this.format = format;
    }

    public String documentId() {
        return this.documentId;
    }

    public ShipmentFboDocumentFormat format() {
        return this.format;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboDocumentGetRequest)) {
            return false;
        }
        ShipmentFboDocumentGetRequest other = (ShipmentFboDocumentGetRequest) obj;
        return java.util.Objects.equals(this.documentId, other.documentId)
                && java.util.Objects.equals(this.format, other.format);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.documentId, this.format);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboDocumentGetRequest[")
                .append("documentId=").append(this.documentId)
                .append(", format=").append(this.format)
                .append(']').toString();
    }

    public void validate() {
        if (documentId == null) {
            throw new IllegalArgumentException("ShipmentFboDocumentGetRequest.documentId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String documentId;
        private ShipmentFboDocumentFormat format;

        public Builder documentId(String value) {
            this.documentId = value;
            return this;
        }

        public Builder format(ShipmentFboDocumentFormat value) {
            this.format = value;
            return this;
        }

        public ShipmentFboDocumentGetRequest build() {
            return new ShipmentFboDocumentGetRequest(documentId, format);
        }
    }
}
