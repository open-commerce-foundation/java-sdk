package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboPackageUpdateResponse {

    @JsonProperty("packages")
    private final List<ShipmentFboPackage> packages;
    @JsonProperty("packages_version")
    private final Long packagesVersion;
    @JsonProperty("errors")
    private final List<ShipmentPackageUpdateFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboPackageUpdateResponse(@JsonProperty("packages") List<ShipmentFboPackage> packages,
            @JsonProperty("packages_version") Long packagesVersion,
            @JsonProperty("errors") List<ShipmentPackageUpdateFieldError> errors) {
        this.packages = packages;
        this.packagesVersion = packagesVersion;
        this.errors = errors;
    }

    public List<ShipmentFboPackage> packages() {
        return this.packages;
    }

    public Long packagesVersion() {
        return this.packagesVersion;
    }

    public List<ShipmentPackageUpdateFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboPackageUpdateResponse)) {
            return false;
        }
        ShipmentFboPackageUpdateResponse other = (ShipmentFboPackageUpdateResponse) obj;
        return java.util.Objects.equals(this.packages, other.packages)
                && java.util.Objects.equals(this.packagesVersion, other.packagesVersion)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packages, this.packagesVersion, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboPackageUpdateResponse[")
                .append("packages=").append(this.packages)
                .append(", packagesVersion=").append(this.packagesVersion)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");

    public void validate() {
        if (packages != null) {
            for (var item2 : packages) {
                if (item2 != null) {
                    item2.validate();
                }
            }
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

        private List<ShipmentFboPackage> packages;
        private Long packagesVersion;
        private List<ShipmentPackageUpdateFieldError> errors;

        public Builder packages(List<ShipmentFboPackage> value) {
            this.packages = value;
            return this;
        }

        public Builder packagesVersion(Long value) {
            this.packagesVersion = value;
            return this;
        }

        public Builder errors(List<ShipmentPackageUpdateFieldError> value) {
            this.errors = value;
            return this;
        }

        public ShipmentFboPackageUpdateResponse build() {
            return new ShipmentFboPackageUpdateResponse(packages, packagesVersion, errors);
        }
    }
}
