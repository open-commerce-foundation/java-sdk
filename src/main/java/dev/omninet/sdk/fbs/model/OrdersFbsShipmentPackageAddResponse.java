package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentPackageAddResponse {

    @JsonProperty("packages")
    private final List<OrdersFbsShipmentPackageAddResultItem> packages;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentPackageAddResponse(
            @JsonProperty("packages") List<OrdersFbsShipmentPackageAddResultItem> packages) {
        this.packages = packages;
    }

    public List<OrdersFbsShipmentPackageAddResultItem> packages() {
        return this.packages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentPackageAddResponse)) {
            return false;
        }
        OrdersFbsShipmentPackageAddResponse other = (OrdersFbsShipmentPackageAddResponse) obj;
        return java.util.Objects.equals(this.packages, other.packages);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packages);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentPackageAddResponse[")
                .append("packages=").append(this.packages)
                .append(']').toString();
    }

    public void validate() {
        if (packages == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageAddResponse.packages is required");
        }
        if (packages != null) {
            for (var item2 : packages) {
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

        private List<OrdersFbsShipmentPackageAddResultItem> packages;

        public Builder packages(List<OrdersFbsShipmentPackageAddResultItem> value) {
            this.packages = value;
            return this;
        }

        public OrdersFbsShipmentPackageAddResponse build() {
            return new OrdersFbsShipmentPackageAddResponse(packages);
        }
    }
}
