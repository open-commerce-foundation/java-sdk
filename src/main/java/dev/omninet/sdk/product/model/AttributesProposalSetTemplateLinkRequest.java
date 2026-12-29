package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposalSetTemplateLinkRequest {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("attribute_id")
    private final String attributeId;
    @JsonProperty("operationType")
    private final AttributesProposalSetTemplateLinkRequestOperationTypeValue operationType;
    @JsonProperty("category_ids")
    private final List<String> categoryIds;
    @JsonProperty("justification")
    private final String justification;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposalSetTemplateLinkRequest(@JsonProperty("request_key") String requestKey,
            @JsonProperty("attribute_id") String attributeId,
            @JsonProperty("operationType") AttributesProposalSetTemplateLinkRequestOperationTypeValue operationType,
            @JsonProperty("category_ids") List<String> categoryIds,
            @JsonProperty("justification") String justification) {
        this.requestKey = requestKey;
        this.attributeId = attributeId;
        this.operationType = operationType;
        this.categoryIds = categoryIds;
        this.justification = justification;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public String attributeId() {
        return this.attributeId;
    }

    public AttributesProposalSetTemplateLinkRequestOperationTypeValue operationType() {
        return this.operationType;
    }

    public List<String> categoryIds() {
        return this.categoryIds;
    }

    public String justification() {
        return this.justification;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposalSetTemplateLinkRequest)) {
            return false;
        }
        AttributesProposalSetTemplateLinkRequest other = (AttributesProposalSetTemplateLinkRequest) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.attributeId, other.attributeId)
                && java.util.Objects.equals(this.operationType, other.operationType)
                && java.util.Objects.equals(this.categoryIds, other.categoryIds)
                && java.util.Objects.equals(this.justification, other.justification);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.attributeId, this.operationType, this.categoryIds,
                this.justification);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposalSetTemplateLinkRequest[")
                .append("requestKey=").append(this.requestKey)
                .append(", attributeId=").append(this.attributeId)
                .append(", operationType=").append(this.operationType)
                .append(", categoryIds=").append(this.categoryIds)
                .append(", justification=").append(this.justification)
                .append(']').toString();
    }

    public void validate() {
        if (operationType == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkRequest.operationType is required");
        }

        if (categoryIds == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkRequest.categoryIds is required");
        }

        if (justification == null) {
            throw new IllegalArgumentException(
                    "AttributesProposalSetTemplateLinkRequest.justification is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String attributeId;
        private AttributesProposalSetTemplateLinkRequestOperationTypeValue operationType;
        private List<String> categoryIds;
        private String justification;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder attributeId(String value) {
            this.attributeId = value;
            return this;
        }

        public Builder operationType(AttributesProposalSetTemplateLinkRequestOperationTypeValue value) {
            this.operationType = value;
            return this;
        }

        public Builder categoryIds(List<String> value) {
            this.categoryIds = value;
            return this;
        }

        public Builder justification(String value) {
            this.justification = value;
            return this;
        }

        public AttributesProposalSetTemplateLinkRequest build() {
            return new AttributesProposalSetTemplateLinkRequest(requestKey, attributeId, operationType,
                    categoryIds, justification);
        }
    }
}
