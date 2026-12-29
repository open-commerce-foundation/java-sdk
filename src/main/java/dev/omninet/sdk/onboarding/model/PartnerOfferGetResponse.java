package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerOfferGetResponse {

    @JsonProperty("documents")
    private final List<PartnerOfferDocument> documents;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerOfferGetResponse(@JsonProperty("documents") List<PartnerOfferDocument> documents) {
        this.documents = documents;
    }

    public List<PartnerOfferDocument> documents() {
        return this.documents;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerOfferGetResponse)) {
            return false;
        }
        PartnerOfferGetResponse other = (PartnerOfferGetResponse) obj;
        return java.util.Objects.equals(this.documents, other.documents);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.documents);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerOfferGetResponse[")
                .append("documents=").append(this.documents)
                .append(']').toString();
    }

    public void validate() {
        if (documents != null) {
            for (var item2 : documents) {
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

        private List<PartnerOfferDocument> documents;

        public Builder documents(List<PartnerOfferDocument> value) {
            this.documents = value;
            return this;
        }

        public PartnerOfferGetResponse build() {
            return new PartnerOfferGetResponse(documents);
        }
    }
}
