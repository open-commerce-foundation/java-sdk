package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentPackageRemoveResponse {

    @JsonProperty("packages")
    private final List<OrdersFbsShipmentPackageRemoveResultItem> packages;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentPackageRemoveResponse(
            @JsonProperty("packages") List<OrdersFbsShipmentPackageRemoveResultItem> packages) {
        this.packages = packages;
    }

    public List<OrdersFbsShipmentPackageRemoveResultItem> packages() {
        return this.packages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentPackageRemoveResponse)) {
            return false;
        }
        OrdersFbsShipmentPackageRemoveResponse other = (OrdersFbsShipmentPackageRemoveResponse) obj;
        return java.util.Objects.equals(this.packages, other.packages);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packages);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentPackageRemoveResponse[")
                .append("packages=").append(this.packages)
                .append(']').toString();
    }

    public void validate() {
        if (packages == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentPackageRemoveResponse.packages is required");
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

        private List<OrdersFbsShipmentPackageRemoveResultItem> packages;

        public Builder packages(List<OrdersFbsShipmentPackageRemoveResultItem> value) {
            this.packages = value;
            return this;
        }

        public OrdersFbsShipmentPackageRemoveResponse build() {
            return new OrdersFbsShipmentPackageRemoveResponse(packages);
        }
    }
}
