package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsCourierHandoverCodeGetResponse {

    @JsonProperty("result")
    private final List<OrdersFbsCourierHandoverCodeResultItem> result;
    @JsonProperty("failed")
    private final List<OrdersFbsCourierHandoverCodeFailedItem> failed;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsCourierHandoverCodeGetResponse(
            @JsonProperty("result") List<OrdersFbsCourierHandoverCodeResultItem> result,
            @JsonProperty("failed") List<OrdersFbsCourierHandoverCodeFailedItem> failed) {
        this.result = result;
        this.failed = failed;
    }

    public List<OrdersFbsCourierHandoverCodeResultItem> result() {
        return this.result;
    }

    public List<OrdersFbsCourierHandoverCodeFailedItem> failed() {
        return this.failed;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsCourierHandoverCodeGetResponse)) {
            return false;
        }
        OrdersFbsCourierHandoverCodeGetResponse other = (OrdersFbsCourierHandoverCodeGetResponse) obj;
        return java.util.Objects.equals(this.result, other.result)
                && java.util.Objects.equals(this.failed, other.failed);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.result, this.failed);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsCourierHandoverCodeGetResponse[")
                .append("result=").append(this.result)
                .append(", failed=").append(this.failed)
                .append(']').toString();
    }

    public void validate() {
        if (result == null) {
            throw new IllegalArgumentException("OrdersFbsCourierHandoverCodeGetResponse.result is required");
        }
        if (result != null) {
            for (var item2 : result) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (failed == null) {
            throw new IllegalArgumentException("OrdersFbsCourierHandoverCodeGetResponse.failed is required");
        }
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

        private List<OrdersFbsCourierHandoverCodeResultItem> result;
        private List<OrdersFbsCourierHandoverCodeFailedItem> failed;

        public Builder result(List<OrdersFbsCourierHandoverCodeResultItem> value) {
            this.result = value;
            return this;
        }

        public Builder failed(List<OrdersFbsCourierHandoverCodeFailedItem> value) {
            this.failed = value;
            return this;
        }

        public OrdersFbsCourierHandoverCodeGetResponse build() {
            return new OrdersFbsCourierHandoverCodeGetResponse(result, failed);
        }
    }
}
