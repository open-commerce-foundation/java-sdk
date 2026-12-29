package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardBlockReasonsBlockReason {

    @JsonProperty("reason")
    private final ProductCardBlockReasonsBlockReasonReasonValue reason;
    @JsonProperty("reason_comment")
    private final String reasonComment;
    @JsonProperty("reason_changed_at")
    private final OffsetDateTime reasonChangedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardBlockReasonsBlockReason(
            @JsonProperty("reason") ProductCardBlockReasonsBlockReasonReasonValue reason,
            @JsonProperty("reason_comment") String reasonComment,
            @JsonProperty("reason_changed_at") OffsetDateTime reasonChangedAt) {
        this.reason = reason;
        this.reasonComment = reasonComment;
        this.reasonChangedAt = reasonChangedAt;
    }

    public ProductCardBlockReasonsBlockReasonReasonValue reason() {
        return this.reason;
    }

    public String reasonComment() {
        return this.reasonComment;
    }

    public OffsetDateTime reasonChangedAt() {
        return this.reasonChangedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardBlockReasonsBlockReason)) {
            return false;
        }
        ProductCardBlockReasonsBlockReason other = (ProductCardBlockReasonsBlockReason) obj;
        return java.util.Objects.equals(this.reason, other.reason)
                && java.util.Objects.equals(this.reasonComment, other.reasonComment)
                && java.util.Objects.equals(this.reasonChangedAt, other.reasonChangedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.reason, this.reasonComment, this.reasonChangedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardBlockReasonsBlockReason[")
                .append("reason=").append(this.reason)
                .append(", reasonComment=").append(this.reasonComment)
                .append(", reasonChangedAt=").append(this.reasonChangedAt)
                .append(']').toString();
    }

    public void validate() {
        if (reason == null) {
            throw new IllegalArgumentException("ProductCardBlockReasonsBlockReason.reason is required");
        }

        if (reasonChangedAt == null) {
            throw new IllegalArgumentException(
                    "ProductCardBlockReasonsBlockReason.reasonChangedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private ProductCardBlockReasonsBlockReasonReasonValue reason;
        private String reasonComment;
        private OffsetDateTime reasonChangedAt;

        public Builder reason(ProductCardBlockReasonsBlockReasonReasonValue value) {
            this.reason = value;
            return this;
        }

        public Builder reasonComment(String value) {
            this.reasonComment = value;
            return this;
        }

        public Builder reasonChangedAt(OffsetDateTime value) {
            this.reasonChangedAt = value;
            return this;
        }

        public ProductCardBlockReasonsBlockReason build() {
            return new ProductCardBlockReasonsBlockReason(reason, reasonComment, reasonChangedAt);
        }
    }
}
