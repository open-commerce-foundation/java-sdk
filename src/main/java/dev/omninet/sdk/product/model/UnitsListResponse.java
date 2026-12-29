package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class UnitsListResponse {

    @JsonProperty("units")
    private final List<UnitsListUnit> units;
    @JsonProperty("pagination")
    private final UnitsListPaginationResult pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UnitsListResponse(@JsonProperty("units") List<UnitsListUnit> units,
            @JsonProperty("pagination") UnitsListPaginationResult pagination) {
        this.units = units;
        this.pagination = pagination;
    }

    public List<UnitsListUnit> units() {
        return this.units;
    }

    public UnitsListPaginationResult pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnitsListResponse)) {
            return false;
        }
        UnitsListResponse other = (UnitsListResponse) obj;
        return java.util.Objects.equals(this.units, other.units)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.units, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("UnitsListResponse[")
                .append("units=").append(this.units)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (units == null) {
            throw new IllegalArgumentException("UnitsListResponse.units is required");
        }
        if (units != null) {
            for (var item2 : units) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (pagination == null) {
            throw new IllegalArgumentException("UnitsListResponse.pagination is required");
        }
        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<UnitsListUnit> units;
        private UnitsListPaginationResult pagination;

        public Builder units(List<UnitsListUnit> value) {
            this.units = value;
            return this;
        }

        public Builder pagination(UnitsListPaginationResult value) {
            this.pagination = value;
            return this;
        }

        public UnitsListResponse build() {
            return new UnitsListResponse(units, pagination);
        }
    }
}
