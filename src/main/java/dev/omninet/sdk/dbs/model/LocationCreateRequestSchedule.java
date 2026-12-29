package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationCreateRequestSchedule {

    @JsonProperty("time_start")
    private final String timeStart;
    @JsonProperty("time_end")
    private final String timeEnd;
    @JsonProperty("break")
    private final String break_;
    @JsonProperty("shipping_cutoff")
    private final String shippingCutoff;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationCreateRequestSchedule(@JsonProperty("time_start") String timeStart,
            @JsonProperty("time_end") String timeEnd,
            @JsonProperty("break") String break_,
            @JsonProperty("shipping_cutoff") String shippingCutoff) {
        this.timeStart = timeStart;
        this.timeEnd = timeEnd;
        this.break_ = break_;
        this.shippingCutoff = shippingCutoff;
    }

    public String timeStart() {
        return this.timeStart;
    }

    public String timeEnd() {
        return this.timeEnd;
    }

    public String break_() {
        return this.break_;
    }

    public String shippingCutoff() {
        return this.shippingCutoff;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationCreateRequestSchedule)) {
            return false;
        }
        LocationCreateRequestSchedule other = (LocationCreateRequestSchedule) obj;
        return java.util.Objects.equals(this.timeStart, other.timeStart)
                && java.util.Objects.equals(this.timeEnd, other.timeEnd)
                && java.util.Objects.equals(this.break_, other.break_)
                && java.util.Objects.equals(this.shippingCutoff, other.shippingCutoff);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.timeStart, this.timeEnd, this.break_, this.shippingCutoff);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationCreateRequestSchedule[")
                .append("timeStart=").append(this.timeStart)
                .append(", timeEnd=").append(this.timeEnd)
                .append(", break_=").append(this.break_)
                .append(", shippingCutoff=").append(this.shippingCutoff)
                .append(']').toString();
    }

    public void validate() {
        if (timeStart == null) {
            throw new IllegalArgumentException("LocationCreateRequestSchedule.timeStart is required");
        }

        if (timeEnd == null) {
            throw new IllegalArgumentException("LocationCreateRequestSchedule.timeEnd is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String timeStart;
        private String timeEnd;
        private String break_;
        private String shippingCutoff;

        public Builder timeStart(String value) {
            this.timeStart = value;
            return this;
        }

        public Builder timeEnd(String value) {
            this.timeEnd = value;
            return this;
        }

        public Builder break_(String value) {
            this.break_ = value;
            return this;
        }

        public Builder shippingCutoff(String value) {
            this.shippingCutoff = value;
            return this;
        }

        public LocationCreateRequestSchedule build() {
            return new LocationCreateRequestSchedule(timeStart, timeEnd, break_, shippingCutoff);
        }
    }
}
