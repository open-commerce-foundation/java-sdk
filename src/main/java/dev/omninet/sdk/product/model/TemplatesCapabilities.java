package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class TemplatesCapabilities {

    @JsonProperty("batch_get")
    private final Boolean batchGet;
    @JsonProperty("max_batch_size")
    private final Long maxBatchSize;
    @JsonProperty("multilanguage")
    private final Boolean multilanguage;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public TemplatesCapabilities(@JsonProperty("batch_get") Boolean batchGet,
            @JsonProperty("max_batch_size") Long maxBatchSize,
            @JsonProperty("multilanguage") Boolean multilanguage) {
        this.batchGet = batchGet;
        this.maxBatchSize = maxBatchSize;
        this.multilanguage = multilanguage;
    }

    public Boolean batchGet() {
        return this.batchGet;
    }

    public Long maxBatchSize() {
        return this.maxBatchSize;
    }

    public Boolean multilanguage() {
        return this.multilanguage;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplatesCapabilities)) {
            return false;
        }
        TemplatesCapabilities other = (TemplatesCapabilities) obj;
        return java.util.Objects.equals(this.batchGet, other.batchGet)
                && java.util.Objects.equals(this.maxBatchSize, other.maxBatchSize)
                && java.util.Objects.equals(this.multilanguage, other.multilanguage);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.batchGet, this.maxBatchSize, this.multilanguage);
    }

    @Override
    public String toString() {
        return new StringBuilder("TemplatesCapabilities[")
                .append("batchGet=").append(this.batchGet)
                .append(", maxBatchSize=").append(this.maxBatchSize)
                .append(", multilanguage=").append(this.multilanguage)
                .append(']').toString();
    }

    public void validate() {
        if (batchGet == null) {
            throw new IllegalArgumentException("TemplatesCapabilities.batchGet is required");
        }

        if (multilanguage == null) {
            throw new IllegalArgumentException("TemplatesCapabilities.multilanguage is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean batchGet;
        private Long maxBatchSize;
        private Boolean multilanguage;

        public Builder batchGet(Boolean value) {
            this.batchGet = value;
            return this;
        }

        public Builder maxBatchSize(Long value) {
            this.maxBatchSize = value;
            return this;
        }

        public Builder multilanguage(Boolean value) {
            this.multilanguage = value;
            return this;
        }

        public TemplatesCapabilities build() {
            return new TemplatesCapabilities(batchGet, maxBatchSize, multilanguage);
        }
    }
}
