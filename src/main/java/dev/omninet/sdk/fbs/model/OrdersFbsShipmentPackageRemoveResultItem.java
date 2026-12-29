package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentPackageRemoveResultItem {

    @JsonProperty("package_id")
    private final String packageId;
    @JsonProperty("status")
    private final OrdersFbsShipmentPackageRemoveResultStatus status;
    @JsonProperty("error")
    private final OrdersFbsShipmentPackageChangeError error;
    @JsonProperty("errors")
    private final List<FieldValidationError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentPackageRemoveResultItem(@JsonProperty("package_id") String packageId,
            @JsonProperty("status") OrdersFbsShipmentPackageRemoveResultStatus status,
            @JsonProperty("error") OrdersFbsShipmentPackageChangeError error,
            @JsonProperty("errors") List<FieldValidationError> errors) {
        this.packageId = packageId;
        this.status = status;
        this.error = error;
        this.errors = errors;
    }

    public String packageId() {
        return this.packageId;
    }

    public OrdersFbsShipmentPackageRemoveResultStatus status() {
        return this.status;
    }

    public OrdersFbsShipmentPackageChangeError error() {
        return this.error;
    }

    public List<FieldValidationError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentPackageRemoveResultItem)) {
            return false;
        }
        OrdersFbsShipmentPackageRemoveResultItem other = (OrdersFbsShipmentPackageRemoveResultItem) obj;
        return java.util.Objects.equals(this.packageId, other.packageId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.error, other.error)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageId, this.status, this.error, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentPackageRemoveResultItem[")
                .append("packageId=").append(this.packageId)
                .append(", status=").append(this.status)
                .append(", error=").append(this.error)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (packageId == null) {
            throw new IllegalArgumentException(
                    "OrdersFbsShipmentPackageRemoveResultItem.packageId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageRemoveResultItem.status is required");
        }

        if (error == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageRemoveResultItem.error is required");
        }
        if (error != null) {
            error.validate();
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

        private String packageId;
        private OrdersFbsShipmentPackageRemoveResultStatus status;
        private OrdersFbsShipmentPackageChangeError error;
        private List<FieldValidationError> errors;

        public Builder packageId(String value) {
            this.packageId = value;
            return this;
        }

        public Builder status(OrdersFbsShipmentPackageRemoveResultStatus value) {
            this.status = value;
            return this;
        }

        public Builder error(OrdersFbsShipmentPackageChangeError value) {
            this.error = value;
            return this;
        }

        public Builder errors(List<FieldValidationError> value) {
            this.errors = value;
            return this;
        }

        public OrdersFbsShipmentPackageRemoveResultItem build() {
            return new OrdersFbsShipmentPackageRemoveResultItem(packageId, status, error, errors);
        }
    }
}
