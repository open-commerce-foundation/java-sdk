package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderLabelsGetResponse {

    @JsonProperty("labels")
    private final List<OrdersFbsLabelItem> labels;
    @JsonProperty("failed")
    private final List<OrdersFbsOrderLabelsGetFailedItem> failed;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderLabelsGetResponse(@JsonProperty("labels") List<OrdersFbsLabelItem> labels,
            @JsonProperty("failed") List<OrdersFbsOrderLabelsGetFailedItem> failed) {
        this.labels = labels;
        this.failed = failed;
    }

    public List<OrdersFbsLabelItem> labels() {
        return this.labels;
    }

    public List<OrdersFbsOrderLabelsGetFailedItem> failed() {
        return this.failed;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderLabelsGetResponse)) {
            return false;
        }
        OrdersFbsOrderLabelsGetResponse other = (OrdersFbsOrderLabelsGetResponse) obj;
        return java.util.Objects.equals(this.labels, other.labels)
                && java.util.Objects.equals(this.failed, other.failed);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.labels, this.failed);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderLabelsGetResponse[")
                .append("labels=").append(this.labels)
                .append(", failed=").append(this.failed)
                .append(']').toString();
    }

    public void validate() {
        if (labels != null) {
            for (var item2 : labels) {
                if (item2 != null) {
                    item2.validate();
                }
            }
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

        private List<OrdersFbsLabelItem> labels;
        private List<OrdersFbsOrderLabelsGetFailedItem> failed;

        public Builder labels(List<OrdersFbsLabelItem> value) {
            this.labels = value;
            return this;
        }

        public Builder failed(List<OrdersFbsOrderLabelsGetFailedItem> value) {
            this.failed = value;
            return this;
        }

        public OrdersFbsOrderLabelsGetResponse build() {
            return new OrdersFbsOrderLabelsGetResponse(labels, failed);
        }
    }
}
