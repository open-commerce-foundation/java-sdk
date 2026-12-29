package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnStatusUpdateResponse {

    @JsonProperty("return_id")
    private final String returnId;
    @JsonProperty("status")
    private final ReturnStatus status;
    @JsonProperty("returns")
    private final ReturnListItem returns;
    @JsonProperty("errors")
    private final List<ReturnStatusFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnStatusUpdateResponse(@JsonProperty("return_id") String returnId,
            @JsonProperty("status") ReturnStatus status,
            @JsonProperty("returns") ReturnListItem returns,
            @JsonProperty("errors") List<ReturnStatusFieldError> errors) {
        this.returnId = returnId;
        this.status = status;
        this.returns = returns;
        this.errors = errors;
    }

    public String returnId() {
        return this.returnId;
    }

    public ReturnStatus status() {
        return this.status;
    }

    public ReturnListItem returns() {
        return this.returns;
    }

    public List<ReturnStatusFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnStatusUpdateResponse)) {
            return false;
        }
        ReturnStatusUpdateResponse other = (ReturnStatusUpdateResponse) obj;
        return java.util.Objects.equals(this.returnId, other.returnId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.returns, other.returns)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.returnId, this.status, this.returns, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnStatusUpdateResponse[")
                .append("returnId=").append(this.returnId)
                .append(", status=").append(this.status)
                .append(", returns=").append(this.returns)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (returnId == null) {
            throw new IllegalArgumentException("ReturnStatusUpdateResponse.returnId is required");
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
        private ReturnStatus status;
        private ReturnListItem returns;
        private List<ReturnStatusFieldError> errors;

        public Builder returnId(String value) {
            this.returnId = value;
            return this;
        }

        public Builder status(ReturnStatus value) {
            this.status = value;
            return this;
        }

        public Builder returns(ReturnListItem value) {
            this.returns = value;
            return this;
        }

        public Builder errors(List<ReturnStatusFieldError> value) {
            this.errors = value;
            return this;
        }

        public ReturnStatusUpdateResponse build() {
            return new ReturnStatusUpdateResponse(returnId, status, returns, errors);
        }
    }
}
