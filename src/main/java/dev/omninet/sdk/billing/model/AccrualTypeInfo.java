package dev.omninet.sdk.billing.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AccrualTypeInfo {

    @JsonProperty("id")
    private final Long id;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("description")
    private final String description;
    @JsonProperty("direction")
    private final AccrualDirection direction;
    @JsonProperty("rules")
    private final List<AccrualRule> rules;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AccrualTypeInfo(@JsonProperty("id") Long id,
            @JsonProperty("name") String name,
            @JsonProperty("description") String description,
            @JsonProperty("direction") AccrualDirection direction,
            @JsonProperty("rules") List<AccrualRule> rules) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.direction = direction;
        this.rules = rules;
    }

    public Long id() {
        return this.id;
    }

    public String name() {
        return this.name;
    }

    public String description() {
        return this.description;
    }

    public AccrualDirection direction() {
        return this.direction;
    }

    public List<AccrualRule> rules() {
        return this.rules;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccrualTypeInfo)) {
            return false;
        }
        AccrualTypeInfo other = (AccrualTypeInfo) obj;
        return java.util.Objects.equals(this.id, other.id)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.direction, other.direction)
                && java.util.Objects.equals(this.rules, other.rules);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.id, this.name, this.description, this.direction, this.rules);
    }

    @Override
    public String toString() {
        return new StringBuilder("AccrualTypeInfo[")
                .append("id=").append(this.id)
                .append(", name=").append(this.name)
                .append(", description=").append(this.description)
                .append(", direction=").append(this.direction)
                .append(", rules=").append(this.rules)
                .append(']').toString();
    }

    public void validate() {
        if (id == null) {
            throw new IllegalArgumentException("AccrualTypeInfo.id is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("AccrualTypeInfo.name is required");
        }

        if (description == null) {
            throw new IllegalArgumentException("AccrualTypeInfo.description is required");
        }

        if (direction == null) {
            throw new IllegalArgumentException("AccrualTypeInfo.direction is required");
        }

        if (rules == null) {
            throw new IllegalArgumentException("AccrualTypeInfo.rules is required");
        }
        if (rules != null) {
            for (var item2 : rules) {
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

        private Long id;
        private String name;
        private String description;
        private AccrualDirection direction;
        private List<AccrualRule> rules;

        public Builder id(Long value) {
            this.id = value;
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

        public Builder direction(AccrualDirection value) {
            this.direction = value;
            return this;
        }

        public Builder rules(List<AccrualRule> value) {
            this.rules = value;
            return this;
        }

        public AccrualTypeInfo build() {
            return new AccrualTypeInfo(id, name, description, direction, rules);
        }
    }
}
