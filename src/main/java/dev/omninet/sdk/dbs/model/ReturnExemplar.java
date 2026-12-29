package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ReturnExemplar {

    @JsonProperty("exemplar_id")
    private final Long exemplarId;
    @JsonProperty("gtd")
    private final String gtd;
    @JsonProperty("marks")
    private final List<ReturnExemplarMark> marks;
    @JsonProperty("rnpt")
    private final String rnpt;
    @JsonProperty("weight")
    private final BigDecimal weight;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ReturnExemplar(@JsonProperty("exemplar_id") Long exemplarId,
            @JsonProperty("gtd") String gtd,
            @JsonProperty("marks") List<ReturnExemplarMark> marks,
            @JsonProperty("rnpt") String rnpt,
            @JsonProperty("weight") BigDecimal weight) {
        this.exemplarId = exemplarId;
        this.gtd = gtd;
        this.marks = marks;
        this.rnpt = rnpt;
        this.weight = weight;
    }

    public Long exemplarId() {
        return this.exemplarId;
    }

    public String gtd() {
        return this.gtd;
    }

    public List<ReturnExemplarMark> marks() {
        return this.marks;
    }

    public String rnpt() {
        return this.rnpt;
    }

    public BigDecimal weight() {
        return this.weight;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReturnExemplar)) {
            return false;
        }
        ReturnExemplar other = (ReturnExemplar) obj;
        return java.util.Objects.equals(this.exemplarId, other.exemplarId)
                && java.util.Objects.equals(this.gtd, other.gtd)
                && java.util.Objects.equals(this.marks, other.marks)
                && java.util.Objects.equals(this.rnpt, other.rnpt)
                && java.util.Objects.equals(this.weight, other.weight);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.exemplarId, this.gtd, this.marks, this.rnpt, this.weight);
    }

    @Override
    public String toString() {
        return new StringBuilder("ReturnExemplar[")
                .append("exemplarId=").append(this.exemplarId)
                .append(", gtd=").append(this.gtd)
                .append(", marks=").append(this.marks)
                .append(", rnpt=").append(this.rnpt)
                .append(", weight=").append(this.weight)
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
        private List<ReturnExemplarMark> marks;
        private String rnpt;
        private BigDecimal weight;

        public Builder exemplarId(Long value) {
            this.exemplarId = value;
            return this;
        }

        public Builder gtd(String value) {
            this.gtd = value;
            return this;
        }

        public Builder marks(List<ReturnExemplarMark> value) {
            this.marks = value;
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

        public ReturnExemplar build() {
            return new ReturnExemplar(exemplarId, gtd, marks, rnpt, weight);
        }
    }
}
