package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboDocumentListResponse {

    @JsonProperty("documents")
    private final List<ShipmentFboDocument> documents;
    @JsonProperty("errors")
    private final List<ShipmentDocumentListFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboDocumentListResponse(@JsonProperty("documents") List<ShipmentFboDocument> documents,
            @JsonProperty("errors") List<ShipmentDocumentListFieldError> errors) {
        this.documents = documents;
        this.errors = errors;
    }

    public List<ShipmentFboDocument> documents() {
        return this.documents;
    }

    public List<ShipmentDocumentListFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboDocumentListResponse)) {
            return false;
        }
        ShipmentFboDocumentListResponse other = (ShipmentFboDocumentListResponse) obj;
        return java.util.Objects.equals(this.documents, other.documents)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.documents, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboDocumentListResponse[")
                .append("documents=").append(this.documents)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (documents != null) {
            for (var item2 : documents) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (errors != null) {
            for (var item2 : errors) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ShipmentFboDocument> documents;
        private List<ShipmentDocumentListFieldError> errors;

        public Builder documents(List<ShipmentFboDocument> value) {
            this.documents = value;
            return this;
        }

        public Builder errors(List<ShipmentDocumentListFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentFboDocumentListResponse build() {
            return new ShipmentFboDocumentListResponse(documents, errors);
        }
    }
}
