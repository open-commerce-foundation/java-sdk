package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketSchedule {

    @JsonProperty("time_start")
    private final String timeStart;
    @JsonProperty("time_end")
    private final String timeEnd;
    @JsonProperty("break")
    private final String break_;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketSchedule(@JsonProperty("time_start") String timeStart,
            @JsonProperty("time_end") String timeEnd,
            @JsonProperty("break") String break_) {
        this.timeStart = timeStart;
        this.timeEnd = timeEnd;
        this.break_ = break_;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMarketSchedule)) {
            return false;
        }
        LocationMarketSchedule other = (LocationMarketSchedule) obj;
        return java.util.Objects.equals(this.timeStart, other.timeStart)
                && java.util.Objects.equals(this.timeEnd, other.timeEnd)
                && java.util.Objects.equals(this.break_, other.break_);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.timeStart, this.timeEnd, this.break_);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketSchedule[")
                .append("timeStart=").append(this.timeStart)
                .append(", timeEnd=").append(this.timeEnd)
                .append(", break_=").append(this.break_)
                .append(']').toString();
    }

    public void validate() {
        if (timeStart == null) {
            throw new IllegalArgumentException("LocationMarketSchedule.timeStart is required");
        }

        if (timeEnd == null) {
            throw new IllegalArgumentException("LocationMarketSchedule.timeEnd is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String timeStart;
        private String timeEnd;
        private String break_;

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

        public LocationMarketSchedule build() {
            return new LocationMarketSchedule(timeStart, timeEnd, break_);
        }
    }
}
