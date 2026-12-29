package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketFboFilter {

    @JsonProperty("is_active")
    private final Boolean isActive;
    @JsonProperty("package_types")
    private final List<ShipmentFboPackageType> packageTypes;
    @JsonProperty("accepts_marked_goods")
    private final Boolean acceptsMarkedGoods;
    @JsonProperty("accepts_crossdock")
    private final Boolean acceptsCrossdock;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketFboFilter(@JsonProperty("is_active") Boolean isActive,
            @JsonProperty("package_types") List<ShipmentFboPackageType> packageTypes,
            @JsonProperty("accepts_marked_goods") Boolean acceptsMarkedGoods,
            @JsonProperty("accepts_crossdock") Boolean acceptsCrossdock) {
        this.isActive = isActive;
        this.packageTypes = packageTypes;
        this.acceptsMarkedGoods = acceptsMarkedGoods;
        this.acceptsCrossdock = acceptsCrossdock;
    }

    public Boolean isActive() {
        return this.isActive;
    }

    public List<ShipmentFboPackageType> packageTypes() {
        return this.packageTypes;
    }

    public Boolean acceptsMarkedGoods() {
        return this.acceptsMarkedGoods;
    }

    public Boolean acceptsCrossdock() {
        return this.acceptsCrossdock;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMarketFboFilter)) {
            return false;
        }
        LocationMarketFboFilter other = (LocationMarketFboFilter) obj;
        return java.util.Objects.equals(this.isActive, other.isActive)
                && java.util.Objects.equals(this.packageTypes, other.packageTypes)
                && java.util.Objects.equals(this.acceptsMarkedGoods, other.acceptsMarkedGoods)
                && java.util.Objects.equals(this.acceptsCrossdock, other.acceptsCrossdock);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.isActive, this.packageTypes, this.acceptsMarkedGoods,
                this.acceptsCrossdock);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketFboFilter[")
                .append("isActive=").append(this.isActive)
                .append(", packageTypes=").append(this.packageTypes)
                .append(", acceptsMarkedGoods=").append(this.acceptsMarkedGoods)
                .append(", acceptsCrossdock=").append(this.acceptsCrossdock)
                .append(']').toString();
    }

    public void validate() {
        if (packageTypes != null && new java.util.HashSet<>(packageTypes).size() != packageTypes.size()) {
            throw new IllegalArgumentException("packageTypes must contain unique items");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean isActive;
        private List<ShipmentFboPackageType> packageTypes;
        private Boolean acceptsMarkedGoods;
        private Boolean acceptsCrossdock;

        public Builder isActive(Boolean value) {
            this.isActive = value;
            return this;
        }

        public Builder packageTypes(List<ShipmentFboPackageType> value) {
            this.packageTypes = value;
            return this;
        }

        public Builder acceptsMarkedGoods(Boolean value) {
            this.acceptsMarkedGoods = value;
            return this;
        }

        public Builder acceptsCrossdock(Boolean value) {
            this.acceptsCrossdock = value;
            return this;
        }

        public LocationMarketFboFilter build() {
            return new LocationMarketFboFilter(isActive, packageTypes, acceptsMarkedGoods, acceptsCrossdock);
        }
    }
}
