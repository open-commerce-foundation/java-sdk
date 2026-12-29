package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationWorkingSchedule {

    @JsonProperty("day")
    private final LocationDayOfWeek day;
    @JsonProperty("schedule")
    private final LocationSchedule schedule;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationWorkingSchedule(@JsonProperty("day") LocationDayOfWeek day,
            @JsonProperty("schedule") LocationSchedule schedule) {
        this.day = day;
        this.schedule = schedule;
    }

    public LocationDayOfWeek day() {
        return this.day;
    }

    public LocationSchedule schedule() {
        return this.schedule;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationWorkingSchedule)) {
            return false;
        }
        LocationWorkingSchedule other = (LocationWorkingSchedule) obj;
        return java.util.Objects.equals(this.day, other.day)
                && java.util.Objects.equals(this.schedule, other.schedule);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.day, this.schedule);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationWorkingSchedule[")
                .append("day=").append(this.day)
                .append(", schedule=").append(this.schedule)
                .append(']').toString();
    }

    public void validate() {
        if (day == null) {
            throw new IllegalArgumentException("LocationWorkingSchedule.day is required");
        }

        if (schedule == null) {
            throw new IllegalArgumentException("LocationWorkingSchedule.schedule is required");
        }
        if (schedule != null) {
            schedule.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private LocationDayOfWeek day;
        private LocationSchedule schedule;

        public Builder day(LocationDayOfWeek value) {
            this.day = value;
            return this;
        }

        public Builder schedule(LocationSchedule value) {
            this.schedule = value;
            return this;
        }

        public LocationWorkingSchedule build() {
            return new LocationWorkingSchedule(day, schedule);
        }
    }
}
