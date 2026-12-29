package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderOrderExemplar {

    @JsonProperty("exemplar_id")
    private final Long exemplarId;
    @JsonProperty("tnved")
    private final String tnved;
    @JsonProperty("weight")
    private final BigDecimal weight;
    @JsonProperty("net_weight")
    private final BigDecimal netWeight;
    @JsonProperty("length")
    private final BigDecimal length;
    @JsonProperty("width")
    private final BigDecimal width;
    @JsonProperty("height")
    private final BigDecimal height;
    @JsonProperty("marks")
    private final List<CrossBorderExemplarMark> marks;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderOrderExemplar(@JsonProperty("exemplar_id") Long exemplarId,
            @JsonProperty("tnved") String tnved,
            @JsonProperty("weight") BigDecimal weight,
            @JsonProperty("net_weight") BigDecimal netWeight,
            @JsonProperty("length") BigDecimal length,
            @JsonProperty("width") BigDecimal width,
            @JsonProperty("height") BigDecimal height,
            @JsonProperty("marks") List<CrossBorderExemplarMark> marks) {
        this.exemplarId = exemplarId;
        this.tnved = tnved;
        this.weight = weight;
        this.netWeight = netWeight;
        this.length = length;
        this.width = width;
        this.height = height;
        this.marks = marks;
    }

    public Long exemplarId() {
        return this.exemplarId;
    }

    public String tnved() {
        return this.tnved;
    }

    public BigDecimal weight() {
        return this.weight;
    }

    public BigDecimal netWeight() {
        return this.netWeight;
    }

    public BigDecimal length() {
        return this.length;
    }

    public BigDecimal width() {
        return this.width;
    }

    public BigDecimal height() {
        return this.height;
    }

    public List<CrossBorderExemplarMark> marks() {
        return this.marks;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderOrderExemplar)) {
            return false;
        }
        CrossBorderOrderExemplar other = (CrossBorderOrderExemplar) obj;
        return java.util.Objects.equals(this.exemplarId, other.exemplarId)
                && java.util.Objects.equals(this.tnved, other.tnved)
                && java.util.Objects.equals(this.weight, other.weight)
                && java.util.Objects.equals(this.netWeight, other.netWeight)
                && java.util.Objects.equals(this.length, other.length)
                && java.util.Objects.equals(this.width, other.width)
                && java.util.Objects.equals(this.height, other.height)
                && java.util.Objects.equals(this.marks, other.marks);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.exemplarId, this.tnved, this.weight, this.netWeight, this.length,
                this.width, this.height, this.marks);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderOrderExemplar[")
                .append("exemplarId=").append(this.exemplarId)
                .append(", tnved=").append(this.tnved)
                .append(", weight=").append(this.weight)
                .append(", netWeight=").append(this.netWeight)
                .append(", length=").append(this.length)
                .append(", width=").append(this.width)
                .append(", height=").append(this.height)
                .append(", marks=").append(this.marks)
                .append(']').toString();
    }

    public void validate() {
        if (exemplarId == null) {
            throw new IllegalArgumentException("CrossBorderOrderExemplar.exemplarId is required");
        }

        if (tnved == null) {
            throw new IllegalArgumentException("CrossBorderOrderExemplar.tnved is required");
        }

        if (weight == null) {
            throw new IllegalArgumentException("CrossBorderOrderExemplar.weight is required");
        }

        if (netWeight == null) {
            throw new IllegalArgumentException("CrossBorderOrderExemplar.netWeight is required");
        }

        if (length == null) {
            throw new IllegalArgumentException("CrossBorderOrderExemplar.length is required");
        }

        if (width == null) {
            throw new IllegalArgumentException("CrossBorderOrderExemplar.width is required");
        }

        if (height == null) {
            throw new IllegalArgumentException("CrossBorderOrderExemplar.height is required");
        }

        if (marks != null) {
            for (var item2 : marks) {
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

        private Long exemplarId;
        private String tnved;
        private BigDecimal weight;
        private BigDecimal netWeight;
        private BigDecimal length;
        private BigDecimal width;
        private BigDecimal height;
        private List<CrossBorderExemplarMark> marks;

        public Builder exemplarId(Long value) {
            this.exemplarId = value;
            return this;
        }

        public Builder tnved(String value) {
            this.tnved = value;
            return this;
        }

        public Builder weight(BigDecimal value) {
            this.weight = value;
            return this;
        }

        public Builder netWeight(BigDecimal value) {
            this.netWeight = value;
            return this;
        }

        public Builder length(BigDecimal value) {
            this.length = value;
            return this;
        }

        public Builder width(BigDecimal value) {
            this.width = value;
            return this;
        }

        public Builder height(BigDecimal value) {
            this.height = value;
            return this;
        }

        public Builder marks(List<CrossBorderExemplarMark> value) {
            this.marks = value;
            return this;
        }

        public CrossBorderOrderExemplar build() {
            return new CrossBorderOrderExemplar(exemplarId, tnved, weight, netWeight, length, width, height,
                    marks);
        }
    }
}
