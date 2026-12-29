package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboTimeslotListResponse {

    @JsonProperty("results")
    private final List<ShipmentFboTimeslotListResult> results;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboTimeslotListResponse(
            @JsonProperty("results") List<ShipmentFboTimeslotListResult> results) {
        this.results = results;
    }

    public List<ShipmentFboTimeslotListResult> results() {
        return this.results;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboTimeslotListResponse)) {
            return false;
        }
        ShipmentFboTimeslotListResponse other = (ShipmentFboTimeslotListResponse) obj;
        return java.util.Objects.equals(this.results, other.results);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.results);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboTimeslotListResponse[")
                .append("results=").append(this.results)
                .append(']').toString();
    }

    public void validate() {
        if (results == null) {
            throw new IllegalArgumentException("ShipmentFboTimeslotListResponse.results is required");
        }
        if (results != null) {
            for (var item2 : results) {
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

        private List<ShipmentFboTimeslotListResult> results;

        public Builder results(List<ShipmentFboTimeslotListResult> value) {
            this.results = value;
            return this;
        }

        public ShipmentFboTimeslotListResponse build() {
            return new ShipmentFboTimeslotListResponse(results);
        }
    }
}
