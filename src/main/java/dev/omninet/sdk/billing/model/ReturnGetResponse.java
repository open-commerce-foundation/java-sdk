package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnGetResponse {

    @JsonProperty("returns")
    private final List<ReturnItem> returns;
    @JsonProperty("next_cursor")
    private final String nextCursor;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnGetResponse(@JsonProperty("returns") List<ReturnItem> returns,
            @JsonProperty("next_cursor") String nextCursor) {
        this.returns = returns;
        this.nextCursor = nextCursor;
    }

    public List<ReturnItem> returns() {
        return this.returns;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnGetResponse)) {
            return false;
        }
        ReturnGetResponse other = (ReturnGetResponse) obj;
        return java.util.Objects.equals(this.returns, other.returns)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.returns, this.nextCursor);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnGetResponse[")
                .append("returns=").append(this.returns)
                .append(", nextCursor=").append(this.nextCursor)
                .append(']').toString();
    }

    public void validate() {
        if (returns == null) {
            throw new IllegalArgumentException("ReturnGetResponse.returns is required");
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

        private List<ReturnItem> returns;
        private String nextCursor;

        public Builder returns(List<ReturnItem> value) {
            this.returns = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public ReturnGetResponse build() {
            return new ReturnGetResponse(returns, nextCursor);
        }
    }
}
