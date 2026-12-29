package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnGetResponse {

    @JsonProperty("returns")
    private final ReturnGetDetails returns;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnGetResponse(@JsonProperty("returns") ReturnGetDetails returns) {
        this.returns = returns;
    }

    public ReturnGetDetails returns() {
        return this.returns;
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
        return java.util.Objects.equals(this.returns, other.returns);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.returns);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnGetResponse[")
                .append("returns=").append(this.returns)
                .append(']').toString();
    }

    public void validate() {
        if (returns == null) {
            throw new IllegalArgumentException("ReturnGetResponse.returns is required");
        }
        if (returns != null) {
            returns.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ReturnGetDetails returns;

        public Builder returns(ReturnGetDetails value) {
            this.returns = value;
            return this;
        }

        public ReturnGetResponse build() {
            return new ReturnGetResponse(returns);
        }
    }
}
