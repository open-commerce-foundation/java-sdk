package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsPackageGetRequest {

    @JsonProperty("package_id")
    private final String packageId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsPackageGetRequest(@JsonProperty("package_id") String packageId) {
        this.packageId = packageId;
    }

    public String packageId() {
        return this.packageId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsPackageGetRequest)) {
            return false;
        }
        OrdersFbsPackageGetRequest other = (OrdersFbsPackageGetRequest) obj;
        return java.util.Objects.equals(this.packageId, other.packageId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageId);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsPackageGetRequest[")
                .append("packageId=").append(this.packageId)
                .append(']').toString();
    }

    public void validate() {
        if (packageId == null) {
            throw new IllegalArgumentException("OrdersFbsPackageGetRequest.packageId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String packageId;

        public Builder packageId(String value) {
            this.packageId = value;
            return this;
        }

        public OrdersFbsPackageGetRequest build() {
            return new OrdersFbsPackageGetRequest(packageId);
        }
    }
}
