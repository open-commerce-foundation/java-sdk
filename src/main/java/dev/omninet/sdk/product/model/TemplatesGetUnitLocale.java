package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class TemplatesGetUnitLocale {

    @JsonProperty("lang")
    private final String lang;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("symbol")
    private final String symbol;
    @JsonProperty("description")
    private final String description;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public TemplatesGetUnitLocale(@JsonProperty("lang") String lang,
            @JsonProperty("name") String name,
            @JsonProperty("symbol") String symbol,
            @JsonProperty("description") String description) {
        this.lang = lang;
        this.name = name;
        this.symbol = symbol;
        this.description = description;
    }

    public String lang() {
        return this.lang;
    }

    public String name() {
        return this.name;
    }

    public String symbol() {
        return this.symbol;
    }

    public String description() {
        return this.description;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplatesGetUnitLocale)) {
            return false;
        }
        TemplatesGetUnitLocale other = (TemplatesGetUnitLocale) obj;
        return java.util.Objects.equals(this.lang, other.lang)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.symbol, other.symbol)
                && java.util.Objects.equals(this.description, other.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.lang, this.name, this.symbol, this.description);
    }

    @Override
    public String toString() {
        return new StringBuilder("TemplatesGetUnitLocale[")
                .append("lang=").append(this.lang)
                .append(", name=").append(this.name)
                .append(", symbol=").append(this.symbol)
                .append(", description=").append(this.description)
                .append(']').toString();
    }

    public void validate() {
        if (lang == null) {
            throw new IllegalArgumentException("TemplatesGetUnitLocale.lang is required");
        }

        if (name == null) {
            throw new IllegalArgumentException("TemplatesGetUnitLocale.name is required");
        }

        if (symbol == null) {
            throw new IllegalArgumentException("TemplatesGetUnitLocale.symbol is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String lang;
        private String name;
        private String symbol;
        private String description;

        public Builder lang(String value) {
            this.lang = value;
            return this;
        }

        public Builder name(String value) {
            this.name = value;
            return this;
        }

        public Builder symbol(String value) {
            this.symbol = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public TemplatesGetUnitLocale build() {
            return new TemplatesGetUnitLocale(lang, name, symbol, description);
        }
    }
}
