package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentPackageLabelsGetResponse {

    @JsonProperty("labels")
    private final List<OrdersFbsShipmentPackageLabelItem> labels;
    @JsonProperty("failed")
    private final OrdersFbsShipmentPackageLabelsGetFailed failed;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentPackageLabelsGetResponse(
            @JsonProperty("labels") List<OrdersFbsShipmentPackageLabelItem> labels,
            @JsonProperty("failed") OrdersFbsShipmentPackageLabelsGetFailed failed) {
        this.labels = labels;
        this.failed = failed;
    }

    public List<OrdersFbsShipmentPackageLabelItem> labels() {
        return this.labels;
    }

    public OrdersFbsShipmentPackageLabelsGetFailed failed() {
        return this.failed;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentPackageLabelsGetResponse)) {
            return false;
        }
        OrdersFbsShipmentPackageLabelsGetResponse other = (OrdersFbsShipmentPackageLabelsGetResponse) obj;
        return java.util.Objects.equals(this.labels, other.labels)
                && java.util.Objects.equals(this.failed, other.failed);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.labels, this.failed);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentPackageLabelsGetResponse[")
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
            failed.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<OrdersFbsShipmentPackageLabelItem> labels;
        private OrdersFbsShipmentPackageLabelsGetFailed failed;

        public Builder labels(List<OrdersFbsShipmentPackageLabelItem> value) {
            this.labels = value;
            return this;
        }

        public Builder failed(OrdersFbsShipmentPackageLabelsGetFailed value) {
            this.failed = value;
            return this;
        }

        public OrdersFbsShipmentPackageLabelsGetResponse build() {
            return new OrdersFbsShipmentPackageLabelsGetResponse(labels, failed);
        }
    }
}
