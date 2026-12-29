package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrdersFbsOrderExemplar {

    @JsonProperty("exemplar_id")
    private final Long exemplarId;
    @JsonProperty("gtd")
    private final String gtd;
    @JsonProperty("rnpt")
    private final String rnpt;
    @JsonProperty("weight")
    private final BigDecimal weight;
    @JsonProperty("tnved")
    private final String tnved;
    @JsonProperty("net_weight")
    private final BigDecimal netWeight;
    @JsonProperty("length")
    private final BigDecimal length;
    @JsonProperty("width")
    private final BigDecimal width;
    @JsonProperty("height")
    private final BigDecimal height;
    @JsonProperty("marks")
    private final List<OrdersFbsOrderExemplarMark> marks;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsOrderExemplar(@JsonProperty("exemplar_id") Long exemplarId,
            @JsonProperty("gtd") String gtd,
            @JsonProperty("rnpt") String rnpt,
            @JsonProperty("weight") BigDecimal weight,
            @JsonProperty("tnved") String tnved,
            @JsonProperty("net_weight") BigDecimal netWeight,
            @JsonProperty("length") BigDecimal length,
            @JsonProperty("width") BigDecimal width,
            @JsonProperty("height") BigDecimal height,
            @JsonProperty("marks") List<OrdersFbsOrderExemplarMark> marks) {
        this.exemplarId = exemplarId;
        this.gtd = gtd;
        this.rnpt = rnpt;
        this.weight = weight;
        this.tnved = tnved;
        this.netWeight = netWeight;
        this.length = length;
        this.width = width;
        this.height = height;
        this.marks = marks;
    }

    public Long exemplarId() {
        return this.exemplarId;
    }

    public String gtd() {
        return this.gtd;
    }

    public String rnpt() {
        return this.rnpt;
    }

    public BigDecimal weight() {
        return this.weight;
    }

    public String tnved() {
        return this.tnved;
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

    public List<OrdersFbsOrderExemplarMark> marks() {
        return this.marks;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsOrderExemplar)) {
            return false;
        }
        OrdersFbsOrderExemplar other = (OrdersFbsOrderExemplar) obj;
        return java.util.Objects.equals(this.exemplarId, other.exemplarId)
                && java.util.Objects.equals(this.gtd, other.gtd)
                && java.util.Objects.equals(this.rnpt, other.rnpt)
                && java.util.Objects.equals(this.weight, other.weight)
                && java.util.Objects.equals(this.tnved, other.tnved)
                && java.util.Objects.equals(this.netWeight, other.netWeight)
                && java.util.Objects.equals(this.length, other.length)
                && java.util.Objects.equals(this.width, other.width)
                && java.util.Objects.equals(this.height, other.height)
                && java.util.Objects.equals(this.marks, other.marks);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.exemplarId, this.gtd, this.rnpt, this.weight, this.tnved,
                this.netWeight, this.length, this.width, this.height, this.marks);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsOrderExemplar[")
                .append("exemplarId=").append(this.exemplarId)
                .append(", gtd=").append(this.gtd)
                .append(", rnpt=").append(this.rnpt)
                .append(", weight=").append(this.weight)
                .append(", tnved=").append(this.tnved)
                .append(", netWeight=").append(this.netWeight)
                .append(", length=").append(this.length)
                .append(", width=").append(this.width)
                .append(", height=").append(this.height)
                .append(", marks=").append(this.marks)
                .append(']').toString();
    }

    public void validate() {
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
        private String gtd;
        private String rnpt;
        private BigDecimal weight;
        private String tnved;
        private BigDecimal netWeight;
        private BigDecimal length;
        private BigDecimal width;
        private BigDecimal height;
        private List<OrdersFbsOrderExemplarMark> marks;

        public Builder exemplarId(Long value) {
            this.exemplarId = value;
            return this;
        }

        public Builder gtd(String value) {
            this.gtd = value;
            return this;
        }

        public Builder rnpt(String value) {
            this.rnpt = value;
            return this;
        }

        public Builder weight(BigDecimal value) {
            this.weight = value;
            return this;
        }

        public Builder tnved(String value) {
            this.tnved = value;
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

        public Builder marks(List<OrdersFbsOrderExemplarMark> value) {
            this.marks = value;
            return this;
        }

        public OrdersFbsOrderExemplar build() {
            return new OrdersFbsOrderExemplar(exemplarId, gtd, rnpt, weight, tnved, netWeight, length, width,
                    height, marks);
        }
    }
}
