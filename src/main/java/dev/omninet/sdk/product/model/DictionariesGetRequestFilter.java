package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DictionariesGetRequestFilter {

    @JsonProperty("dictionary_id")
    private final String dictionaryId;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DictionariesGetRequestFilter(@JsonProperty("dictionary_id") String dictionaryId) {
        this.dictionaryId = dictionaryId;
    }

    public String dictionaryId() {
        return this.dictionaryId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DictionariesGetRequestFilter)) {
            return false;
        }
        DictionariesGetRequestFilter other = (DictionariesGetRequestFilter) obj;
        return java.util.Objects.equals(this.dictionaryId, other.dictionaryId);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.dictionaryId);
    }

    @Override
    public String toString() {
        return new StringBuilder("DictionariesGetRequestFilter[")
                .append("dictionaryId=").append(this.dictionaryId)
                .append(']').toString();
    }

    public void validate() {
        if (dictionaryId == null) {
            throw new IllegalArgumentException("DictionariesGetRequestFilter.dictionaryId is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String dictionaryId;

        public Builder dictionaryId(String value) {
            this.dictionaryId = value;
            return this;
        }

        public DictionariesGetRequestFilter build() {
            return new DictionariesGetRequestFilter(dictionaryId);
        }
    }
}
