package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CategoriesTreeRequest {

    @JsonProperty("lang")
    private final String lang;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CategoriesTreeRequest(@JsonProperty("lang") String lang) {
        this.lang = lang;
    }

    public String lang() {
        return this.lang;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoriesTreeRequest)) {
            return false;
        }
        CategoriesTreeRequest other = (CategoriesTreeRequest) obj;
        return java.util.Objects.equals(this.lang, other.lang);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.lang);
    }

    @Override
    public String toString() {
        return new StringBuilder("CategoriesTreeRequest[")
                .append("lang=").append(this.lang)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String lang;

        public Builder lang(String value) {
            this.lang = value;
            return this;
        }

        public CategoriesTreeRequest build() {
            return new CategoriesTreeRequest(lang);
        }
    }
}
