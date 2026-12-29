package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsPackageCreateResponse {

    @JsonProperty("packages")
    private final List<OrdersFbsPackageCreateSuccess> packages;
    @JsonProperty("failed")
    private final List<OrdersFbsPackageCreateFailure> failed;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsPackageCreateResponse(
            @JsonProperty("packages") List<OrdersFbsPackageCreateSuccess> packages,
            @JsonProperty("failed") List<OrdersFbsPackageCreateFailure> failed) {
        this.packages = packages;
        this.failed = failed;
    }

    public List<OrdersFbsPackageCreateSuccess> packages() {
        return this.packages;
    }

    public List<OrdersFbsPackageCreateFailure> failed() {
        return this.failed;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsPackageCreateResponse)) {
            return false;
        }
        OrdersFbsPackageCreateResponse other = (OrdersFbsPackageCreateResponse) obj;
        return java.util.Objects.equals(this.packages, other.packages)
                && java.util.Objects.equals(this.failed, other.failed);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packages, this.failed);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsPackageCreateResponse[")
                .append("packages=").append(this.packages)
                .append(", failed=").append(this.failed)
                .append(']').toString();
    }

    public void validate() {
        if (packages == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateResponse.packages is required");
        }
        if (packages != null) {
            for (var item2 : packages) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (failed == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateResponse.failed is required");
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

        private List<OrdersFbsPackageCreateSuccess> packages;
        private List<OrdersFbsPackageCreateFailure> failed;

        public Builder packages(List<OrdersFbsPackageCreateSuccess> value) {
            this.packages = value;
            return this;
        }

        public Builder failed(List<OrdersFbsPackageCreateFailure> value) {
            this.failed = value;
            return this;
        }

        public OrdersFbsPackageCreateResponse build() {
            return new OrdersFbsPackageCreateResponse(packages, failed);
        }
    }
}
