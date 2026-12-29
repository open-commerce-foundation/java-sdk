package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AccrualTypesResponse {

    @JsonProperty("accrual_types")
    private final List<AccrualTypeInfo> accrualTypes;
    @JsonProperty("next_cursor")
    private final String nextCursor;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AccrualTypesResponse(@JsonProperty("accrual_types") List<AccrualTypeInfo> accrualTypes,
            @JsonProperty("next_cursor") String nextCursor) {
        this.accrualTypes = accrualTypes;
        this.nextCursor = nextCursor;
    }

    public List<AccrualTypeInfo> accrualTypes() {
        return this.accrualTypes;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccrualTypesResponse)) {
            return false;
        }
        AccrualTypesResponse other = (AccrualTypesResponse) obj;
        return java.util.Objects.equals(this.accrualTypes, other.accrualTypes)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.accrualTypes, this.nextCursor);
    }

    @Override
    public String toString() {
        return new StringBuilder("AccrualTypesResponse[")
                .append("accrualTypes=").append(this.accrualTypes)
                .append(", nextCursor=").append(this.nextCursor)
                .append(']').toString();
    }

    public void validate() {
        if (accrualTypes == null) {
            throw new IllegalArgumentException("AccrualTypesResponse.accrualTypes is required");
        }
        if (accrualTypes != null) {
            for (var item2 : accrualTypes) {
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

        private List<AccrualTypeInfo> accrualTypes;
        private String nextCursor;

        public Builder accrualTypes(List<AccrualTypeInfo> value) {
            this.accrualTypes = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public AccrualTypesResponse build() {
            return new AccrualTypesResponse(accrualTypes, nextCursor);
        }
    }
}
