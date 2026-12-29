package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboLocationCheckRequest {

    @JsonProperty("items")
    private final List<ShipmentFboItemInput> items;
    @JsonProperty("package_types")
    private final List<ShipmentFboPackageType> packageTypes;
    @JsonProperty("nested_packages")
    private final Boolean nestedPackages;
    @JsonProperty("market_location_ids")
    private final List<String> marketLocationIds;
    @JsonProperty("only_available")
    private final Boolean onlyAvailable;
    @JsonProperty("cursor")
    private final String cursor;
    @JsonProperty("limit")
    private final Integer limit;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboLocationCheckRequest(@JsonProperty("items") List<ShipmentFboItemInput> items,
            @JsonProperty("package_types") List<ShipmentFboPackageType> packageTypes,
            @JsonProperty("nested_packages") Boolean nestedPackages,
            @JsonProperty("market_location_ids") List<String> marketLocationIds,
            @JsonProperty("only_available") Boolean onlyAvailable,
            @JsonProperty("cursor") String cursor,
            @JsonProperty("limit") Integer limit) {
        this.items = items;
        this.packageTypes = packageTypes;
        this.nestedPackages = nestedPackages;
        this.marketLocationIds = marketLocationIds;
        this.onlyAvailable = onlyAvailable;
        this.cursor = cursor;
        this.limit = limit;
    }

    public List<ShipmentFboItemInput> items() {
        return this.items;
    }

    public List<ShipmentFboPackageType> packageTypes() {
        return this.packageTypes;
    }

    public Boolean nestedPackages() {
        return this.nestedPackages;
    }

    public List<String> marketLocationIds() {
        return this.marketLocationIds;
    }

    public Boolean onlyAvailable() {
        return this.onlyAvailable;
    }

    public String cursor() {
        return this.cursor;
    }

    public Integer limit() {
        return this.limit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboLocationCheckRequest)) {
            return false;
        }
        ShipmentFboLocationCheckRequest other = (ShipmentFboLocationCheckRequest) obj;
        return java.util.Objects.equals(this.items, other.items)
                && java.util.Objects.equals(this.packageTypes, other.packageTypes)
                && java.util.Objects.equals(this.nestedPackages, other.nestedPackages)
                && java.util.Objects.equals(this.marketLocationIds, other.marketLocationIds)
                && java.util.Objects.equals(this.onlyAvailable, other.onlyAvailable)
                && java.util.Objects.equals(this.cursor, other.cursor)
                && java.util.Objects.equals(this.limit, other.limit);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.items, this.packageTypes, this.nestedPackages,
                this.marketLocationIds, this.onlyAvailable, this.cursor, this.limit);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboLocationCheckRequest[")
                .append("items=").append(this.items)
                .append(", packageTypes=").append(this.packageTypes)
                .append(", nestedPackages=").append(this.nestedPackages)
                .append(", marketLocationIds=").append(this.marketLocationIds)
                .append(", onlyAvailable=").append(this.onlyAvailable)
                .append(", cursor=").append(this.cursor)
                .append(", limit=").append(this.limit)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("1");
    private static final BigDecimal BOUND_1 = new BigDecimal("300");

    public void validate() {
        if (items == null) {
            throw new IllegalArgumentException("ShipmentFboLocationCheckRequest.items is required");
        }
        if (items != null && items.size() < 1) {
            throw new IllegalArgumentException("items minItems 1");
        }
        if (items != null && items.size() > 1000) {
            throw new IllegalArgumentException("items maxItems 1000");
        }
        if (items != null) {
            for (var item2 : items) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (packageTypes != null && packageTypes.size() < 1) {
            throw new IllegalArgumentException("packageTypes minItems 1");
        }
        if (packageTypes != null && new java.util.HashSet<>(packageTypes).size() != packageTypes.size()) {
            throw new IllegalArgumentException("packageTypes must contain unique items");
        }

        if (marketLocationIds != null && marketLocationIds.size() < 1) {
            throw new IllegalArgumentException("marketLocationIds minItems 1");
        }
        if (marketLocationIds != null && marketLocationIds.size() > 100) {
            throw new IllegalArgumentException("marketLocationIds maxItems 100");
        }
        if (marketLocationIds != null
                && new java.util.HashSet<>(marketLocationIds).size() != marketLocationIds.size()) {
            throw new IllegalArgumentException("marketLocationIds must contain unique items");
        }

        if (limit == null) {
            throw new IllegalArgumentException("ShipmentFboLocationCheckRequest.limit is required");
        }
        if (limit != null && BigDecimal.valueOf(limit.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("limit minimum 1");
        }
        if (limit != null && BigDecimal.valueOf(limit.longValue()).compareTo(BOUND_1) > 0) {
            throw new IllegalArgumentException("limit maximum 300");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<ShipmentFboItemInput> items;
        private List<ShipmentFboPackageType> packageTypes;
        private Boolean nestedPackages;
        private List<String> marketLocationIds;
        private Boolean onlyAvailable;
        private String cursor;
        private Integer limit;

        public Builder items(List<ShipmentFboItemInput> value) {
            this.items = value;
            return this;
        }

        public Builder packageTypes(List<ShipmentFboPackageType> value) {
            this.packageTypes = value;
            return this;
        }

        public Builder nestedPackages(Boolean value) {
            this.nestedPackages = value;
            return this;
        }

        public Builder marketLocationIds(List<String> value) {
            this.marketLocationIds = value;
            return this;
        }

        public Builder onlyAvailable(Boolean value) {
            this.onlyAvailable = value;
            return this;
        }

        public Builder cursor(String value) {
            this.cursor = value;
            return this;
        }

        public Builder limit(Integer value) {
            this.limit = value;
            return this;
        }

        public ShipmentFboLocationCheckRequest build() {
            return new ShipmentFboLocationCheckRequest(items, packageTypes, nestedPackages, marketLocationIds,
                    onlyAvailable, cursor, limit);
        }
    }
}
