package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonTrunkSchedule {

    @JsonProperty("working_schedule")
    private final List<PolygonWorkingSchedule> workingSchedule;
    @JsonProperty("individual_schedule")
    private final List<PolygonIndividualSchedule> individualSchedule;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonTrunkSchedule(
            @JsonProperty("working_schedule") List<PolygonWorkingSchedule> workingSchedule,
            @JsonProperty("individual_schedule") List<PolygonIndividualSchedule> individualSchedule) {
        this.workingSchedule = workingSchedule;
        this.individualSchedule = individualSchedule;
    }

    public List<PolygonWorkingSchedule> workingSchedule() {
        return this.workingSchedule;
    }

    public List<PolygonIndividualSchedule> individualSchedule() {
        return this.individualSchedule;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonTrunkSchedule)) {
            return false;
        }
        PolygonTrunkSchedule other = (PolygonTrunkSchedule) obj;
        return java.util.Objects.equals(this.workingSchedule, other.workingSchedule)
                && java.util.Objects.equals(this.individualSchedule, other.individualSchedule);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.workingSchedule, this.individualSchedule);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonTrunkSchedule[")
                .append("workingSchedule=").append(this.workingSchedule)
                .append(", individualSchedule=").append(this.individualSchedule)
                .append(']').toString();
    }

    public void validate() {
        if (workingSchedule != null) {
            for (var item2 : workingSchedule) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (individualSchedule != null) {
            for (var item2 : individualSchedule) {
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

        private List<PolygonWorkingSchedule> workingSchedule;
        private List<PolygonIndividualSchedule> individualSchedule;

        public Builder workingSchedule(List<PolygonWorkingSchedule> value) {
            this.workingSchedule = value;
            return this;
        }

        public Builder individualSchedule(List<PolygonIndividualSchedule> value) {
            this.individualSchedule = value;
            return this;
        }

        public PolygonTrunkSchedule build() {
            return new PolygonTrunkSchedule(workingSchedule, individualSchedule);
        }
    }
}
