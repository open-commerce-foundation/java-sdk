package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonAdditionalOption {

    @JsonProperty("option_name")
    private final String optionName;
    @JsonProperty("value")
    private final Object value;
    @JsonProperty("options")
    private final List<PolygonAdditionalOption> options;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonAdditionalOption(@JsonProperty("option_name") String optionName,
            @JsonProperty("value") Object value,
            @JsonProperty("options") List<PolygonAdditionalOption> options) {
        this.optionName = optionName;
        this.value = value;
        this.options = options;
    }

    public String optionName() {
        return this.optionName;
    }

    public Object value() {
        return this.value;
    }

    public List<PolygonAdditionalOption> options() {
        return this.options;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonAdditionalOption)) {
            return false;
        }
        PolygonAdditionalOption other = (PolygonAdditionalOption) obj;
        return java.util.Objects.equals(this.optionName, other.optionName)
                && java.util.Objects.equals(this.value, other.value)
                && java.util.Objects.equals(this.options, other.options);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.optionName, this.value, this.options);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonAdditionalOption[")
                .append("optionName=").append(this.optionName)
                .append(", value=").append(this.value)
                .append(", options=").append(this.options)
                .append(']').toString();
    }

    public void validate() {
        if (optionName == null) {
            throw new IllegalArgumentException("PolygonAdditionalOption.optionName is required");
        }

        if (value == null) {
            throw new IllegalArgumentException("PolygonAdditionalOption.value is required");
        }

        if (options != null) {
            for (var item2 : options) {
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

        private String optionName;
        private Object value;
        private List<PolygonAdditionalOption> options;

        public Builder optionName(String value) {
            this.optionName = value;
            return this;
        }

        public Builder value(Object value) {
            this.value = value;
            return this;
        }

        public Builder options(List<PolygonAdditionalOption> value) {
            this.options = value;
            return this;
        }

        public PolygonAdditionalOption build() {
            return new PolygonAdditionalOption(optionName, value, options);
        }
    }
}
