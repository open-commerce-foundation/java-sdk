package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PeriodListResponse {

    @JsonProperty("periods")
    private final List<BillingPeriod> periods;
    @JsonProperty("next_cursor")
    private final String nextCursor;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PeriodListResponse(@JsonProperty("periods") List<BillingPeriod> periods,
            @JsonProperty("next_cursor") String nextCursor) {
        this.periods = periods;
        this.nextCursor = nextCursor;
    }

    public List<BillingPeriod> periods() {
        return this.periods;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PeriodListResponse)) {
            return false;
        }
        PeriodListResponse other = (PeriodListResponse) obj;
        return java.util.Objects.equals(this.periods, other.periods)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.periods, this.nextCursor);
    }

    @Override
    public String toString() {
        return new StringBuilder("PeriodListResponse[")
                .append("periods=").append(this.periods)
                .append(", nextCursor=").append(this.nextCursor)
                .append(']').toString();
    }

    public void validate() {
        if (periods == null) {
            throw new IllegalArgumentException("PeriodListResponse.periods is required");
        }
        if (periods != null) {
            for (var item2 : periods) {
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

        private List<BillingPeriod> periods;
        private String nextCursor;

        public Builder periods(List<BillingPeriod> value) {
            this.periods = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public PeriodListResponse build() {
            return new PeriodListResponse(periods, nextCursor);
        }
    }
}
