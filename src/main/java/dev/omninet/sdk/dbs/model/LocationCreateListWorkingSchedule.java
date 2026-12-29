package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationCreateListWorkingSchedule {

    @JsonProperty("day")
    private final LocationDayOfWeek day;
    @JsonProperty("schedule")
    private final LocationCreateListSchedule schedule;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationCreateListWorkingSchedule(@JsonProperty("day") LocationDayOfWeek day,
            @JsonProperty("schedule") LocationCreateListSchedule schedule) {
        this.day = day;
        this.schedule = schedule;
    }

    public LocationDayOfWeek day() {
        return this.day;
    }

    public LocationCreateListSchedule schedule() {
        return this.schedule;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationCreateListWorkingSchedule)) {
            return false;
        }
        LocationCreateListWorkingSchedule other = (LocationCreateListWorkingSchedule) obj;
        return java.util.Objects.equals(this.day, other.day)
                && java.util.Objects.equals(this.schedule, other.schedule);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.day, this.schedule);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationCreateListWorkingSchedule[")
                .append("day=").append(this.day)
                .append(", schedule=").append(this.schedule)
                .append(']').toString();
    }

    public void validate() {
        if (day == null) {
            throw new IllegalArgumentException("LocationCreateListWorkingSchedule.day is required");
        }

        if (schedule == null) {
            throw new IllegalArgumentException("LocationCreateListWorkingSchedule.schedule is required");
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
        private LocationCreateListSchedule schedule;

        public Builder day(LocationDayOfWeek value) {
            this.day = value;
            return this;
        }

        public Builder schedule(LocationCreateListSchedule value) {
            this.schedule = value;
            return this;
        }

        public LocationCreateListWorkingSchedule build() {
            return new LocationCreateListWorkingSchedule(day, schedule);
        }
    }
}
