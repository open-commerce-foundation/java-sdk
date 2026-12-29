package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProtobufAny {

    @JsonProperty("@type")
    private final String type;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProtobufAny(@JsonProperty("@type") String type) {
        this.type = type;
    }

    public String type() {
        return this.type;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProtobufAny)) {
            return false;
        }
        ProtobufAny other = (ProtobufAny) obj;
        return java.util.Objects.equals(this.type, other.type);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.type);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProtobufAny[")
                .append("type=").append(this.type)
                .append(']').toString();
    }

    public void validate() {
        if (type == null) {
            throw new IllegalArgumentException("ProtobufAny.type is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String type;

        public Builder type(String value) {
            this.type = value;
            return this;
        }

        public ProtobufAny build() {
            return new ProtobufAny(type);
        }
    }
}
