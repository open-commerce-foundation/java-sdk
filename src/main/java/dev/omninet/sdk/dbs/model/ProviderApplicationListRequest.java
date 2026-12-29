package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProviderApplicationListRequest {

    @JsonProperty("filter")
    private final ProviderApplicationListFilter filter;
    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Integer limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProviderApplicationListRequest(@JsonProperty("filter") ProviderApplicationListFilter filter,
            @JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Integer limit) {
        this.filter = filter;
        this.cursor = cursor;
        this.limit = limit;
    }

    public ProviderApplicationListFilter filter() {
        return this.filter;
    }

    public String cursor() {
        return this.cursor;
    }

    public Integer limit() {
        return this.limit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProviderApplicationListRequest)) {
            return false;
        }
        ProviderApplicationListRequest other = (ProviderApplicationListRequest) obj;
        return java.util.Objects.equals(this.filter, other.filter)
                && java.util.Objects.equals(this.cursor, other.cursor)
                && java.util.Objects.equals(this.limit, other.limit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.filter, this.cursor, this.limit);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProviderApplicationListRequest[")
                .append("filter=").append(this.filter)
                .append(", cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    public void validate() {
        if (filter == null) {
            throw new IllegalArgumentException("ProviderApplicationListRequest.filter is required");
        }
        if (filter != null) {
            filter.validate();
        }

        if (limit == null) {
            throw new IllegalArgumentException("ProviderApplicationListRequest.limit is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ProviderApplicationListFilter filter;
        private String cursor;
        private Integer limit;

        public Builder filter(ProviderApplicationListFilter value) {
            this.filter = value;
            return this;
        }

        public Builder cursor(String value) {
            this.cursor = value;
            return this;
        }

        public Builder limit(Integer value) {
            this.limit = value;
            return this;
        }

        public ProviderApplicationListRequest build() {
            return new ProviderApplicationListRequest(filter, cursor, limit);
        }
    }
}
