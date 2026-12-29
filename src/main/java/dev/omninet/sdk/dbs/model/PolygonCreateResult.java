package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonCreateResult {

    @JsonProperty("polygon_id")
    private final String polygonId;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("status")
    private final PolygonStatus status;
    @JsonProperty("errors")
    private final List<PolygonCreateFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonCreateResult(@JsonProperty("polygon_id") String polygonId,
            @JsonProperty("name") String name,
            @JsonProperty("status") PolygonStatus status,
            @JsonProperty("errors") List<PolygonCreateFieldError> errors) {
        this.polygonId = polygonId;
        this.name = name;
        this.status = status;
        this.errors = errors;
    }

    public String polygonId() {
        return this.polygonId;
    }

    public String name() {
        return this.name;
    }

    public PolygonStatus status() {
        return this.status;
    }

    public List<PolygonCreateFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonCreateResult)) {
            return false;
        }
        PolygonCreateResult other = (PolygonCreateResult) obj;
        return java.util.Objects.equals(this.polygonId, other.polygonId)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.polygonId, this.name, this.status, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonCreateResult[")
                .append("polygonId=").append(this.polygonId)
                .append(", name=").append(this.name)
                .append(", status=").append(this.status)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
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
        private String name;
        private PolygonStatus status;
        private List<PolygonCreateFieldError> errors;

        public Builder polygonId(String value) {
            this.polygonId = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder status(PolygonStatus value) {
            this.status = value;
            return this;
        }

        public Builder errors(List<PolygonCreateFieldError> value) {
            this.errors = value;
            return this;
        }

        public PolygonCreateResult build() {
            return new PolygonCreateResult(polygonId, name, status, errors);
        }
    }
}
