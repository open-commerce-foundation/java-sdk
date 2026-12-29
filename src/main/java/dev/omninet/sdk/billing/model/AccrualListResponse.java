package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AccrualListResponse {

    @JsonProperty("accruals")
    private final List<Accrual> accruals;
    @JsonProperty("next_cursor")
    private final String nextCursor;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AccrualListResponse(@JsonProperty("accruals") List<Accrual> accruals,
            @JsonProperty("next_cursor") String nextCursor) {
        this.accruals = accruals;
        this.nextCursor = nextCursor;
    }

    public List<Accrual> accruals() {
        return this.accruals;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccrualListResponse)) {
            return false;
        }
        AccrualListResponse other = (AccrualListResponse) obj;
        return java.util.Objects.equals(this.accruals, other.accruals)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.accruals, this.nextCursor);
    }

    @Override
    public String toString() {
        return new StringBuilder("AccrualListResponse[")
                .append("accruals=").append(this.accruals)
                .append(", nextCursor=").append(this.nextCursor)
                .append(']').toString();
    }

    public void validate() {
        if (accruals == null) {
            throw new IllegalArgumentException("AccrualListResponse.accruals is required");
        }
        if (accruals != null) {
            for (var item2 : accruals) {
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

        private List<Accrual> accruals;
        private String nextCursor;

        public Builder accruals(List<Accrual> value) {
            this.accruals = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public AccrualListResponse build() {
            return new AccrualListResponse(accruals, nextCursor);
        }
    }
}
