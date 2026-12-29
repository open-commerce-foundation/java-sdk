package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalListLegalDocument {

    @JsonProperty("url")
    private final String url;
    @JsonProperty("title")
    private final String title;
    @JsonProperty("document_type")
    private final ProductCardPhysicalListLegalDocumentDocumentTypeValue documentType;
    @JsonProperty("document_name")
    private final String documentName;
    @JsonProperty("document_number")
    private final String documentNumber;
    @JsonProperty("document_issue_date")
    private final OffsetDateTime documentIssueDate;
    @JsonProperty("document_expiry_date")
    private final OffsetDateTime documentExpiryDate;
    @JsonProperty("document_unlimited_validity")
    private final Boolean documentUnlimitedValidity;
    @JsonProperty("document_verification_link")
    private final String documentVerificationLink;
    @JsonProperty("document_country")
    private final String documentCountry;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalListLegalDocument(@JsonProperty("url") String url,
            @JsonProperty("title") String title,
            @JsonProperty("document_type") ProductCardPhysicalListLegalDocumentDocumentTypeValue documentType,
            @JsonProperty("document_name") String documentName,
            @JsonProperty("document_number") String documentNumber,
            @JsonProperty("document_issue_date") OffsetDateTime documentIssueDate,
            @JsonProperty("document_expiry_date") OffsetDateTime documentExpiryDate,
            @JsonProperty("document_unlimited_validity") Boolean documentUnlimitedValidity,
            @JsonProperty("document_verification_link") String documentVerificationLink,
            @JsonProperty("document_country") String documentCountry) {
        this.url = url;
        this.title = title;
        this.documentType = documentType;
        this.documentName = documentName;
        this.documentNumber = documentNumber;
        this.documentIssueDate = documentIssueDate;
        this.documentExpiryDate = documentExpiryDate;
        this.documentUnlimitedValidity = documentUnlimitedValidity;
        this.documentVerificationLink = documentVerificationLink;
        this.documentCountry = documentCountry;
    }

    public String url() {
        return this.url;
    }

    public String title() {
        return this.title;
    }

    public ProductCardPhysicalListLegalDocumentDocumentTypeValue documentType() {
        return this.documentType;
    }

    public String documentName() {
        return this.documentName;
    }

    public String documentNumber() {
        return this.documentNumber;
    }

    public OffsetDateTime documentIssueDate() {
        return this.documentIssueDate;
    }

    public OffsetDateTime documentExpiryDate() {
        return this.documentExpiryDate;
    }

    public Boolean documentUnlimitedValidity() {
        return this.documentUnlimitedValidity;
    }

    public String documentVerificationLink() {
        return this.documentVerificationLink;
    }

    public String documentCountry() {
        return this.documentCountry;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalListLegalDocument)) {
            return false;
        }
        ProductCardPhysicalListLegalDocument other = (ProductCardPhysicalListLegalDocument) obj;
        return java.util.Objects.equals(this.url, other.url)
                && java.util.Objects.equals(this.title, other.title)
                && java.util.Objects.equals(this.documentType, other.documentType)
                && java.util.Objects.equals(this.documentName, other.documentName)
                && java.util.Objects.equals(this.documentNumber, other.documentNumber)
                && java.util.Objects.equals(this.documentIssueDate, other.documentIssueDate)
                && java.util.Objects.equals(this.documentExpiryDate, other.documentExpiryDate)
                && java.util.Objects.equals(this.documentUnlimitedValidity, other.documentUnlimitedValidity)
                && java.util.Objects.equals(this.documentVerificationLink, other.documentVerificationLink)
                && java.util.Objects.equals(this.documentCountry, other.documentCountry);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.url, this.title, this.documentType, this.documentName,
                this.documentNumber, this.documentIssueDate, this.documentExpiryDate,
                this.documentUnlimitedValidity, this.documentVerificationLink, this.documentCountry);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalListLegalDocument[")
                .append("url=").append(this.url)
                .append(", title=").append(this.title)
                .append(", documentType=").append(this.documentType)
                .append(", documentName=").append(this.documentName)
                .append(", documentNumber=").append(this.documentNumber)
                .append(", documentIssueDate=").append(this.documentIssueDate)
                .append(", documentExpiryDate=").append(this.documentExpiryDate)
                .append(", documentUnlimitedValidity=").append(this.documentUnlimitedValidity)
                .append(", documentVerificationLink=").append(this.documentVerificationLink)
                .append(", documentCountry=").append(this.documentCountry)
                .append(']').toString();
    }

    public void validate() {
        if (url == null) {
            throw new IllegalArgumentException("ProductCardPhysicalListLegalDocument.url is required");
        }
        if (url != null && url.codePointCount(0, url.length()) < 1) {
            throw new IllegalArgumentException("url minLength 1");
        }
        if (url != null && url.codePointCount(0, url.length()) > 2000) {
            throw new IllegalArgumentException("url maxLength 2000");
        }

        if (title != null && title.codePointCount(0, title.length()) < 1) {
            throw new IllegalArgumentException("title minLength 1");
        }
        if (title != null && title.codePointCount(0, title.length()) > 2000) {
            throw new IllegalArgumentException("title maxLength 2000");
        }

        if (documentType == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalListLegalDocument.documentType is required");
        }

        if (documentVerificationLink != null
                && documentVerificationLink.codePointCount(0, documentVerificationLink.length()) < 1) {
            throw new IllegalArgumentException("documentVerificationLink minLength 1");
        }
        if (documentVerificationLink != null
                && documentVerificationLink.codePointCount(0, documentVerificationLink.length()) > 2000) {
            throw new IllegalArgumentException("documentVerificationLink maxLength 2000");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String url;
        private String title;
        private ProductCardPhysicalListLegalDocumentDocumentTypeValue documentType;
        private String documentName;
        private String documentNumber;
        private OffsetDateTime documentIssueDate;
        private OffsetDateTime documentExpiryDate;
        private Boolean documentUnlimitedValidity;
        private String documentVerificationLink;
        private String documentCountry;

        public Builder url(String value) {
            this.url = value;
            return this;
        }

        public Builder title(String value) {
            this.title = value;
            return this;
        }

        public Builder documentType(ProductCardPhysicalListLegalDocumentDocumentTypeValue value) {
            this.documentType = value;
            return this;
        }

        public Builder documentName(String value) {
            this.documentName = value;
            return this;
        }

        public Builder documentNumber(String value) {
            this.documentNumber = value;
            return this;
        }

        public Builder documentIssueDate(OffsetDateTime value) {
            this.documentIssueDate = value;
            return this;
        }

        public Builder documentExpiryDate(OffsetDateTime value) {
            this.documentExpiryDate = value;
            return this;
        }

        public Builder documentUnlimitedValidity(Boolean value) {
            this.documentUnlimitedValidity = value;
            return this;
        }

        public Builder documentVerificationLink(String value) {
            this.documentVerificationLink = value;
            return this;
        }

        public Builder documentCountry(String value) {
            this.documentCountry = value;
            return this;
        }

        public ProductCardPhysicalListLegalDocument build() {
            return new ProductCardPhysicalListLegalDocument(url, title, documentType, documentName,
                    documentNumber, documentIssueDate, documentExpiryDate, documentUnlimitedValidity,
                    documentVerificationLink, documentCountry);
        }
    }
}
