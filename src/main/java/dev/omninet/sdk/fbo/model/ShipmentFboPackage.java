package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboPackage {

    @JsonProperty("package_id")
    private final String packageId;
    @JsonProperty("type")
    private final ShipmentFboPackageType type;
    @JsonProperty("external_code")
    private final String externalCode;
    @JsonProperty("parent_package_id")
    private final String parentPackageId;
    @JsonProperty("parent_external_code")
    private final String parentExternalCode;
    @JsonProperty("items")
    private final List<ShipmentFboPackageItem> items;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboPackage(@JsonProperty("package_id") String packageId,
            @JsonProperty("type") ShipmentFboPackageType type,
            @JsonProperty("external_code") String externalCode,
            @JsonProperty("parent_package_id") String parentPackageId,
            @JsonProperty("parent_external_code") String parentExternalCode,
            @JsonProperty("items") List<ShipmentFboPackageItem> items) {
        this.packageId = packageId;
        this.type = type;
        this.externalCode = externalCode;
        this.parentPackageId = parentPackageId;
        this.parentExternalCode = parentExternalCode;
        this.items = items;
    }

    public String packageId() {
        return this.packageId;
    }

    public ShipmentFboPackageType type() {
        return this.type;
    }

    public String externalCode() {
        return this.externalCode;
    }

    public String parentPackageId() {
        return this.parentPackageId;
    }

    public String parentExternalCode() {
        return this.parentExternalCode;
    }

    public List<ShipmentFboPackageItem> items() {
        return this.items;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboPackage)) {
            return false;
        }
        ShipmentFboPackage other = (ShipmentFboPackage) obj;
        return java.util.Objects.equals(this.packageId, other.packageId)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.externalCode, other.externalCode)
                && java.util.Objects.equals(this.parentPackageId, other.parentPackageId)
                && java.util.Objects.equals(this.parentExternalCode, other.parentExternalCode)
                && java.util.Objects.equals(this.items, other.items);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageId, this.type, this.externalCode, this.parentPackageId,
                this.parentExternalCode, this.items);
    }

    @Override
    public String toString() {
        return new StringBuilder("ShipmentFboPackage[")
                .append("packageId=").append(this.packageId)
                .append(", type=").append(this.type)
                .append(", externalCode=").append(this.externalCode)
                .append(", parentPackageId=").append(this.parentPackageId)
                .append(", parentExternalCode=").append(this.parentExternalCode)
                .append(", items=").append(this.items)
                .append(']').toString();
    }

    public void validate() {
        if (packageId == null) {
            throw new IllegalArgumentException("ShipmentFboPackage.packageId is required");
        }

        if (type == null) {
            throw new IllegalArgumentException("ShipmentFboPackage.type is required");
        }

        if (items == null) {
            throw new IllegalArgumentException("ShipmentFboPackage.items is required");
        }
        if (items != null) {
            for (var item2 : items) {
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

        private String packageId;
        private ShipmentFboPackageType type;
        private String externalCode;
        private String parentPackageId;
        private String parentExternalCode;
        private List<ShipmentFboPackageItem> items;

        public Builder packageId(String value) {
            this.packageId = value;
            return this;
        }

        public Builder type(ShipmentFboPackageType value) {
            this.type = value;
            return this;
        }

        public Builder externalCode(String value) {
            this.externalCode = value;
            return this;
        }

        public Builder parentPackageId(String value) {
            this.parentPackageId = value;
            return this;
        }

        public Builder parentExternalCode(String value) {
            this.parentExternalCode = value;
            return this;
        }

        public Builder items(List<ShipmentFboPackageItem> value) {
            this.items = value;
            return this;
        }

        public ShipmentFboPackage build() {
            return new ShipmentFboPackage(packageId, type, externalCode, parentPackageId, parentExternalCode,
                    items);
        }
    }
}
