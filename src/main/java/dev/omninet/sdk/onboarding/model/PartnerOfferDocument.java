package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PartnerOfferDocument {

    @JsonProperty("market")
    private final String market;
    @JsonProperty("document_id")
    private final String documentId;
    @JsonProperty("type")
    private final PartnerOfferDocumentType type;
    @JsonProperty("version")
    private final String version;
    @JsonProperty("title")
    private final String title;
    @JsonProperty("content_url")
    private final String contentUrl;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PartnerOfferDocument(@JsonProperty("market") String market,
            @JsonProperty("document_id") String documentId,
            @JsonProperty("type") PartnerOfferDocumentType type,
            @JsonProperty("version") String version,
            @JsonProperty("title") String title,
            @JsonProperty("content_url") String contentUrl) {
        this.market = market;
        this.documentId = documentId;
        this.type = type;
        this.version = version;
        this.title = title;
        this.contentUrl = contentUrl;
    }

    public String market() {
        return this.market;
    }

    public String documentId() {
        return this.documentId;
    }

    public PartnerOfferDocumentType type() {
        return this.type;
    }

    public String version() {
        return this.version;
    }

    public String title() {
        return this.title;
    }

    public String contentUrl() {
        return this.contentUrl;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartnerOfferDocument)) {
            return false;
        }
        PartnerOfferDocument other = (PartnerOfferDocument) obj;
        return java.util.Objects.equals(this.market, other.market)
                && java.util.Objects.equals(this.documentId, other.documentId)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.version, other.version)
                && java.util.Objects.equals(this.title, other.title)
                && java.util.Objects.equals(this.contentUrl, other.contentUrl);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.market, this.documentId, this.type, this.version, this.title,
                this.contentUrl);
    }

    @Override
    public String toString() {
        return new StringBuilder("PartnerOfferDocument[")
                .append("market=").append(this.market)
                .append(", documentId=").append(this.documentId)
                .append(", type=").append(this.type)
                .append(", version=").append(this.version)
                .append(", title=").append(this.title)
                .append(", contentUrl=").append(this.contentUrl)
                .append(']').toString();
    }

    public void validate() {
        if (documentId == null) {
            throw new IllegalArgumentException("PartnerOfferDocument.documentId is required");
        }

        if (type == null) {
            throw new IllegalArgumentException("PartnerOfferDocument.type is required");
        }

        if (version == null) {
            throw new IllegalArgumentException("PartnerOfferDocument.version is required");
        }

        if (title == null) {
            throw new IllegalArgumentException("PartnerOfferDocument.title is required");
        }

        if (contentUrl == null) {
            throw new IllegalArgumentException("PartnerOfferDocument.contentUrl is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String market;
        private String documentId;
        private PartnerOfferDocumentType type;
        private String version;
        private String title;
        private String contentUrl;

        public Builder market(String value) {
            this.market = value;
            return this;
        }

        public Builder documentId(String value) {
            this.documentId = value;
            return this;
        }

        public Builder type(PartnerOfferDocumentType value) {
            this.type = value;
            return this;
        }

        public Builder version(String value) {
            this.version = value;
            return this;
        }

        public Builder title(String value) {
            this.title = value;
            return this;
        }

        public Builder contentUrl(String value) {
            this.contentUrl = value;
            return this;
        }

        public PartnerOfferDocument build() {
            return new PartnerOfferDocument(market, documentId, type, version, title, contentUrl);
        }
    }
}
