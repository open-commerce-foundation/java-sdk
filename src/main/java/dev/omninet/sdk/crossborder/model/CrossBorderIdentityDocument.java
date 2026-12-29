package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderIdentityDocument {

    @JsonProperty("type")
    private final CrossBorderIdentityDocumentType type;
    @JsonProperty("issuing_country_code")
    private final String issuingCountryCode;
    @JsonProperty("series")
    private final String series;
    @JsonProperty("number")
    private final String number;
    @JsonProperty("issue_date")
    private final String issueDate;
    @JsonProperty("issued_by")
    private final String issuedBy;
    @JsonProperty("issuer_code")
    private final String issuerCode;
    @JsonProperty("expiry_date")
    private final String expiryDate;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderIdentityDocument(@JsonProperty("type") CrossBorderIdentityDocumentType type,
            @JsonProperty("issuing_country_code") String issuingCountryCode,
            @JsonProperty("series") String series,
            @JsonProperty("number") String number,
            @JsonProperty("issue_date") String issueDate,
            @JsonProperty("issued_by") String issuedBy,
            @JsonProperty("issuer_code") String issuerCode,
            @JsonProperty("expiry_date") String expiryDate) {
        this.type = type;
        this.issuingCountryCode = issuingCountryCode;
        this.series = series;
        this.number = number;
        this.issueDate = issueDate;
        this.issuedBy = issuedBy;
        this.issuerCode = issuerCode;
        this.expiryDate = expiryDate;
    }

    public CrossBorderIdentityDocumentType type() {
        return this.type;
    }

    public String issuingCountryCode() {
        return this.issuingCountryCode;
    }

    public String series() {
        return this.series;
    }

    public String number() {
        return this.number;
    }

    public String issueDate() {
        return this.issueDate;
    }

    public String issuedBy() {
        return this.issuedBy;
    }

    public String issuerCode() {
        return this.issuerCode;
    }

    public String expiryDate() {
        return this.expiryDate;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderIdentityDocument)) {
            return false;
        }
        CrossBorderIdentityDocument other = (CrossBorderIdentityDocument) obj;
        return java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.issuingCountryCode, other.issuingCountryCode)
                && java.util.Objects.equals(this.series, other.series)
                && java.util.Objects.equals(this.number, other.number)
                && java.util.Objects.equals(this.issueDate, other.issueDate)
                && java.util.Objects.equals(this.issuedBy, other.issuedBy)
                && java.util.Objects.equals(this.issuerCode, other.issuerCode)
                && java.util.Objects.equals(this.expiryDate, other.expiryDate);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.type, this.issuingCountryCode, this.series, this.number,
                this.issueDate, this.issuedBy, this.issuerCode, this.expiryDate);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderIdentityDocument[")
                .append("type=").append(this.type)
                .append(", issuingCountryCode=").append(this.issuingCountryCode)
                .append(", series=").append(this.series)
                .append(", number=").append(this.number)
                .append(", issueDate=").append(this.issueDate)
                .append(", issuedBy=").append(this.issuedBy)
                .append(", issuerCode=").append(this.issuerCode)
                .append(", expiryDate=").append(this.expiryDate)
                .append(']').toString();
    }

    public void validate() {
        if (type == null) {
            throw new IllegalArgumentException("CrossBorderIdentityDocument.type is required");
        }

        if (issuingCountryCode == null) {
            throw new IllegalArgumentException("CrossBorderIdentityDocument.issuingCountryCode is required");
        }
        if (issuingCountryCode != null
                && issuingCountryCode.codePointCount(0, issuingCountryCode.length()) < 2) {
            throw new IllegalArgumentException("issuingCountryCode minLength 2");
        }
        if (issuingCountryCode != null
                && issuingCountryCode.codePointCount(0, issuingCountryCode.length()) > 2) {
            throw new IllegalArgumentException("issuingCountryCode maxLength 2");
        }

        if (number == null) {
            throw new IllegalArgumentException("CrossBorderIdentityDocument.number is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private CrossBorderIdentityDocumentType type;
        private String issuingCountryCode;
        private String series;
        private String number;
        private String issueDate;
        private String issuedBy;
        private String issuerCode;
        private String expiryDate;

        public Builder type(CrossBorderIdentityDocumentType value) {
            this.type = value;
            return this;
        }

        public Builder issuingCountryCode(String value) {
            this.issuingCountryCode = value;
            return this;
        }

        public Builder series(String value) {
            this.series = value;
            return this;
        }

        public Builder number(String value) {
            this.number = value;
            return this;
        }

        public Builder issueDate(String value) {
            this.issueDate = value;
            return this;
        }

        public Builder issuedBy(String value) {
            this.issuedBy = value;
            return this;
        }

        public Builder issuerCode(String value) {
            this.issuerCode = value;
            return this;
        }

        public Builder expiryDate(String value) {
            this.expiryDate = value;
            return this;
        }

        public CrossBorderIdentityDocument build() {
            return new CrossBorderIdentityDocument(type, issuingCountryCode, series, number, issueDate,
                    issuedBy, issuerCode, expiryDate);
        }
    }
}
