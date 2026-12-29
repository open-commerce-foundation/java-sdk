package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class TemplatesGetGroup {

    @JsonProperty("id")
    private final String id;
    @JsonProperty("title")
    private final String title;
    @JsonProperty("description")
    private final String description;
    @JsonProperty("attribute_ids")
    private final List<String> attributeIds;
    @JsonProperty("sort_order")
    private final Long sortOrder;
    @JsonProperty("locales")
    private final List<TemplatesGetGroupLocale> locales;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public TemplatesGetGroup(@JsonProperty("id") String id,
            @JsonProperty("title") String title,
            @JsonProperty("description") String description,
            @JsonProperty("attribute_ids") List<String> attributeIds,
            @JsonProperty("sort_order") Long sortOrder,
            @JsonProperty("locales") List<TemplatesGetGroupLocale> locales) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.attributeIds = attributeIds;
        this.sortOrder = sortOrder;
        this.locales = locales;
    }

    public String id() {
        return this.id;
    }

    public String title() {
        return this.title;
    }

    public String description() {
        return this.description;
    }

    public List<String> attributeIds() {
        return this.attributeIds;
    }

    public Long sortOrder() {
        return this.sortOrder;
    }

    public List<TemplatesGetGroupLocale> locales() {
        return this.locales;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplatesGetGroup)) {
            return false;
        }
        TemplatesGetGroup other = (TemplatesGetGroup) obj;
        return java.util.Objects.equals(this.id, other.id)
                && java.util.Objects.equals(this.title, other.title)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.attributeIds, other.attributeIds)
                && java.util.Objects.equals(this.sortOrder, other.sortOrder)
                && java.util.Objects.equals(this.locales, other.locales);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.id, this.title, this.description, this.attributeIds,
                this.sortOrder, this.locales);
    }

    @Override
    public String toString() {
        return new StringBuilder("TemplatesGetGroup[")
                .append("id=").append(this.id)
                .append(", title=").append(this.title)
                .append(", description=").append(this.description)
                .append(", attributeIds=").append(this.attributeIds)
                .append(", sortOrder=").append(this.sortOrder)
                .append(", locales=").append(this.locales)
                .append(']').toString();
    }

    public void validate() {
        if (id == null) {
            throw new IllegalArgumentException("TemplatesGetGroup.id is required");
        }

        if (title == null) {
            throw new IllegalArgumentException("TemplatesGetGroup.title is required");
        }

        if (attributeIds == null) {
            throw new IllegalArgumentException("TemplatesGetGroup.attributeIds is required");
        }

        if (locales != null) {
            for (var item2 : locales) {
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
        private String title;
        private String description;
        private List<String> attributeIds;
        private Long sortOrder;
        private List<TemplatesGetGroupLocale> locales;

        public Builder id(String value) {
            this.id = value;
            return this;
        }

        public Builder title(String value) {
            this.title = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public Builder attributeIds(List<String> value) {
            this.attributeIds = value;
            return this;
        }

        public Builder sortOrder(Long value) {
            this.sortOrder = value;
            return this;
        }

        public Builder locales(List<TemplatesGetGroupLocale> value) {
            this.locales = value;
            return this;
        }

        public TemplatesGetGroup build() {
            return new TemplatesGetGroup(id, title, description, attributeIds, sortOrder, locales);
        }
    }
}
