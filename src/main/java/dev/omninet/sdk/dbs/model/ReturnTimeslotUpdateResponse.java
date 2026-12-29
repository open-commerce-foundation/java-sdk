package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnTimeslotUpdateResponse {

    @JsonProperty("return_id")
    private final String returnId;
    @JsonProperty("returns")
    private final ReturnListItem returns;
    @JsonProperty("errors")
    private final List<ReturnTimeslotFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnTimeslotUpdateResponse(@JsonProperty("return_id") String returnId,
            @JsonProperty("returns") ReturnListItem returns,
            @JsonProperty("errors") List<ReturnTimeslotFieldError> errors) {
        this.returnId = returnId;
        this.returns = returns;
        this.errors = errors;
    }

    public String returnId() {
        return this.returnId;
    }

    public ReturnListItem returns() {
        return this.returns;
    }

    public List<ReturnTimeslotFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnTimeslotUpdateResponse)) {
            return false;
        }
        ReturnTimeslotUpdateResponse other = (ReturnTimeslotUpdateResponse) obj;
        return java.util.Objects.equals(this.returnId, other.returnId)
                && java.util.Objects.equals(this.returns, other.returns)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.returnId, this.returns, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnTimeslotUpdateResponse[")
                .append("returnId=").append(this.returnId)
                .append(", returns=").append(this.returns)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (returnId == null) {
            throw new IllegalArgumentException("ReturnTimeslotUpdateResponse.returnId is required");
        }

        if (returns != null) {
            returns.validate();
        }

        if (errors != null) {
            for (var item2 : errors) {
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

        private String returnId;
        private ReturnListItem returns;
        private List<ReturnTimeslotFieldError> errors;

        public Builder returnId(String value) {
            this.returnId = value;
            return this;
        }

        public Builder returns(ReturnListItem value) {
            this.returns = value;
            return this;
        }

        public Builder errors(List<ReturnTimeslotFieldError> value) {
            this.errors = value;
            return this;
        }

        public ReturnTimeslotUpdateResponse build() {
            return new ReturnTimeslotUpdateResponse(returnId, returns, errors);
        }
    }
}
