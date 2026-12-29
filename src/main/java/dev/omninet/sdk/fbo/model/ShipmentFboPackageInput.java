package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ShipmentFboPackageInput {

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
    private final List<ShipmentFboPackageItemInput> items;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ShipmentFboPackageInput(@JsonProperty("package_id") String packageId,
            @JsonProperty("type") ShipmentFboPackageType type,
            @JsonProperty("external_code") String externalCode,
            @JsonProperty("parent_package_id") String parentPackageId,
            @JsonProperty("parent_external_code") String parentExternalCode,
            @JsonProperty("items") List<ShipmentFboPackageItemInput> items) {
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

    public List<ShipmentFboPackageItemInput> items() {
        return this.items;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShipmentFboPackageInput)) {
            return false;
        }
        ShipmentFboPackageInput other = (ShipmentFboPackageInput) obj;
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
        return new StringBuilder("ShipmentFboPackageInput[")
                .append("packageId=").append(this.packageId)
                .append(", type=").append(this.type)
                .append(", externalCode=").append(this.externalCode)
                .append(", parentPackageId=").append(this.parentPackageId)
                .append(", parentExternalCode=").append(this.parentExternalCode)
                .append(", items=").append(this.items)
                .append(']').toString();
    }

    public void validate() {
        if (type == null) {
            throw new IllegalArgumentException("ShipmentFboPackageInput.type is required");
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
        private List<ShipmentFboPackageItemInput> items;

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

        public Builder items(List<ShipmentFboPackageItemInput> value) {
            this.items = value;
            return this;
        }

        public ShipmentFboPackageInput build() {
            return new ShipmentFboPackageInput(packageId, type, externalCode, parentPackageId,
                    parentExternalCode, items);
        }
    }
}
