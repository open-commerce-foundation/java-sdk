package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesCapabilities {

    @JsonProperty("custom_attributes")
    private final Boolean customAttributes;
    @JsonProperty("showcase_attributes")
    private final Boolean showcaseAttributes;
    @JsonProperty("revoke")
    private final Boolean revoke;
    @JsonProperty("disable_attribute_supported")
    private final Boolean disableAttributeSupported;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesCapabilities(@JsonProperty("custom_attributes") Boolean customAttributes,
            @JsonProperty("showcase_attributes") Boolean showcaseAttributes,
            @JsonProperty("revoke") Boolean revoke,
            @JsonProperty("disable_attribute_supported") Boolean disableAttributeSupported) {
        this.customAttributes = customAttributes;
        this.showcaseAttributes = showcaseAttributes;
        this.revoke = revoke;
        this.disableAttributeSupported = disableAttributeSupported;
    }

    public Boolean customAttributes() {
        return this.customAttributes;
    }

    public Boolean showcaseAttributes() {
        return this.showcaseAttributes;
    }

    public Boolean revoke() {
        return this.revoke;
    }

    public Boolean disableAttributeSupported() {
        return this.disableAttributeSupported;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesCapabilities)) {
            return false;
        }
        AttributesCapabilities other = (AttributesCapabilities) obj;
        return java.util.Objects.equals(this.customAttributes, other.customAttributes)
                && java.util.Objects.equals(this.showcaseAttributes, other.showcaseAttributes)
                && java.util.Objects.equals(this.revoke, other.revoke)
                && java.util.Objects.equals(this.disableAttributeSupported, other.disableAttributeSupported);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.customAttributes, this.showcaseAttributes, this.revoke,
                this.disableAttributeSupported);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesCapabilities[")
                .append("customAttributes=").append(this.customAttributes)
                .append(", showcaseAttributes=").append(this.showcaseAttributes)
                .append(", revoke=").append(this.revoke)
                .append(", disableAttributeSupported=").append(this.disableAttributeSupported)
                .append(']').toString();
    }

    public void validate() {
        if (customAttributes == null) {
            throw new IllegalArgumentException("AttributesCapabilities.customAttributes is required");
        }

        if (showcaseAttributes == null) {
            throw new IllegalArgumentException("AttributesCapabilities.showcaseAttributes is required");
        }

        if (revoke == null) {
            throw new IllegalArgumentException("AttributesCapabilities.revoke is required");
        }

        if (disableAttributeSupported == null) {
            throw new IllegalArgumentException(
                    "AttributesCapabilities.disableAttributeSupported is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean customAttributes;
        private Boolean showcaseAttributes;
        private Boolean revoke;
        private Boolean disableAttributeSupported;

        public Builder customAttributes(Boolean value) {
            this.customAttributes = value;
            return this;
        }

        public Builder showcaseAttributes(Boolean value) {
            this.showcaseAttributes = value;
            return this;
        }

        public Builder revoke(Boolean value) {
            this.revoke = value;
            return this;
        }

        public Builder disableAttributeSupported(Boolean value) {
            this.disableAttributeSupported = value;
            return this;
        }

        public AttributesCapabilities build() {
            return new AttributesCapabilities(customAttributes, showcaseAttributes, revoke,
                    disableAttributeSupported);
        }
    }
}
