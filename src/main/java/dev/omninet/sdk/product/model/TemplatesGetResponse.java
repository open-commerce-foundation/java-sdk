package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class TemplatesGetResponse {

    @JsonProperty("templates")
    private final List<TemplatesGetTemplate> templates;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public TemplatesGetResponse(@JsonProperty("templates") List<TemplatesGetTemplate> templates) {
        this.templates = templates;
    }

    public List<TemplatesGetTemplate> templates() {
        return this.templates;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplatesGetResponse)) {
            return false;
        }
        TemplatesGetResponse other = (TemplatesGetResponse) obj;
        return java.util.Objects.equals(this.templates, other.templates);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.templates);
    }

    @Override
    public String toString() {
        return new StringBuilder("TemplatesGetResponse[")
                .append("templates=").append(this.templates)
                .append(']').toString();
    }

    public void validate() {
        if (templates == null) {
            throw new IllegalArgumentException("TemplatesGetResponse.templates is required");
        }
        if (templates != null) {
            for (var item2 : templates) {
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

        private List<TemplatesGetTemplate> templates;

        public Builder templates(List<TemplatesGetTemplate> value) {
            this.templates = value;
            return this;
        }

        public TemplatesGetResponse build() {
            return new TemplatesGetResponse(templates);
        }
    }
}
