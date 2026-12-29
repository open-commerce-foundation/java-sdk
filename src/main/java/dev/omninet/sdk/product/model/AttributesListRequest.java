package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesListRequest {

    @JsonProperty("filter")
    private final AttributesListRequestFilter filter;
    @JsonProperty("pagination")
    private final AttributesListPagination pagination;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesListRequest(@JsonProperty("filter") AttributesListRequestFilter filter,
            @JsonProperty("pagination") AttributesListPagination pagination) {
        this.filter = filter;
        this.pagination = pagination;
    }

    public AttributesListRequestFilter filter() {
        return this.filter;
    }

    public AttributesListPagination pagination() {
        return this.pagination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesListRequest)) {
            return false;
        }
        AttributesListRequest other = (AttributesListRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.pagination, other.pagination);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.pagination);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesListRequest[")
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

        private AttributesListRequestFilter filter;
        private AttributesListPagination pagination;

        public Builder filter(AttributesListRequestFilter value) {
            this.filter = value;
            return this;
        }

        public Builder pagination(AttributesListPagination value) {
            this.pagination = value;
            return this;
        }

        public AttributesListRequest build() {
            return new AttributesListRequest(filter, pagination);
        }
    }
}
