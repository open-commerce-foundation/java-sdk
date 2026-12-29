package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsShipmentUpdateResponse {

    @JsonProperty("packages")
    private final List<OrdersFbsShipmentUpdateResponsePackageItem> packages;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentUpdateResponse(
            @JsonProperty("packages") List<OrdersFbsShipmentUpdateResponsePackageItem> packages) {
        this.packages = packages;
    }

    public List<OrdersFbsShipmentUpdateResponsePackageItem> packages() {
        return this.packages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentUpdateResponse)) {
            return false;
        }
        OrdersFbsShipmentUpdateResponse other = (OrdersFbsShipmentUpdateResponse) obj;
        return java.util.Objects.equals(this.packages, other.packages);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packages);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentUpdateResponse[")
                .append("packages=").append(this.packages)
                .append(']').toString();
    }

    public void validate() {
        if (packages == null) {
            throw new IllegalArgumentException("OrdersFbsShipmentUpdateResponse.packages is required");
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

        private List<OrdersFbsShipmentUpdateResponsePackageItem> packages;

        public Builder packages(List<OrdersFbsShipmentUpdateResponsePackageItem> value) {
            this.packages = value;
            return this;
        }

        public OrdersFbsShipmentUpdateResponse build() {
            return new OrdersFbsShipmentUpdateResponse(packages);
        }
    }
}
