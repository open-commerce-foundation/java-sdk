package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class UnitsListRequest {

    @JsonProperty("filter")
    private final UnitsListRequestFilter filter;
    @JsonProperty("pagination")
    private final UnitsListPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public UnitsListRequest(@JsonProperty("filter") UnitsListRequestFilter filter,
            @JsonProperty("pagination") UnitsListPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public UnitsListRequestFilter filter() {
        return this.filter;
    }

    public UnitsListPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnitsListRequest)) {
            return false;
        }
        UnitsListRequest other = (UnitsListRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("UnitsListRequest[")
                .append("filter=").append(this.filter)
                .append(", pagination=").append(this.pagination)
                .append(']').toString();
    }

    public void validate() {
        if (filter != null) {
            filter.validate();
        }

        if (pagination != null) {
            pagination.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private UnitsListRequestFilter filter;
        private UnitsListPagination pagination;

        public Builder filter(UnitsListRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(UnitsListPagination value) {
            this.pagination = value;
            return this;
        }

        public UnitsListRequest build() {
            return new UnitsListRequest(filter, pagination);
        }
    }
}
