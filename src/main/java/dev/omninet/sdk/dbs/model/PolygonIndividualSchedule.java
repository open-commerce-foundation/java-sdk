package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonIndividualSchedule {

    @JsonProperty("date")
    private final String date;
    @JsonProperty("shipping_cutoff")
    private final String shippingCutoff;
    @JsonProperty("is_works")
    private final Boolean isWorks;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonIndividualSchedule(@JsonProperty("date") String date,
            @JsonProperty("shipping_cutoff") String shippingCutoff,
            @JsonProperty("is_works") Boolean isWorks) {
        this.date = date;
        this.shippingCutoff = shippingCutoff;
        this.isWorks = isWorks;
    }

    public String date() {
        return this.date;
    }

    public String shippingCutoff() {
        return this.shippingCutoff;
    }

    public Boolean isWorks() {
        return this.isWorks;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonIndividualSchedule)) {
            return false;
        }
        PolygonIndividualSchedule other = (PolygonIndividualSchedule) obj;
        return java.util.Objects.equals(this.date, other.date)
                && java.util.Objects.equals(this.shippingCutoff, other.shippingCutoff)
                && java.util.Objects.equals(this.isWorks, other.isWorks);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.date, this.shippingCutoff, this.isWorks);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonIndividualSchedule[")
                .append("date=").append(this.date)
                .append(", shippingCutoff=").append(this.shippingCutoff)
                .append(", isWorks=").append(this.isWorks)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String date;
        private String shippingCutoff;
        private Boolean isWorks;

        public Builder date(String value) {
            this.date = value;
            return this;
        }

        public Builder shippingCutoff(String value) {
            this.shippingCutoff = value;
            return this;
        }

        public Builder isWorks(Boolean value) {
            this.isWorks = value;
            return this;
        }

        public PolygonIndividualSchedule build() {
            return new PolygonIndividualSchedule(date, shippingCutoff, isWorks);
        }
    }
}
