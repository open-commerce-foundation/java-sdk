package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderExemplarMark {

    @JsonProperty("mark")
    private final String mark;
    @JsonProperty("mark_type")
    private final String markType;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderExemplarMark(@JsonProperty("mark") String mark,
            @JsonProperty("mark_type") String markType) {
        this.mark = mark;
        this.markType = markType;
    }

    public String mark() {
        return this.mark;
    }

    public String markType() {
        return this.markType;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderExemplarMark)) {
            return false;
        }
        CrossBorderExemplarMark other = (CrossBorderExemplarMark) obj;
        return java.util.Objects.equals(this.mark, other.mark)
                && java.util.Objects.equals(this.markType, other.markType);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.mark, this.markType);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderExemplarMark[")
                .append("mark=").append(this.mark)
                .append(", markType=").append(this.markType)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String mark;
        private String markType;

        public Builder mark(String value) {
            this.mark = value;
            return this;
        }

        public Builder markType(String value) {
            this.markType = value;
            return this;
        }

        public CrossBorderExemplarMark build() {
            return new CrossBorderExemplarMark(mark, markType);
        }
    }
}
