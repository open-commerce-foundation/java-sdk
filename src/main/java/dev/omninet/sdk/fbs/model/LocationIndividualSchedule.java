package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationIndividualSchedule {

    @JsonProperty("date")
    private final String date;
    @JsonProperty("schedule")
    private final LocationSchedule schedule;
    @JsonProperty("is_works")
    private final Boolean isWorks;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationIndividualSchedule(@JsonProperty("date") String date,
            @JsonProperty("schedule") LocationSchedule schedule,
            @JsonProperty("is_works") Boolean isWorks) {
        this.date = date;
        this.schedule = schedule;
        this.isWorks = isWorks;
    }

    public String date() {
        return this.date;
    }

    public LocationSchedule schedule() {
        return this.schedule;
    }

    public Boolean isWorks() {
        return this.isWorks;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationIndividualSchedule)) {
            return false;
        }
        LocationIndividualSchedule other = (LocationIndividualSchedule) obj;
        return java.util.Objects.equals(this.date, other.date)
                && java.util.Objects.equals(this.schedule, other.schedule)
                && java.util.Objects.equals(this.isWorks, other.isWorks);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.date, this.schedule, this.isWorks);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationIndividualSchedule[")
                .append("date=").append(this.date)
                .append(", schedule=").append(this.schedule)
                .append(", isWorks=").append(this.isWorks)
                .append(']').toString();
    }

    public void validate() {
        if (date == null) {
            throw new IllegalArgumentException("LocationIndividualSchedule.date is required");
        }

        if (schedule == null) {
            throw new IllegalArgumentException("LocationIndividualSchedule.schedule is required");
        }
        if (schedule != null) {
            schedule.validate();
        }

        if (isWorks == null) {
            throw new IllegalArgumentException("LocationIndividualSchedule.isWorks is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String date;
        private LocationSchedule schedule;
        private Boolean isWorks;

        public Builder date(String value) {
            this.date = value;
            return this;
        }

        public Builder schedule(LocationSchedule value) {
            this.schedule = value;
            return this;
        }

        public Builder isWorks(Boolean value) {
            this.isWorks = value;
            return this;
        }

        public LocationIndividualSchedule build() {
            return new LocationIndividualSchedule(date, schedule, isWorks);
        }
    }
}
