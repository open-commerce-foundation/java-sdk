package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboPackageRemoveResponse {

    @JsonProperty("removed_package_ids")
    private final List<String> removedPackageIds;
    @JsonProperty("packages_version")
    private final Long packagesVersion;
    @JsonProperty("errors")
    private final List<ShipmentPackageRemoveFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboPackageRemoveResponse(
            @JsonProperty("removed_package_ids") List<String> removedPackageIds,
            @JsonProperty("packages_version") Long packagesVersion,
            @JsonProperty("errors") List<ShipmentPackageRemoveFieldError> errors) {
        this.removedPackageIds = removedPackageIds;
        this.packagesVersion = packagesVersion;
        this.errors = errors;
    }

    public List<String> removedPackageIds() {
        return this.removedPackageIds;
    }

    public Long packagesVersion() {
        return this.packagesVersion;
    }

    public List<ShipmentPackageRemoveFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboPackageRemoveResponse)) {
            return false;
        }
        ShipmentFboPackageRemoveResponse other = (ShipmentFboPackageRemoveResponse) obj;
        return java.util.Objects.equals(this.removedPackageIds, other.removedPackageIds)
                && java.util.Objects.equals(this.packagesVersion, other.packagesVersion)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.removedPackageIds, this.packagesVersion, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboPackageRemoveResponse[")
                .append("removedPackageIds=").append(this.removedPackageIds)
                .append(", packagesVersion=").append(this.packagesVersion)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");

    public void validate() {
        if (removedPackageIds != null
                && new java.util.HashSet<>(removedPackageIds).size() != removedPackageIds.size()) {
            throw new IllegalArgumentException("removedPackageIds must contain unique items");
        }

        if (packagesVersion != null
                && BigDecimal.valueOf(packagesVersion.longValue()).compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("packagesVersion minimum 0");
        }

        if (errors != null) {
            for (var item2 : errors) {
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

        private List<String> removedPackageIds;
        private Long packagesVersion;
        private List<ShipmentPackageRemoveFieldError> errors;

        public Builder removedPackageIds(List<String> value) {
            this.removedPackageIds = value;
            return this;
        }

        public Builder packagesVersion(Long value) {
            this.packagesVersion = value;
            return this;
        }

        public Builder errors(List<ShipmentPackageRemoveFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentFboPackageRemoveResponse build() {
            return new ShipmentFboPackageRemoveResponse(removedPackageIds, packagesVersion, errors);
        }
    }
}
