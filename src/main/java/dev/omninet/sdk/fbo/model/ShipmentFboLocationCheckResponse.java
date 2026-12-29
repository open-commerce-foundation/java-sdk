package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboLocationCheckResponse {

    @JsonProperty("locations")
    private final List<ShipmentFboLocationCheckItem> locations;
    @JsonProperty("checked_by")
    private final ShipmentFboLocationCheckBasis checkedBy;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("errors")
    private final List<ShipmentLocationCheckFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboLocationCheckResponse(
            @JsonProperty("locations") List<ShipmentFboLocationCheckItem> locations,
            @JsonProperty("checked_by") ShipmentFboLocationCheckBasis checkedBy,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("errors") List<ShipmentLocationCheckFieldError> errors) {
        this.locations = locations;
        this.checkedBy = checkedBy;
        this.nextCursor = nextCursor;
        this.errors = errors;
    }

    public List<ShipmentFboLocationCheckItem> locations() {
        return this.locations;
    }

    public ShipmentFboLocationCheckBasis checkedBy() {
        return this.checkedBy;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public List<ShipmentLocationCheckFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboLocationCheckResponse)) {
            return false;
        }
        ShipmentFboLocationCheckResponse other = (ShipmentFboLocationCheckResponse) obj;
        return java.util.Objects.equals(this.locations, other.locations)
                && java.util.Objects.equals(this.checkedBy, other.checkedBy)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locations, this.checkedBy, this.nextCursor, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboLocationCheckResponse[")
                .append("locations=").append(this.locations)
                .append(", checkedBy=").append(this.checkedBy)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (locations != null) {
            for (var item2 : locations) {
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

        private List<ShipmentFboLocationCheckItem> locations;
        private ShipmentFboLocationCheckBasis checkedBy;
        private String nextCursor;
        private List<ShipmentLocationCheckFieldError> errors;

        public Builder locations(List<ShipmentFboLocationCheckItem> value) {
            this.locations = value;
            return this;
        }

        public Builder checkedBy(ShipmentFboLocationCheckBasis value) {
            this.checkedBy = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder errors(List<ShipmentLocationCheckFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentFboLocationCheckResponse build() {
            return new ShipmentFboLocationCheckResponse(locations, checkedBy, nextCursor, errors);
        }
    }
}
