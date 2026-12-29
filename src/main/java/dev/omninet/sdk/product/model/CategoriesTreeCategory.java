package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CategoriesTreeCategory {

    @JsonProperty("id")
    private final String id;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("slug")
    private final String slug;
    @JsonProperty("children")
    private final List<CategoriesTreeCategory> children;
    @JsonProperty("sort_order")
    private final Long sortOrder;
    @JsonProperty("icon_url")
    private final String iconUrl;
    @JsonProperty("description")
    private final String description;
    @JsonProperty("is_service")
    private final Boolean isService;
    @JsonProperty("is_digital")
    private final Boolean isDigital;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CategoriesTreeCategory(@JsonProperty("id") String id,
            @JsonProperty("name") String name,
            @JsonProperty("slug") String slug,
            @JsonProperty("children") List<CategoriesTreeCategory> children,
            @JsonProperty("sort_order") Long sortOrder,
            @JsonProperty("icon_url") String iconUrl,
            @JsonProperty("description") String description,
            @JsonProperty("is_service") Boolean isService,
            @JsonProperty("is_digital") Boolean isDigital) {
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.children = children;
        this.sortOrder = sortOrder;
        this.iconUrl = iconUrl;
        this.description = description;
        this.isService = isService;
        this.isDigital = isDigital;
    }

    public String id() {
        return this.id;
    }

    public String name() {
        return this.name;
    }

    public String slug() {
        return this.slug;
    }

    public List<CategoriesTreeCategory> children() {
        return this.children;
    }

    public Long sortOrder() {
        return this.sortOrder;
    }

    public String iconUrl() {
        return this.iconUrl;
    }

    public String description() {
        return this.description;
    }

    public Boolean isService() {
        return this.isService;
    }

    public Boolean isDigital() {
        return this.isDigital;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoriesTreeCategory)) {
            return false;
        }
        CategoriesTreeCategory other = (CategoriesTreeCategory) obj;
        return java.util.Objects.equals(this.id, other.id)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.slug, other.slug)
                && java.util.Objects.equals(this.children, other.children)
                && java.util.Objects.equals(this.sortOrder, other.sortOrder)
                && java.util.Objects.equals(this.iconUrl, other.iconUrl)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.isService, other.isService)
                && java.util.Objects.equals(this.isDigital, other.isDigital);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.id, this.name, this.slug, this.children, this.sortOrder,
                this.iconUrl, this.description, this.isService, this.isDigital);
    }

    @Override
    public String toString() {
        return new StringBuilder("CategoriesTreeCategory[")
                .append("id=").append(this.id)
                .append(", name=").append(this.name)
                .append(", slug=").append(this.slug)
                .append(", children=").append(this.children)
                .append(", sortOrder=").append(this.sortOrder)
                .append(", iconUrl=").append(this.iconUrl)
                .append(", description=").append(this.description)
                .append(", isService=").append(this.isService)
                .append(", isDigital=").append(this.isDigital)
                .append(']').toString();
    }

    public void validate() {
        if (id == null) {
            throw new IllegalArgumentException("CategoriesTreeCategory.id is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("CategoriesTreeCategory.name is required");
        }

        if (slug == null) {
            throw new IllegalArgumentException("CategoriesTreeCategory.slug is required");
        }

        if (children != null) {
            for (var item2 : children) {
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
        private String name;
        private String slug;
        private List<CategoriesTreeCategory> children;
        private Long sortOrder;
        private String iconUrl;
        private String description;
        private Boolean isService;
        private Boolean isDigital;

        public Builder id(String value) {
            this.id = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder slug(String value) {
            this.slug = value;
            return this;
        }

        public Builder children(List<CategoriesTreeCategory> value) {
            this.children = value;
            return this;
        }

        public Builder sortOrder(Long value) {
            this.sortOrder = value;
            return this;
        }

        public Builder iconUrl(String value) {
            this.iconUrl = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public Builder isService(Boolean value) {
            this.isService = value;
            return this;
        }

        public Builder isDigital(Boolean value) {
            this.isDigital = value;
            return this;
        }

        public CategoriesTreeCategory build() {
            return new CategoriesTreeCategory(id, name, slug, children, sortOrder, iconUrl, description,
                    isService, isDigital);
        }
    }
}
