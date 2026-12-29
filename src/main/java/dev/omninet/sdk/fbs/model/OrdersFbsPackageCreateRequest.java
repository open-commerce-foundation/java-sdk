package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsPackageCreateRequest {

    @JsonProperty("idempotency_key")
    private final String idempotencyKey;
    @JsonProperty("packages")
    private final List<OrdersFbsPackageCreateItem> packages;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsPackageCreateRequest(@JsonProperty("idempotency_key") String idempotencyKey,
            @JsonProperty("packages") List<OrdersFbsPackageCreateItem> packages) {
        this.idempotencyKey = idempotencyKey;
        this.packages = packages;
    }

    public String idempotencyKey() {
        return this.idempotencyKey;
    }

    public List<OrdersFbsPackageCreateItem> packages() {
        return this.packages;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsPackageCreateRequest)) {
            return false;
        }
        OrdersFbsPackageCreateRequest other = (OrdersFbsPackageCreateRequest) obj;
        return java.util.Objects.equals(this.idempotencyKey, other.idempotencyKey)
                && java.util.Objects.equals(this.packages, other.packages);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.idempotencyKey, this.packages);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsPackageCreateRequest[")
                .append("idempotencyKey=").append(this.idempotencyKey)
                .append(", packages=").append(this.packages)
                .append(']').toString();
    }

    public void validate() {
        if (idempotencyKey == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateRequest.idempotencyKey is required");
        }

        if (packages == null) {
            throw new IllegalArgumentException("OrdersFbsPackageCreateRequest.packages is required");
        }
        if (packages != null && packages.size() < 1) {
            throw new IllegalArgumentException("packages minItems 1");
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

        private String idempotencyKey;
        private List<OrdersFbsPackageCreateItem> packages;

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public Builder packages(List<OrdersFbsPackageCreateItem> value) {
            this.packages = value;
            return this;
        }

        public OrdersFbsPackageCreateRequest build() {
            return new OrdersFbsPackageCreateRequest(idempotencyKey, packages);
        }
    }
}
