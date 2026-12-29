package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketWorkingSchedule {

    @JsonProperty("day")
    private final LocationMarketDayOfWeek day;
    @JsonProperty("schedule")
    private final LocationMarketSchedule schedule;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketWorkingSchedule(@JsonProperty("day") LocationMarketDayOfWeek day,
            @JsonProperty("schedule") LocationMarketSchedule schedule) {
        this.day = day;
        this.schedule = schedule;
    }

    public LocationMarketDayOfWeek day() {
        return this.day;
    }

    public LocationMarketSchedule schedule() {
        return this.schedule;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMarketWorkingSchedule)) {
            return false;
        }
        LocationMarketWorkingSchedule other = (LocationMarketWorkingSchedule) obj;
        return java.util.Objects.equals(this.day, other.day)
                && java.util.Objects.equals(this.schedule, other.schedule);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.day, this.schedule);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketWorkingSchedule[")
                .append("day=").append(this.day)
                .append(", schedule=").append(this.schedule)
                .append(']').toString();
    }

    public void validate() {
        if (day == null) {
            throw new IllegalArgumentException("LocationMarketWorkingSchedule.day is required");
        }

        if (schedule == null) {
            throw new IllegalArgumentException("LocationMarketWorkingSchedule.schedule is required");
        }
        if (schedule != null) {
            schedule.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private LocationMarketDayOfWeek day;
        private LocationMarketSchedule schedule;

        public Builder day(LocationMarketDayOfWeek value) {
            this.day = value;
            return this;
        }

        public Builder schedule(LocationMarketSchedule value) {
            this.schedule = value;
            return this;
        }

        public LocationMarketWorkingSchedule build() {
            return new LocationMarketWorkingSchedule(day, schedule);
        }
    }
}
