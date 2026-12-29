package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonDeliveryOptionsUpdateResponse {

    @JsonProperty("polygon_id")
    private final String polygonId;
    @JsonProperty("errors")
    private final List<PolygonDeliveryOptionsFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonDeliveryOptionsUpdateResponse(@JsonProperty("polygon_id") String polygonId,
            @JsonProperty("errors") List<PolygonDeliveryOptionsFieldError> errors) {
        this.polygonId = polygonId;
        this.errors = errors;
    }

    public String polygonId() {
        return this.polygonId;
    }

    public List<PolygonDeliveryOptionsFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonDeliveryOptionsUpdateResponse)) {
            return false;
        }
        PolygonDeliveryOptionsUpdateResponse other = (PolygonDeliveryOptionsUpdateResponse) obj;
        return java.util.Objects.equals(this.polygonId, other.polygonId)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.polygonId, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonDeliveryOptionsUpdateResponse[")
                .append("polygonId=").append(this.polygonId)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (polygonId == null) {
            throw new IllegalArgumentException("PolygonDeliveryOptionsUpdateResponse.polygonId is required");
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

        private String polygonId;
        private List<PolygonDeliveryOptionsFieldError> errors;

        public Builder polygonId(String value) {
            this.polygonId = value;
            return this;
        }

        public Builder errors(List<PolygonDeliveryOptionsFieldError> value) {
            this.errors = value;
            return this;
        }

        public PolygonDeliveryOptionsUpdateResponse build() {
            return new PolygonDeliveryOptionsUpdateResponse(polygonId, errors);
        }
    }
}
