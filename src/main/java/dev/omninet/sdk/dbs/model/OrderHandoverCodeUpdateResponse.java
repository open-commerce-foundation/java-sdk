package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderHandoverCodeUpdateResponse {

    @JsonProperty("processed")
    private final Long processed;
    @JsonProperty("failed")
    private final List<OrderHandoverCodeUpdateFailedItem> failed;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderHandoverCodeUpdateResponse(@JsonProperty("processed") Long processed,
            @JsonProperty("failed") List<OrderHandoverCodeUpdateFailedItem> failed) {
        this.processed = processed;
        this.failed = failed;
    }

    public Long processed() {
        return this.processed;
    }

    public List<OrderHandoverCodeUpdateFailedItem> failed() {
        return this.failed;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderHandoverCodeUpdateResponse)) {
            return false;
        }
        OrderHandoverCodeUpdateResponse other = (OrderHandoverCodeUpdateResponse) obj;
        return java.util.Objects.equals(this.processed, other.processed)
                && java.util.Objects.equals(this.failed, other.failed);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.processed, this.failed);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderHandoverCodeUpdateResponse[")
                .append("processed=").append(this.processed)
                .append(", failed=").append(this.failed)
                .append(']').toString();
    }

    public void validate() {
        if (failed != null) {
            for (var item2 : failed) {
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

        private Long processed;
        private List<OrderHandoverCodeUpdateFailedItem> failed;

        public Builder processed(Long value) {
            this.processed = value;
            return this;
        }

        public Builder failed(List<OrderHandoverCodeUpdateFailedItem> value) {
            this.failed = value;
            return this;
        }

        public OrderHandoverCodeUpdateResponse build() {
            return new OrderHandoverCodeUpdateResponse(processed, failed);
        }
    }
}
