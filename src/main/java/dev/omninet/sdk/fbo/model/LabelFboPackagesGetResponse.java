package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LabelFboPackagesGetResponse {

    @JsonProperty("labels")
    private final List<LabelFboPackagesGetLabelItem> labels;
    @JsonProperty("failed")
    private final List<LabelFboPackagesGetFailed> failed;
    @JsonProperty("errors")
    private final List<LabelPackagesGetFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LabelFboPackagesGetResponse(@JsonProperty("labels") List<LabelFboPackagesGetLabelItem> labels,
            @JsonProperty("failed") List<LabelFboPackagesGetFailed> failed,
            @JsonProperty("errors") List<LabelPackagesGetFieldError> errors) {
        this.labels = labels;
        this.failed = failed;
        this.errors = errors;
    }

    public List<LabelFboPackagesGetLabelItem> labels() {
        return this.labels;
    }

    public List<LabelFboPackagesGetFailed> failed() {
        return this.failed;
    }

    public List<LabelPackagesGetFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelFboPackagesGetResponse)) {
            return false;
        }
        LabelFboPackagesGetResponse other = (LabelFboPackagesGetResponse) obj;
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
        return new StringBuilder("LabelFboPackagesGetResponse[")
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

        private List<LabelFboPackagesGetLabelItem> labels;
        private List<LabelFboPackagesGetFailed> failed;
        private List<LabelPackagesGetFieldError> errors;

        public Builder labels(List<LabelFboPackagesGetLabelItem> value) {
            this.labels = value;
            return this;
        }

        public Builder failed(List<LabelFboPackagesGetFailed> value) {
            this.failed = value;
            return this;
        }

        public Builder errors(List<LabelPackagesGetFieldError> value) {
            this.errors = value;
            return this;
        }

        public LabelFboPackagesGetResponse build() {
            return new LabelFboPackagesGetResponse(labels, failed, errors);
        }
    }
}
