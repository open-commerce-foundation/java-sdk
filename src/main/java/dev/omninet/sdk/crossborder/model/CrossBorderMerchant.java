package dev.omninet.sdk.crossborder.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CrossBorderMerchant {

    @JsonProperty("merchant_id")
    private final String merchantId;
    @JsonProperty("legal_entity")
    private final CrossBorderMerchantLegalEntity legalEntity;
    @JsonProperty("contacts")
    private final List<CrossBorderMerchantContact> contacts;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CrossBorderMerchant(@JsonProperty("merchant_id") String merchantId,
            @JsonProperty("legal_entity") CrossBorderMerchantLegalEntity legalEntity,
            @JsonProperty("contacts") List<CrossBorderMerchantContact> contacts) {
        this.merchantId = merchantId;
        this.legalEntity = legalEntity;
        this.contacts = contacts;
    }

    public String merchantId() {
        return this.merchantId;
    }

    public CrossBorderMerchantLegalEntity legalEntity() {
        return this.legalEntity;
    }

    public List<CrossBorderMerchantContact> contacts() {
        return this.contacts;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CrossBorderMerchant)) {
            return false;
        }
        CrossBorderMerchant other = (CrossBorderMerchant) obj;
        return java.util.Objects.equals(this.merchantId, other.merchantId)
                && java.util.Objects.equals(this.legalEntity, other.legalEntity)
                && java.util.Objects.equals(this.contacts, other.contacts);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.merchantId, this.legalEntity, this.contacts);
    }

    @Override
    public String toString() {
        return new StringBuilder("CrossBorderMerchant[")
                .append("merchantId=").append(this.merchantId)
                .append(", legalEntity=").append(this.legalEntity)
                .append(", contacts=").append(this.contacts)
                .append(']').toString();
    }

    public void validate() {
        if (merchantId == null) {
            throw new IllegalArgumentException("CrossBorderMerchant.merchantId is required");
        }

        if (legalEntity == null) {
            throw new IllegalArgumentException("CrossBorderMerchant.legalEntity is required");
        }
        if (legalEntity != null) {
            legalEntity.validate();
        }

        if (contacts == null) {
            throw new IllegalArgumentException("CrossBorderMerchant.contacts is required");
        }
        if (contacts != null && contacts.size() < 1) {
            throw new IllegalArgumentException("contacts minItems 1");
        }
        if (contacts != null) {
            for (var item2 : contacts) {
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

        private String merchantId;
        private CrossBorderMerchantLegalEntity legalEntity;
        private List<CrossBorderMerchantContact> contacts;

        public Builder merchantId(String value) {
            this.merchantId = value;
            return this;
        }

        public Builder legalEntity(CrossBorderMerchantLegalEntity value) {
            this.legalEntity = value;
            return this;
        }

        public Builder contacts(List<CrossBorderMerchantContact> value) {
            this.contacts = value;
            return this;
        }

        public CrossBorderMerchant build() {
            return new CrossBorderMerchant(merchantId, legalEntity, contacts);
        }
    }
}
