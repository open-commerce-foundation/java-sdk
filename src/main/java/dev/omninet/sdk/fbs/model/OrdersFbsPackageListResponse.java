package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsPackageListResponse {

    @JsonProperty("packages")
    private final List<OrdersFbsPackageSummary> packages;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsPackageListResponse(@JsonProperty("packages") List<OrdersFbsPackageSummary> packages,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.packages = packages;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<OrdersFbsPackageSummary> packages() {
        return this.packages;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Long total() {
        return this.total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsPackageListResponse)) {
            return false;
        }
        OrdersFbsPackageListResponse other = (OrdersFbsPackageListResponse) obj;
        return java.util.Objects.equals(this.packages, other.packages)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packages, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsPackageListResponse[")
                .append("packages=").append(this.packages)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (packages == null) {
            throw new IllegalArgumentException("OrdersFbsPackageListResponse.packages is required");
        }
        if (packages != null) {
            for (var item2 : packages) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (nextCursor == null) {
            throw new IllegalArgumentException("OrdersFbsPackageListResponse.nextCursor is required");
        }

        if (total == null) {
            throw new IllegalArgumentException("OrdersFbsPackageListResponse.total is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<OrdersFbsPackageSummary> packages;
        private String nextCursor;
        private Long total;

        public Builder packages(List<OrdersFbsPackageSummary> value) {
            this.packages = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder total(Long value) {
            this.total = value;
            return this;
        }

        public OrdersFbsPackageListResponse build() {
            return new OrdersFbsPackageListResponse(packages, nextCursor, total);
        }
    }
}
