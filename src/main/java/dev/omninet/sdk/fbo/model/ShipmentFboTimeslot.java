package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboTimeslot {

    @JsonProperty("id")
    private final String id;
    @JsonProperty("start_time")
    private final OffsetDateTime startTime;
    @JsonProperty("end_time")
    private final OffsetDateTime endTime;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY, value = "acceptance_coef")
    private final BigDecimal acceptanceCoef;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboTimeslot(@JsonProperty("id") String id,
            @JsonProperty("start_time") OffsetDateTime startTime,
            @JsonProperty("end_time") OffsetDateTime endTime,
            @JsonProperty("acceptance_coef") BigDecimal acceptanceCoef) {
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.acceptanceCoef = acceptanceCoef;
    }

    public String id() {
        return this.id;
    }

    public OffsetDateTime startTime() {
        return this.startTime;
    }

    public OffsetDateTime endTime() {
        return this.endTime;
    }

    public BigDecimal acceptanceCoef() {
        return this.acceptanceCoef;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboTimeslot)) {
            return false;
        }
        ShipmentFboTimeslot other = (ShipmentFboTimeslot) obj;
        return java.util.Objects.equals(this.id, other.id)
                && java.util.Objects.equals(this.startTime, other.startTime)
                && java.util.Objects.equals(this.endTime, other.endTime)
                && java.util.Objects.equals(this.acceptanceCoef, other.acceptanceCoef);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.id, this.startTime, this.endTime, this.acceptanceCoef);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboTimeslot[")
                .append("id=").append(this.id)
                .append(", startTime=").append(this.startTime)
                .append(", endTime=").append(this.endTime)
                .append(", acceptanceCoef=").append(this.acceptanceCoef)
                .append(']').toString();
    }

    public void validate() {
        if (id == null) {
            throw new IllegalArgumentException("ShipmentFboTimeslot.id is required");
        }

        if (startTime == null) {
            throw new IllegalArgumentException("ShipmentFboTimeslot.startTime is required");
        }

        if (endTime == null) {
            throw new IllegalArgumentException("ShipmentFboTimeslot.endTime is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String id;
        private OffsetDateTime startTime;
        private OffsetDateTime endTime;
        private BigDecimal acceptanceCoef;

        public Builder id(String value) {
            this.id = value;
            return this;
        }

        public Builder startTime(OffsetDateTime value) {
            this.startTime = value;
            return this;
        }

        public Builder endTime(OffsetDateTime value) {
            this.endTime = value;
            return this;
        }

        public Builder acceptanceCoef(BigDecimal value) {
            this.acceptanceCoef = value;
            return this;
        }

        public ShipmentFboTimeslot build() {
            return new ShipmentFboTimeslot(id, startTime, endTime, acceptanceCoef);
        }
    }
}
