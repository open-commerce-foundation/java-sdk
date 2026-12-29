package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DictionariesGetDictionaryValueLocale {

    @JsonProperty("lang")
    private final String lang;
    @JsonProperty("text_value")
    private final String textValue;
    @JsonProperty("description")
    private final String description;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DictionariesGetDictionaryValueLocale(@JsonProperty("lang") String lang,
            @JsonProperty("text_value") String textValue,
            @JsonProperty("description") String description) {
        this.lang = lang;
        this.textValue = textValue;
        this.description = description;
    }

    public String lang() {
        return this.lang;
    }

    public String textValue() {
        return this.textValue;
    }

    public String description() {
        return this.description;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DictionariesGetDictionaryValueLocale)) {
            return false;
        }
        DictionariesGetDictionaryValueLocale other = (DictionariesGetDictionaryValueLocale) obj;
        return java.util.Objects.equals(this.lang, other.lang)
                && java.util.Objects.equals(this.textValue, other.textValue)
                && java.util.Objects.equals(this.description, other.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.lang, this.textValue, this.description);
    }

    @Override
    public String toString() {
        return new StringBuilder("DictionariesGetDictionaryValueLocale[")
                .append("lang=").append(this.lang)
                .append(", textValue=").append(this.textValue)
                .append(", description=").append(this.description)
                .append(']').toString();
    }

    public void validate() {
        if (lang == null) {
            throw new IllegalArgumentException("DictionariesGetDictionaryValueLocale.lang is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String lang;
        private String textValue;
        private String description;

        public Builder lang(String value) {
            this.lang = value;
            return this;
        }

        public Builder textValue(String value) {
            this.textValue = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public DictionariesGetDictionaryValueLocale build() {
            return new DictionariesGetDictionaryValueLocale(lang, textValue, description);
        }
    }
}
