package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductArchiveUpdateResponse {

    @JsonProperty("failed")
    private final List<ProductArchiveUpdateError> failed;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductArchiveUpdateResponse(@JsonProperty("failed") List<ProductArchiveUpdateError> failed) {
        this.failed = failed;
    }

    public List<ProductArchiveUpdateError> failed() {
        return this.failed;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductArchiveUpdateResponse)) {
            return false;
        }
        ProductArchiveUpdateResponse other = (ProductArchiveUpdateResponse) obj;
        return java.util.Objects.equals(this.failed, other.failed);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.failed);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductArchiveUpdateResponse[")
                .append("failed=").append(this.failed)
                .append(']').toString();
    }

    public void validate() {
        if (failed != null) {
            for (var item2 : failed) {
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

        private List<ProductArchiveUpdateError> failed;

        public Builder failed(List<ProductArchiveUpdateError> value) {
            this.failed = value;
            return this;
        }

        public ProductArchiveUpdateResponse build() {
            return new ProductArchiveUpdateResponse(failed);
        }
    }
}
