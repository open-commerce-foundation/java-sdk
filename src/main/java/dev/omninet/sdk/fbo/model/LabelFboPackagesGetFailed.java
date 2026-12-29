package dev.omninet.sdk.fbo.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LabelFboPackagesGetFailed {

    @JsonProperty("package_id")
    private final String packageId;
    @JsonProperty("errors")
    private final List<LabelPackagesGetFieldError> errors;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LabelFboPackagesGetFailed(@JsonProperty("package_id") String packageId,
            @JsonProperty("errors") List<LabelPackagesGetFieldError> errors) {
        this.packageId = packageId;
        this.errors = errors;
    }

    public String packageId() {
        return this.packageId;
    }

    public List<LabelPackagesGetFieldError> errors() {
        return this.errors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelFboPackagesGetFailed)) {
            return false;
        }
        LabelFboPackagesGetFailed other = (LabelFboPackagesGetFailed) obj;
        return java.util.Objects.equals(this.packageId, other.packageId)
                && java.util.Objects.equals(this.errors, other.errors);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.packageId, this.errors);
    }

    @Override
    public String toString() {
        return new StringBuilder("LabelFboPackagesGetFailed[")
                .append("packageId=").append(this.packageId)
                .append(", errors=").append(this.errors)
                .append(']').toString();
    }

    public void validate() {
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

        private String packageId;
        private List<LabelPackagesGetFieldError> errors;

        public Builder packageId(String value) {
            this.packageId = value;
            return this;
        }

        public Builder errors(List<LabelPackagesGetFieldError> value) {
            this.errors = value;
            return this;
        }

        public LabelFboPackagesGetFailed build() {
            return new LabelFboPackagesGetFailed(packageId, errors);
        }
    }
}
