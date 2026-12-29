package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentPackageAddResultItem {

    @JsonProperty("package_id")
    private final String packageId;
    @JsonProperty("package_number")
    private final Integer packageNumber;
    @JsonProperty("status")
    private final OrdersFbsShipmentPackageAddResultStatus status;
    @JsonProperty("error")
    private final OrdersFbsShipmentPackageChangeError error;
    @JsonProperty("errors")
    private final List<FieldValidationError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentPackageAddResultItem(@JsonProperty("package_id") String packageId,
            @JsonProperty("package_number") Integer packageNumber,
            @JsonProperty("status") OrdersFbsShipmentPackageAddResultStatus status,
            @JsonProperty("error") OrdersFbsShipmentPackageChangeError error,
            @JsonProperty("errors") List<FieldValidationError> errors) {
        this.packageId = packageId;
        this.packageNumber = packageNumber;
        this.status = status;
        this.error = error;
        this.errors = errors;
    }

    public String packageId() {
        return this.packageId;
    }

    public Integer packageNumber() {
        return this.packageNumber;
    }

    public OrdersFbsShipmentPackageAddResultStatus status() {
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
        if (!(obj instanceof OrdersFbsShipmentPackageAddResultItem)) {
            return false;
        }
        OrdersFbsShipmentPackageAddResultItem other = (OrdersFbsShipmentPackageAddResultItem) obj;
        return java.util.Objects.equals(this.packageId, other.packageId)
                && java.util.Objects.equals(this.packageNumber, other.packageNumber)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.error, other.error)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageId, this.packageNumber, this.status, this.error,
                this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentPackageAddResultItem[")
                .append("packageId=").append(this.packageId)
                .append(", packageNumber=").append(this.packageNumber)
                .append(", status=").append(this.status)
                .append(", error=").append(this.error)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (packageId == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageAddResultItem.packageId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageAddResultItem.status is required");
        }

        if (error == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageAddResultItem.error is required");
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
        private Integer packageNumber;
        private OrdersFbsShipmentPackageAddResultStatus status;
        private OrdersFbsShipmentPackageChangeError error;
        private List<FieldValidationError> errors;

        public Builder packageId(String value) {
            this.packageId = value;
            return this;
        }

        public Builder packageNumber(Integer value) {
            this.packageNumber = value;
            return this;
        }

        public Builder status(OrdersFbsShipmentPackageAddResultStatus value) {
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

        public OrdersFbsShipmentPackageAddResultItem build() {
            return new OrdersFbsShipmentPackageAddResultItem(packageId, packageNumber, status, error, errors);
        }
    }
}
