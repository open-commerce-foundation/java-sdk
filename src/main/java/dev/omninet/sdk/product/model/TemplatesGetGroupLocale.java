package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class TemplatesGetGroupLocale {

    @JsonProperty("lang")
    private final String lang;
    @JsonProperty("title")
    private final String title;
    @JsonProperty("description")
    private final String description;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public TemplatesGetGroupLocale(@JsonProperty("lang") String lang,
            @JsonProperty("title") String title,
            @JsonProperty("description") String description) {
        this.lang = lang;
        this.title = title;
        this.description = description;
    }

    public String lang() {
        return this.lang;
    }

    public String title() {
        return this.title;
    }

    public String description() {
        return this.description;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplatesGetGroupLocale)) {
            return false;
        }
        TemplatesGetGroupLocale other = (TemplatesGetGroupLocale) obj;
        return java.util.Objects.equals(this.lang, other.lang)
                && java.util.Objects.equals(this.title, other.title)
                && java.util.Objects.equals(this.description, other.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.lang, this.title, this.description);
    }

    @Override
    public String toString() {
        return new StringBuilder("TemplatesGetGroupLocale[")
                .append("lang=").append(this.lang)
                .append(", title=").append(this.title)
                .append(", description=").append(this.description)
                .append(']').toString();
    }

    public void validate() {
        if (lang == null) {
            throw new IllegalArgumentException("TemplatesGetGroupLocale.lang is required");
        }

        if (title == null) {
            throw new IllegalArgumentException("TemplatesGetGroupLocale.title is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String lang;
        private String title;
        private String description;

        public Builder lang(String value) {
            this.lang = value;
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

        public TemplatesGetGroupLocale build() {
            return new TemplatesGetGroupLocale(lang, title, description);
        }
    }
}
