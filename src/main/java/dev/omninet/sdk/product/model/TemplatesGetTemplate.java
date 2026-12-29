package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class TemplatesGetTemplate {

    @JsonProperty("id")
    private final String id;
    @JsonProperty("category_id")
    private final String categoryId;
    @JsonProperty("version")
    private final String version;
    @JsonProperty("status")
    private final TemplatesGetTemplateStatus status;
    @JsonProperty("attributes")
    private final List<TemplatesGetAttribute> attributes;
    @JsonProperty("groups")
    private final List<TemplatesGetGroup> groups;
    @JsonProperty("updated_at")
    private final OffsetDateTime updatedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public TemplatesGetTemplate(@JsonProperty("id") String id,
            @JsonProperty("category_id") String categoryId,
            @JsonProperty("version") String version,
            @JsonProperty("status") TemplatesGetTemplateStatus status,
            @JsonProperty("attributes") List<TemplatesGetAttribute> attributes,
            @JsonProperty("groups") List<TemplatesGetGroup> groups,
            @JsonProperty("updated_at") OffsetDateTime updatedAt) {
        this.id = id;
        this.categoryId = categoryId;
        this.version = version;
        this.status = status;
        this.attributes = attributes;
        this.groups = groups;
        this.updatedAt = updatedAt;
    }

    public String id() {
        return this.id;
    }

    public String categoryId() {
        return this.categoryId;
    }

    public String version() {
        return this.version;
    }

    public TemplatesGetTemplateStatus status() {
        return this.status;
    }

    public List<TemplatesGetAttribute> attributes() {
        return this.attributes;
    }

    public List<TemplatesGetGroup> groups() {
        return this.groups;
    }

    public OffsetDateTime updatedAt() {
        return this.updatedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplatesGetTemplate)) {
            return false;
        }
        TemplatesGetTemplate other = (TemplatesGetTemplate) obj;
        return java.util.Objects.equals(this.id, other.id)
                && java.util.Objects.equals(this.categoryId, other.categoryId)
                && java.util.Objects.equals(this.version, other.version)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.attributes, other.attributes)
                && java.util.Objects.equals(this.groups, other.groups)
                && java.util.Objects.equals(this.updatedAt, other.updatedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.id, this.categoryId, this.version, this.status, this.attributes,
                this.groups, this.updatedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("TemplatesGetTemplate[")
                .append("id=").append(this.id)
                .append(", categoryId=").append(this.categoryId)
                .append(", version=").append(this.version)
                .append(", status=").append(this.status)
                .append(", attributes=").append(this.attributes)
                .append(", groups=").append(this.groups)
                .append(", updatedAt=").append(this.updatedAt)
                .append(']').toString();
    }

    public void validate() {
        if (categoryId == null) {
            throw new IllegalArgumentException("TemplatesGetTemplate.categoryId is required");
        }

        if (status == null) {
            throw new IllegalArgumentException("TemplatesGetTemplate.status is required");
        }

        if (attributes == null) {
            throw new IllegalArgumentException("TemplatesGetTemplate.attributes is required");
        }
        if (attributes != null) {
            for (var item2 : attributes) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (groups != null) {
            for (var item2 : groups) {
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

        private String id;
        private String categoryId;
        private String version;
        private TemplatesGetTemplateStatus status;
        private List<TemplatesGetAttribute> attributes;
        private List<TemplatesGetGroup> groups;
        private OffsetDateTime updatedAt;

        public Builder id(String value) {
            this.id = value;
            return this;
        }

        public Builder categoryId(String value) {
            this.categoryId = value;
            return this;
        }

        public Builder version(String value) {
            this.version = value;
            return this;
        }

        public Builder status(TemplatesGetTemplateStatus value) {
            this.status = value;
            return this;
        }

        public Builder attributes(List<TemplatesGetAttribute> value) {
            this.attributes = value;
            return this;
        }

        public Builder groups(List<TemplatesGetGroup> value) {
            this.groups = value;
            return this;
        }

        public Builder updatedAt(OffsetDateTime value) {
            this.updatedAt = value;
            return this;
        }

        public TemplatesGetTemplate build() {
            return new TemplatesGetTemplate(id, categoryId, version, status, attributes, groups, updatedAt);
        }
    }
}
