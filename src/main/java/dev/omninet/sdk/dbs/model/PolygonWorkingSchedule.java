package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonWorkingSchedule {

    @JsonProperty("day")
    private final LocationDayOfWeek day;
    @JsonProperty("shipping_cutoff")
    private final String shippingCutoff;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonWorkingSchedule(@JsonProperty("day") LocationDayOfWeek day,
            @JsonProperty("shipping_cutoff") String shippingCutoff) {
        this.day = day;
        this.shippingCutoff = shippingCutoff;
    }

    public LocationDayOfWeek day() {
        return this.day;
    }

    public String shippingCutoff() {
        return this.shippingCutoff;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonWorkingSchedule)) {
            return false;
        }
        PolygonWorkingSchedule other = (PolygonWorkingSchedule) obj;
        return java.util.Objects.equals(this.day, other.day)
                && java.util.Objects.equals(this.shippingCutoff, other.shippingCutoff);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.day, this.shippingCutoff);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonWorkingSchedule[")
                .append("day=").append(this.day)
                .append(", shippingCutoff=").append(this.shippingCutoff)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private LocationDayOfWeek day;
        private String shippingCutoff;

        public Builder day(LocationDayOfWeek value) {
            this.day = value;
            return this;
        }

        public Builder shippingCutoff(String value) {
            this.shippingCutoff = value;
            return this;
        }

        public PolygonWorkingSchedule build() {
            return new PolygonWorkingSchedule(day, shippingCutoff);
        }
    }
}
