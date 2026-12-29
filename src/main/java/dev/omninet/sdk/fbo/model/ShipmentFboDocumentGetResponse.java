package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboDocumentGetResponse {

    @JsonProperty("document")
    private final ShipmentFboDocument document;
    @JsonProperty("errors")
    private final List<ShipmentDocumentGetFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboDocumentGetResponse(@JsonProperty("document") ShipmentFboDocument document,
            @JsonProperty("errors") List<ShipmentDocumentGetFieldError> errors) {
        this.document = document;
        this.errors = errors;
    }

    public ShipmentFboDocument document() {
        return this.document;
    }

    public List<ShipmentDocumentGetFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboDocumentGetResponse)) {
            return false;
        }
        ShipmentFboDocumentGetResponse other = (ShipmentFboDocumentGetResponse) obj;
        return java.util.Objects.equals(this.document, other.document)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.document, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboDocumentGetResponse[")
                .append("document=").append(this.document)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (document != null) {
            document.validate();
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

        private ShipmentFboDocument document;
        private List<ShipmentDocumentGetFieldError> errors;

        public Builder document(ShipmentFboDocument value) {
            this.document = value;
            return this;
        }

        public Builder errors(List<ShipmentDocumentGetFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentFboDocumentGetResponse build() {
            return new ShipmentFboDocumentGetResponse(document, errors);
        }
    }
}
