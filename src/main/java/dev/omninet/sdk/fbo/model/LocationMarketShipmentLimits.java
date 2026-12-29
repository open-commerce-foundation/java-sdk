package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationMarketShipmentLimits {

    @JsonProperty("accepted_packages")
    private final List<LocationMarketAcceptedPackage> acceptedPackages;
    @JsonProperty("supports_nested_packages")
    private final Boolean supportsNestedPackages;
    @JsonProperty("accepts_marked_goods")
    private final Boolean acceptsMarkedGoods;
    @JsonProperty("accepts_crossdock")
    private final Boolean acceptsCrossdock;
    @JsonProperty("requires_pass")
    private final Boolean requiresPass;
    @JsonProperty("comment")
    private final String comment;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationMarketShipmentLimits(
            @JsonProperty("accepted_packages") List<LocationMarketAcceptedPackage> acceptedPackages,
            @JsonProperty("supports_nested_packages") Boolean supportsNestedPackages,
            @JsonProperty("accepts_marked_goods") Boolean acceptsMarkedGoods,
            @JsonProperty("accepts_crossdock") Boolean acceptsCrossdock,
            @JsonProperty("requires_pass") Boolean requiresPass,
            @JsonProperty("comment") String comment) {
        this.acceptedPackages = acceptedPackages;
        this.supportsNestedPackages = supportsNestedPackages;
        this.acceptsMarkedGoods = acceptsMarkedGoods;
        this.acceptsCrossdock = acceptsCrossdock;
        this.requiresPass = requiresPass;
        this.comment = comment;
    }

    public List<LocationMarketAcceptedPackage> acceptedPackages() {
        return this.acceptedPackages;
    }

    public Boolean supportsNestedPackages() {
        return this.supportsNestedPackages;
    }

    public Boolean acceptsMarkedGoods() {
        return this.acceptsMarkedGoods;
    }

    public Boolean acceptsCrossdock() {
        return this.acceptsCrossdock;
    }

    public Boolean requiresPass() {
        return this.requiresPass;
    }

    public String comment() {
        return this.comment;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationMarketShipmentLimits)) {
            return false;
        }
        LocationMarketShipmentLimits other = (LocationMarketShipmentLimits) obj;
        return java.util.Objects.equals(this.acceptedPackages, other.acceptedPackages)
                && java.util.Objects.equals(this.supportsNestedPackages, other.supportsNestedPackages)
                && java.util.Objects.equals(this.acceptsMarkedGoods, other.acceptsMarkedGoods)
                && java.util.Objects.equals(this.acceptsCrossdock, other.acceptsCrossdock)
                && java.util.Objects.equals(this.requiresPass, other.requiresPass)
                && java.util.Objects.equals(this.comment, other.comment);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.acceptedPackages, this.supportsNestedPackages,
                this.acceptsMarkedGoods, this.acceptsCrossdock, this.requiresPass, this.comment);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationMarketShipmentLimits[")
                .append("acceptedPackages=").append(this.acceptedPackages)
                .append(", supportsNestedPackages=").append(this.supportsNestedPackages)
                .append(", acceptsMarkedGoods=").append(this.acceptsMarkedGoods)
                .append(", acceptsCrossdock=").append(this.acceptsCrossdock)
                .append(", requiresPass=").append(this.requiresPass)
                .append(", comment=").append(this.comment)
                .append(']').toString();
    }

    public void validate() {
        if (acceptedPackages == null) {
            throw new IllegalArgumentException("LocationMarketShipmentLimits.acceptedPackages is required");
        }
        if (acceptedPackages != null) {
            for (var item2 : acceptedPackages) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (supportsNestedPackages == null) {
            throw new IllegalArgumentException(
                    "LocationMarketShipmentLimits.supportsNestedPackages is required");
        }

        if (acceptsMarkedGoods == null) {
            throw new IllegalArgumentException("LocationMarketShipmentLimits.acceptsMarkedGoods is required");
        }

        if (acceptsCrossdock == null) {
            throw new IllegalArgumentException("LocationMarketShipmentLimits.acceptsCrossdock is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private List<LocationMarketAcceptedPackage> acceptedPackages;
        private Boolean supportsNestedPackages;
        private Boolean acceptsMarkedGoods;
        private Boolean acceptsCrossdock;
        private Boolean requiresPass;
        private String comment;

        public Builder acceptedPackages(List<LocationMarketAcceptedPackage> value) {
            this.acceptedPackages = value;
            return this;
        }

        public Builder supportsNestedPackages(Boolean value) {
            this.supportsNestedPackages = value;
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

        public Builder requiresPass(Boolean value) {
            this.requiresPass = value;
            return this;
        }

        public Builder comment(String value) {
            this.comment = value;
            return this;
        }

        public LocationMarketShipmentLimits build() {
            return new LocationMarketShipmentLimits(acceptedPackages, supportsNestedPackages,
                    acceptsMarkedGoods, acceptsCrossdock, requiresPass, comment);
        }
    }
}
