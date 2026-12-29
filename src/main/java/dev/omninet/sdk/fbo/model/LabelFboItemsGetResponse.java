package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LabelFboItemsGetResponse {

    @JsonProperty("labels")
    private final List<LabelFboItemsGetLabelItem> labels;
    @JsonProperty("failed")
    private final List<LabelFboItemsGetFailed> failed;
    @JsonProperty("errors")
    private final List<LabelItemsGetFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LabelFboItemsGetResponse(@JsonProperty("labels") List<LabelFboItemsGetLabelItem> labels,
            @JsonProperty("failed") List<LabelFboItemsGetFailed> failed,
            @JsonProperty("errors") List<LabelItemsGetFieldError> errors) {
        this.labels = labels;
        this.failed = failed;
        this.errors = errors;
    }

    public List<LabelFboItemsGetLabelItem> labels() {
        return this.labels;
    }

    public List<LabelFboItemsGetFailed> failed() {
        return this.failed;
    }

    public List<LabelItemsGetFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelFboItemsGetResponse)) {
            return false;
        }
        LabelFboItemsGetResponse other = (LabelFboItemsGetResponse) obj;
        return java.util.Objects.equals(this.labels, other.labels)
                && java.util.Objects.equals(this.failed, other.failed)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.labels, this.failed, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("LabelFboItemsGetResponse[")
                .append("labels=").append(this.labels)
                .append(", failed=").append(this.failed)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
        if (labels != null) {
            for (var item2 : labels) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (failed != null) {
            for (var item2 : failed) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (errors != null) {
            for (var item2 : errors) {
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

        private List<LabelFboItemsGetLabelItem> labels;
        private List<LabelFboItemsGetFailed> failed;
        private List<LabelItemsGetFieldError> errors;

        public Builder labels(List<LabelFboItemsGetLabelItem> value) {
            this.labels = value;
            return this;
        }

        public Builder failed(List<LabelFboItemsGetFailed> value) {
            this.failed = value;
            return this;
        }

        public Builder errors(List<LabelItemsGetFieldError> value) {
            this.errors = value;
            return this;
        }

        public LabelFboItemsGetResponse build() {
            return new LabelFboItemsGetResponse(labels, failed, errors);
        }
    }
}
