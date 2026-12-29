package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class AttributesProposeRequest {

    @JsonProperty("request_key")
    private final String requestKey;
    @JsonProperty("attribute")
    private final AttributesProposeAttributeProposalPayload attribute;
    @JsonProperty("justification")
    private final String justification;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public AttributesProposeRequest(@JsonProperty("request_key") String requestKey,
            @JsonProperty("attribute") AttributesProposeAttributeProposalPayload attribute,
            @JsonProperty("justification") String justification) {
        this.requestKey = requestKey;
        this.attribute = attribute;
        this.justification = justification;
    }

    public String requestKey() {
        return this.requestKey;
    }

    public AttributesProposeAttributeProposalPayload attribute() {
        return this.attribute;
    }

    public String justification() {
        return this.justification;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AttributesProposeRequest)) {
            return false;
        }
        AttributesProposeRequest other = (AttributesProposeRequest) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.attribute, other.attribute)
                && java.util.Objects.equals(this.justification, other.justification);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.attribute, this.justification);
    }

    @Override
    public String toString() {
        return new StringBuilder("AttributesProposeRequest[")
                .append("requestKey=").append(this.requestKey)
                .append(", attribute=").append(this.attribute)
                .append(", justification=").append(this.justification)
                .append(']').toString();
    }

    public void validate() {
        if (attribute == null) {
            throw new IllegalArgumentException("AttributesProposeRequest.attribute is required");
        }
        if (attribute != null) {
            attribute.validate();
        }

        if (justification == null) {
            throw new IllegalArgumentException("AttributesProposeRequest.justification is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private AttributesProposeAttributeProposalPayload attribute;
        private String justification;

        public Builder requestKey(String value) {
            this.requestKey = value;
            return this;
        }

        public Builder attribute(AttributesProposeAttributeProposalPayload value) {
            this.attribute = value;
            return this;
        }

        public Builder justification(String value) {
            this.justification = value;
            return this;
        }

        public AttributesProposeRequest build() {
            return new AttributesProposeRequest(requestKey, attribute, justification);
        }
    }
}
