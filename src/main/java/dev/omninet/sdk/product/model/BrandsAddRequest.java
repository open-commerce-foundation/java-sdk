package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class BrandsAddRequest {

    @JsonProperty("request_key")
    private final String requestKey;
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

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public BrandsAddRequest(@JsonProperty("request_key") String requestKey,
            @JsonProperty("brand_name") String brandName,
            @JsonProperty("brand_slug") String brandSlug,
            @JsonProperty("brand_logo_url") String brandLogoUrl,
            @JsonProperty("brand_country") String brandCountry,
            @JsonProperty("brand_website") String brandWebsite) {
        this.requestKey = requestKey;
        this.brandName = brandName;
        this.brandSlug = brandSlug;
        this.brandLogoUrl = brandLogoUrl;
        this.brandCountry = brandCountry;
        this.brandWebsite = brandWebsite;
    }

    public String requestKey() {
        return this.requestKey;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrandsAddRequest)) {
            return false;
        }
        BrandsAddRequest other = (BrandsAddRequest) obj;
        return java.util.Objects.equals(this.requestKey, other.requestKey)
                && java.util.Objects.equals(this.brandName, other.brandName)
                && java.util.Objects.equals(this.brandSlug, other.brandSlug)
                && java.util.Objects.equals(this.brandLogoUrl, other.brandLogoUrl)
                && java.util.Objects.equals(this.brandCountry, other.brandCountry)
                && java.util.Objects.equals(this.brandWebsite, other.brandWebsite);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.requestKey, this.brandName, this.brandSlug, this.brandLogoUrl,
                this.brandCountry, this.brandWebsite);
    }

    @Override
    public String toString() {
        return new StringBuilder("BrandsAddRequest[")
                .append("requestKey=").append(this.requestKey)
                .append(", brandName=").append(this.brandName)
                .append(", brandSlug=").append(this.brandSlug)
                .append(", brandLogoUrl=").append(this.brandLogoUrl)
                .append(", brandCountry=").append(this.brandCountry)
                .append(", brandWebsite=").append(this.brandWebsite)
                .append(']').toString();
    }

    public void validate() {
        if (brandName == null) {
            throw new IllegalArgumentException("BrandsAddRequest.brandName is required");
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
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String requestKey;
        private String brandName;
        private String brandSlug;
        private String brandLogoUrl;
        private String brandCountry;
        private String brandWebsite;

        public Builder requestKey(String value) {
            this.requestKey = value;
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

        public BrandsAddRequest build() {
            return new BrandsAddRequest(requestKey, brandName, brandSlug, brandLogoUrl, brandCountry,
                    brandWebsite);
        }
    }
}
