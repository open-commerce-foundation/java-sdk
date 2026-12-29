package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnGetRequest {

    @JsonProperty("return_id")
    private final String returnId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnGetRequest(@JsonProperty("return_id") String returnId) {
        this.returnId = returnId;
    }

    public String returnId() {
        return this.returnId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnGetRequest)) {
            return false;
        }
        ReturnGetRequest other = (ReturnGetRequest) obj;
        return java.util.Objects.equals(this.returnId, other.returnId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.returnId);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnGetRequest[")
                .append("returnId=").append(this.returnId)
                .append(']').toString();
    }

    public void validate() {
        if (returnId == null) {
            throw new IllegalArgumentException("ReturnGetRequest.returnId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String returnId;

        public Builder returnId(String value) {
            this.returnId = value;
            return this;
        }

        public ReturnGetRequest build() {
            return new ReturnGetRequest(returnId);
        }
    }
}
