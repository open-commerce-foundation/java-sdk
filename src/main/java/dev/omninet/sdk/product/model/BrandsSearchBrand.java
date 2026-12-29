package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsSearchBrand {

    @JsonProperty("brand_id")
    private final String brandId;
    @JsonProperty("brand_name")
    private final String brandName;
    @JsonProperty("brand_slug")
    private final String brandSlug;
    @JsonProperty("brand_logo_url")
    private final String brandLogoUrl;
    @JsonProperty("brand_country")
    private final String brandCountry;
    @JsonProperty("brand_website")
    private final String brandWebsite;
    @JsonProperty("brand_disabled")
    private final Boolean brandDisabled;
    @JsonProperty("relevance")
    private final BigDecimal relevance;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsSearchBrand(@JsonProperty("brand_id") String brandId,
            @JsonProperty("brand_name") String brandName,
            @JsonProperty("brand_slug") String brandSlug,
            @JsonProperty("brand_logo_url") String brandLogoUrl,
            @JsonProperty("brand_country") String brandCountry,
            @JsonProperty("brand_website") String brandWebsite,
            @JsonProperty("brand_disabled") Boolean brandDisabled,
            @JsonProperty("relevance") BigDecimal relevance) {
        this.brandId = brandId;
        this.brandName = brandName;
        this.brandSlug = brandSlug;
        this.brandLogoUrl = brandLogoUrl;
        this.brandCountry = brandCountry;
        this.brandWebsite = brandWebsite;
        this.brandDisabled = brandDisabled;
        this.relevance = relevance;
    }

    public String brandId() {
        return this.brandId;
    }

    public String brandName() {
        return this.brandName;
    }

    public String brandSlug() {
        return this.brandSlug;
    }

    public String brandLogoUrl() {
        return this.brandLogoUrl;
    }

    public String brandCountry() {
        return this.brandCountry;
    }

    public String brandWebsite() {
        return this.brandWebsite;
    }

    public Boolean brandDisabled() {
        return this.brandDisabled;
    }

    public BigDecimal relevance() {
        return this.relevance;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrandsSearchBrand)) {
            return false;
        }
        BrandsSearchBrand other = (BrandsSearchBrand) obj;
        return java.util.Objects.equals(this.brandId, other.brandId)
                && java.util.Objects.equals(this.brandName, other.brandName)
                && java.util.Objects.equals(this.brandSlug, other.brandSlug)
                && java.util.Objects.equals(this.brandLogoUrl, other.brandLogoUrl)
                && java.util.Objects.equals(this.brandCountry, other.brandCountry)
                && java.util.Objects.equals(this.brandWebsite, other.brandWebsite)
                && java.util.Objects.equals(this.brandDisabled, other.brandDisabled)
                && java.util.Objects.equals(this.relevance, other.relevance);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.brandId, this.brandName, this.brandSlug, this.brandLogoUrl,
                this.brandCountry, this.brandWebsite, this.brandDisabled, this.relevance);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsSearchBrand[")
                .append("brandId=").append(this.brandId)
                .append(", brandName=").append(this.brandName)
                .append(", brandSlug=").append(this.brandSlug)
                .append(", brandLogoUrl=").append(this.brandLogoUrl)
                .append(", brandCountry=").append(this.brandCountry)
                .append(", brandWebsite=").append(this.brandWebsite)
                .append(", brandDisabled=").append(this.brandDisabled)
                .append(", relevance=").append(this.relevance)
                .append(']').toString();
    }

    private static final BigDecimal BOUND_0 = new BigDecimal("0");
    private static final BigDecimal BOUND_1 = new BigDecimal("1");

    public void validate() {
        if (brandId == null) {
            throw new IllegalArgumentException("BrandsSearchBrand.brandId is required");
        }

        if (brandName == null) {
            throw new IllegalArgumentException("BrandsSearchBrand.brandName is required");
        }

        if (brandSlug == null) {
            throw new IllegalArgumentException("BrandsSearchBrand.brandSlug is required");
        }

        if (brandLogoUrl != null && brandLogoUrl.codePointCount(0, brandLogoUrl.length()) < 1) {
            throw new IllegalArgumentException("brandLogoUrl minLength 1");
        }
        if (brandLogoUrl != null && brandLogoUrl.codePointCount(0, brandLogoUrl.length()) > 2000) {
            throw new IllegalArgumentException("brandLogoUrl maxLength 2000");
        }

        if (brandWebsite != null && brandWebsite.codePointCount(0, brandWebsite.length()) < 1) {
            throw new IllegalArgumentException("brandWebsite minLength 1");
        }
        if (brandWebsite != null && brandWebsite.codePointCount(0, brandWebsite.length()) > 2000) {
            throw new IllegalArgumentException("brandWebsite maxLength 2000");
        }

        if (brandDisabled == null) {
            throw new IllegalArgumentException("BrandsSearchBrand.brandDisabled is required");
        }

        if (relevance != null && relevance.compareTo(BOUND_0) < 0) {
            throw new IllegalArgumentException("relevance minimum 0");
        }
        if (relevance != null && relevance.compareTo(BOUND_1) > 0) {
            throw new IllegalArgumentException("relevance maximum 1");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String brandId;
        private String brandName;
        private String brandSlug;
        private String brandLogoUrl;
        private String brandCountry;
        private String brandWebsite;
        private Boolean brandDisabled;
        private BigDecimal relevance;

        public Builder brandId(String value) {
            this.brandId = value;
            return this;
        }

        public Builder brandName(String value) {
            this.brandName = value;
            return this;
        }

        public Builder brandSlug(String value) {
            this.brandSlug = value;
            return this;
        }

        public Builder brandLogoUrl(String value) {
            this.brandLogoUrl = value;
            return this;
        }

        public Builder brandCountry(String value) {
            this.brandCountry = value;
            return this;
        }

        public Builder brandWebsite(String value) {
            this.brandWebsite = value;
            return this;
        }

        public Builder brandDisabled(Boolean value) {
            this.brandDisabled = value;
            return this;
        }

        public Builder relevance(BigDecimal value) {
            this.relevance = value;
            return this;
        }

        public BrandsSearchBrand build() {
            return new BrandsSearchBrand(brandId, brandName, brandSlug, brandLogoUrl, brandCountry,
                    brandWebsite, brandDisabled, relevance);
        }
    }
}
