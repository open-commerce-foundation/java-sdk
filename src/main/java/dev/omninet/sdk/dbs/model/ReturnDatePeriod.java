package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnDatePeriod {

    @JsonProperty("since")
    private final OffsetDateTime since;
    @JsonProperty("to")
    private final OffsetDateTime to;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnDatePeriod(@JsonProperty("since") OffsetDateTime since,
            @JsonProperty("to") OffsetDateTime to) {
        this.since = since;
        this.to = to;
    }

    public OffsetDateTime since() {
        return this.since;
    }

    public OffsetDateTime to() {
        return this.to;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnDatePeriod)) {
            return false;
        }
        ReturnDatePeriod other = (ReturnDatePeriod) obj;
        return java.util.Objects.equals(this.since, other.since)
                && java.util.Objects.equals(this.to, other.to);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.since, this.to);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnDatePeriod[")
                .append("since=").append(this.since)
                .append(", to=").append(this.to)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private OffsetDateTime since;
        private OffsetDateTime to;

        public Builder since(OffsetDateTime value) {
            this.since = value;
            return this;
        }

        public Builder to(OffsetDateTime value) {
            this.to = value;
            return this;
        }

        public ReturnDatePeriod build() {
            return new ReturnDatePeriod(since, to);
        }
    }
}
