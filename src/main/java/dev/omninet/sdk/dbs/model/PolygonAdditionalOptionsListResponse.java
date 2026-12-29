package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonAdditionalOptionsListResponse {

    @JsonProperty("options")
    private final List<PolygonAdditionalOptionsListItem> options;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonAdditionalOptionsListResponse(
            @JsonProperty("options") List<PolygonAdditionalOptionsListItem> options) {
        this.options = options;
    }

    public List<PolygonAdditionalOptionsListItem> options() {
        return this.options;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonAdditionalOptionsListResponse)) {
            return false;
        }
        PolygonAdditionalOptionsListResponse other = (PolygonAdditionalOptionsListResponse) obj;
        return java.util.Objects.equals(this.options, other.options);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.options);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonAdditionalOptionsListResponse[")
                .append("options=").append(this.options)
                .append(']').toString();
    }

    public void validate() {
        if (options == null) {
            throw new IllegalArgumentException("PolygonAdditionalOptionsListResponse.options is required");
        }
        if (options != null) {
            for (var item2 : options) {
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

        private List<PolygonAdditionalOptionsListItem> options;

        public Builder options(List<PolygonAdditionalOptionsListItem> value) {
            this.options = value;
            return this;
        }

        public PolygonAdditionalOptionsListResponse build() {
            return new PolygonAdditionalOptionsListResponse(options);
        }
    }
}
