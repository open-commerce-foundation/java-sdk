package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationCreateRequestIndividualSchedule {

    @JsonProperty("date")
    private final String date;
    @JsonProperty("schedule")
    private final LocationCreateRequestSchedule schedule;
    @JsonProperty("is_works")
    private final Boolean isWorks;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationCreateRequestIndividualSchedule(@JsonProperty("date") String date,
            @JsonProperty("schedule") LocationCreateRequestSchedule schedule,
            @JsonProperty("is_works") Boolean isWorks) {
        this.date = date;
        this.schedule = schedule;
        this.isWorks = isWorks;
    }

    public String date() {
        return this.date;
    }

    public LocationCreateRequestSchedule schedule() {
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
        if (!(obj instanceof LocationCreateRequestIndividualSchedule)) {
            return false;
        }
        LocationCreateRequestIndividualSchedule other = (LocationCreateRequestIndividualSchedule) obj;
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
        return new StringBuilder("LocationCreateRequestIndividualSchedule[")
                .append("date=").append(this.date)
                .append(", schedule=").append(this.schedule)
                .append(", isWorks=").append(this.isWorks)
                .append(']').toString();
    }

    public void validate() {
        if (date == null) {
            throw new IllegalArgumentException("LocationCreateRequestIndividualSchedule.date is required");
        }

        if (schedule == null) {
            throw new IllegalArgumentException(
                    "LocationCreateRequestIndividualSchedule.schedule is required");
        }
        if (schedule != null) {
            schedule.validate();
        }

        if (isWorks == null) {
            throw new IllegalArgumentException("LocationCreateRequestIndividualSchedule.isWorks is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String date;
        private LocationCreateRequestSchedule schedule;
        private Boolean isWorks;

        public Builder date(String value) {
            this.date = value;
            return this;
        }

        public Builder schedule(LocationCreateRequestSchedule value) {
            this.schedule = value;
            return this;
        }

        public Builder isWorks(Boolean value) {
            this.isWorks = value;
            return this;
        }

        public LocationCreateRequestIndividualSchedule build() {
            return new LocationCreateRequestIndividualSchedule(date, schedule, isWorks);
        }
    }
}
