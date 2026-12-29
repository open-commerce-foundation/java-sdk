package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentPackageLabelItem {

    @JsonProperty("package_id")
    private final String packageId;
    @JsonProperty("label")
    private final OrdersFbsShipmentLabelDocument label;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentPackageLabelItem(@JsonProperty("package_id") String packageId,
            @JsonProperty("label") OrdersFbsShipmentLabelDocument label) {
        this.packageId = packageId;
        this.label = label;
    }

    public String packageId() {
        return this.packageId;
    }

    public OrdersFbsShipmentLabelDocument label() {
        return this.label;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentPackageLabelItem)) {
            return false;
        }
        OrdersFbsShipmentPackageLabelItem other = (OrdersFbsShipmentPackageLabelItem) obj;
        return java.util.Objects.equals(this.packageId, other.packageId)
                && java.util.Objects.equals(this.label, other.label);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageId, this.label);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentPackageLabelItem[")
                .append("packageId=").append(this.packageId)
                .append(", label=").append(this.label)
                .append(']').toString();
    }

    public void validate() {
        if (packageId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageLabelItem.packageId is required");
        }

        if (label == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageLabelItem.label is required");
        }
        if (label != null) {
            label.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String packageId;
        private OrdersFbsShipmentLabelDocument label;

        public Builder packageId(String value) {
            this.packageId = value;
            return this;
        }

        public Builder label(OrdersFbsShipmentLabelDocument value) {
            this.label = value;
            return this;
        }

        public OrdersFbsShipmentPackageLabelItem build() {
            return new OrdersFbsShipmentPackageLabelItem(packageId, label);
        }
    }
}
