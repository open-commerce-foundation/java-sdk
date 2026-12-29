package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketFbsWorkingSchedule {

    @JsonProperty("day")
    private final LocationMarketDayOfWeek day;
    @JsonProperty("schedule")
    private final LocationMarketFbsSchedule schedule;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketFbsWorkingSchedule(@JsonProperty("day") LocationMarketDayOfWeek day,
            @JsonProperty("schedule") LocationMarketFbsSchedule schedule) {
        this.day = day;
        this.schedule = schedule;
    }

    public LocationMarketDayOfWeek day() {
        return this.day;
    }

    public LocationMarketFbsSchedule schedule() {
        return this.schedule;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMarketFbsWorkingSchedule)) {
            return false;
        }
        LocationMarketFbsWorkingSchedule other = (LocationMarketFbsWorkingSchedule) obj;
        return java.util.Objects.equals(this.day, other.day)
                && java.util.Objects.equals(this.schedule, other.schedule);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.day, this.schedule);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketFbsWorkingSchedule[")
                .append("day=").append(this.day)
                .append(", schedule=").append(this.schedule)
                .append(']').toString();
    }

    public void validate() {
        if (day == null) {
            throw new IllegalArgumentException("LocationMarketFbsWorkingSchedule.day is required");
        }

        if (schedule == null) {
            throw new IllegalArgumentException("LocationMarketFbsWorkingSchedule.schedule is required");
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
        private LocationMarketFbsSchedule schedule;

        public Builder day(LocationMarketDayOfWeek value) {
            this.day = value;
            return this;
        }

        public Builder schedule(LocationMarketFbsSchedule value) {
            this.schedule = value;
            return this;
        }

        public LocationMarketFbsWorkingSchedule build() {
            return new LocationMarketFbsWorkingSchedule(day, schedule);
        }
    }
}
