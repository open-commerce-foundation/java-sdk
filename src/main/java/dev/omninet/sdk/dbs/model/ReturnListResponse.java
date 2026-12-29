package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnListResponse {

    @JsonProperty("returns")
    private final List<ReturnListItem> returns;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnListResponse(@JsonProperty("returns") List<ReturnListItem> returns,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.returns = returns;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<ReturnListItem> returns() {
        return this.returns;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Long total() {
        return this.total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnListResponse)) {
            return false;
        }
        ReturnListResponse other = (ReturnListResponse) obj;
        return java.util.Objects.equals(this.returns, other.returns)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.returns, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnListResponse[")
                .append("returns=").append(this.returns)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (returns == null) {
            throw new IllegalArgumentException("ReturnListResponse.returns is required");
        }
        if (returns != null) {
            for (var item2 : returns) {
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

        private List<ReturnListItem> returns;
        private String nextCursor;
        private Long total;

        public Builder returns(List<ReturnListItem> value) {
            this.returns = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder total(Long value) {
            this.total = value;
            return this;
        }

        public ReturnListResponse build() {
            return new ReturnListResponse(returns, nextCursor, total);
        }
    }
}
