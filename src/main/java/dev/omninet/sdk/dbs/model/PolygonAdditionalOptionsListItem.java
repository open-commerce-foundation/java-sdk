package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonAdditionalOptionsListItem {

    @JsonProperty("option_name")
    private final String optionName;
    @JsonProperty("value_type")
    private final PolygonAdditionalOptionsListItemValueTypeValue valueType;
    @JsonProperty("description")
    private final String description;
    @JsonProperty("unit")
    private final String unit;
    @JsonProperty("requires")
    private final String requires;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonAdditionalOptionsListItem(@JsonProperty("option_name") String optionName,
            @JsonProperty("value_type") PolygonAdditionalOptionsListItemValueTypeValue valueType,
            @JsonProperty("description") String description,
            @JsonProperty("unit") String unit,
            @JsonProperty("requires") String requires) {
        this.optionName = optionName;
        this.valueType = valueType;
        this.description = description;
        this.unit = unit;
        this.requires = requires;
    }

    public String optionName() {
        return this.optionName;
    }

    public PolygonAdditionalOptionsListItemValueTypeValue valueType() {
        return this.valueType;
    }

    public String description() {
        return this.description;
    }

    public String unit() {
        return this.unit;
    }

    public String requires() {
        return this.requires;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonAdditionalOptionsListItem)) {
            return false;
        }
        PolygonAdditionalOptionsListItem other = (PolygonAdditionalOptionsListItem) obj;
        return java.util.Objects.equals(this.optionName, other.optionName)
                && java.util.Objects.equals(this.valueType, other.valueType)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.unit, other.unit)
                && java.util.Objects.equals(this.requires, other.requires);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.optionName, this.valueType, this.description, this.unit,
                this.requires);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonAdditionalOptionsListItem[")
                .append("optionName=").append(this.optionName)
                .append(", valueType=").append(this.valueType)
                .append(", description=").append(this.description)
                .append(", unit=").append(this.unit)
                .append(", requires=").append(this.requires)
                .append(']').toString();
    }

    public void validate() {
        if (optionName == null) {
            throw new IllegalArgumentException("PolygonAdditionalOptionsListItem.optionName is required");
        }

        if (valueType == null) {
            throw new IllegalArgumentException("PolygonAdditionalOptionsListItem.valueType is required");
        }

        if (description == null) {
            throw new IllegalArgumentException("PolygonAdditionalOptionsListItem.description is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String optionName;
        private PolygonAdditionalOptionsListItemValueTypeValue valueType;
        private String description;
        private String unit;
        private String requires;

        public Builder optionName(String value) {
            this.optionName = value;
            return this;
        }

        public Builder valueType(PolygonAdditionalOptionsListItemValueTypeValue value) {
            this.valueType = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public Builder unit(String value) {
            this.unit = value;
            return this;
        }

        public Builder requires(String value) {
            this.requires = value;
            return this;
        }

        public PolygonAdditionalOptionsListItem build() {
            return new PolygonAdditionalOptionsListItem(optionName, valueType, description, unit, requires);
        }
    }
}
