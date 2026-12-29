package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesListAttributeLocalizedString {

    @JsonProperty("lang")
    private final String lang;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("description")
    private final String description;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesListAttributeLocalizedString(@JsonProperty("lang") String lang,
            @JsonProperty("name") String name,
            @JsonProperty("description") String description) {
        this.lang = lang;
        this.name = name;
        this.description = description;
    }

    public String lang() {
        return this.lang;
    }

    public String name() {
        return this.name;
    }

    public String description() {
        return this.description;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesListAttributeLocalizedString)) {
            return false;
        }
        AttributesListAttributeLocalizedString other = (AttributesListAttributeLocalizedString) obj;
        return java.util.Objects.equals(this.lang, other.lang)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.description, other.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.lang, this.name, this.description);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesListAttributeLocalizedString[")
                .append("lang=").append(this.lang)
                .append(", name=").append(this.name)
                .append(", description=").append(this.description)
                .append(']').toString();
    }

    public void validate() {
        if (lang == null) {
            throw new IllegalArgumentException("AttributesListAttributeLocalizedString.lang is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("AttributesListAttributeLocalizedString.name is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String lang;
        private String name;
        private String description;

        public Builder lang(String value) {
            this.lang = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public AttributesListAttributeLocalizedString build() {
            return new AttributesListAttributeLocalizedString(lang, name, description);
        }
    }
}
