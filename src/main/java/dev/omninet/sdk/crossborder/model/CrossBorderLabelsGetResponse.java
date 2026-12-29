package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderLabelsGetResponse {

    @JsonProperty("labels")
    private final List<CrossBorderLabel> labels;
    @JsonProperty("failed")
    private final List<CrossBorderLabelFailedItem> failed;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderLabelsGetResponse(@JsonProperty("labels") List<CrossBorderLabel> labels,
            @JsonProperty("failed") List<CrossBorderLabelFailedItem> failed) {
        this.labels = labels;
        this.failed = failed;
    }

    public List<CrossBorderLabel> labels() {
        return this.labels;
    }

    public List<CrossBorderLabelFailedItem> failed() {
        return this.failed;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderLabelsGetResponse)) {
            return false;
        }
        CrossBorderLabelsGetResponse other = (CrossBorderLabelsGetResponse) obj;
        return java.util.Objects.equals(this.labels, other.labels)
                && java.util.Objects.equals(this.failed, other.failed);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.labels, this.failed);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderLabelsGetResponse[")
                .append("labels=").append(this.labels)
                .append(", failed=").append(this.failed)
                .append(']').toString();
    }

    public void validate() {
        if (labels == null) {
            throw new IllegalArgumentException("CrossBorderLabelsGetResponse.labels is required");
        }
        if (labels != null) {
            for (var item2 : labels) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (failed == null) {
            throw new IllegalArgumentException("CrossBorderLabelsGetResponse.failed is required");
        }
        if (failed != null) {
            for (var item2 : failed) {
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

        private List<CrossBorderLabel> labels;
        private List<CrossBorderLabelFailedItem> failed;

        public Builder labels(List<CrossBorderLabel> value) {
            this.labels = value;
            return this;
        }

        public Builder failed(List<CrossBorderLabelFailedItem> value) {
            this.failed = value;
            return this;
        }

        public CrossBorderLabelsGetResponse build() {
            return new CrossBorderLabelsGetResponse(labels, failed);
        }
    }
}
