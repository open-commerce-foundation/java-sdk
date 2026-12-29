package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CommonFilledAttributeValueInputLocale {

    @JsonProperty("lang")
    private final String lang;
    @JsonProperty("text")
    private final String text;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CommonFilledAttributeValueInputLocale(@JsonProperty("lang") String lang,
            @JsonProperty("text") String text) {
        this.lang = lang;
        this.text = text;
    }

    public String lang() {
        return this.lang;
    }

    public String text() {
        return this.text;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonFilledAttributeValueInputLocale)) {
            return false;
        }
        CommonFilledAttributeValueInputLocale other = (CommonFilledAttributeValueInputLocale) obj;
        return java.util.Objects.equals(this.lang, other.lang)
                && java.util.Objects.equals(this.text, other.text);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.lang, this.text);
    }

    @Override
    public String toString() {
        return new StringBuilder("CommonFilledAttributeValueInputLocale[")
                .append("lang=").append(this.lang)
                .append(", text=").append(this.text)
                .append(']').toString();
    }

    public void validate() {
        if (lang == null) {
            throw new IllegalArgumentException("CommonFilledAttributeValueInputLocale.lang is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String lang;
        private String text;

        public Builder lang(String value) {
            this.lang = value;
            return this;
        }

        public Builder text(String value) {
            this.text = value;
            return this;
        }

        public CommonFilledAttributeValueInputLocale build() {
            return new CommonFilledAttributeValueInputLocale(lang, text);
        }
    }
}
