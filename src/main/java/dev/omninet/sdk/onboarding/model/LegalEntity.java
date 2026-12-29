package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LegalEntity {

    @JsonProperty("inn")
    private final String inn;
    @JsonProperty("tax_system")
    private final LegalEntityTaxSystem taxSystem;
    @JsonProperty("bank")
    private final LegalEntityBank bank;
    @JsonProperty("signer")
    private final LegalEntitySigner signer;
    @JsonProperty("type")
    private final LegalEntityType type;
    @JsonProperty("legal_form")
    private final String legalForm;
    @JsonProperty("kpp")
    private final String kpp;
    @JsonProperty("ogrn")
    private final String ogrn;
    @JsonProperty("name_short")
    private final String nameShort;
    @JsonProperty("name_full")
    private final String nameFull;
    @JsonProperty("legal_address")
    private final String legalAddress;
    @JsonProperty("actual_address")
    private final String actualAddress;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LegalEntity(@JsonProperty("inn") String inn,
            @JsonProperty("tax_system") LegalEntityTaxSystem taxSystem,
            @JsonProperty("bank") LegalEntityBank bank,
            @JsonProperty("signer") LegalEntitySigner signer,
            @JsonProperty("type") LegalEntityType type,
            @JsonProperty("legal_form") String legalForm,
            @JsonProperty("kpp") String kpp,
            @JsonProperty("ogrn") String ogrn,
            @JsonProperty("name_short") String nameShort,
            @JsonProperty("name_full") String nameFull,
            @JsonProperty("legal_address") String legalAddress,
            @JsonProperty("actual_address") String actualAddress) {
        this.inn = inn;
        this.taxSystem = taxSystem;
        this.bank = bank;
        this.signer = signer;
        this.type = type;
        this.legalForm = legalForm;
        this.kpp = kpp;
        this.ogrn = ogrn;
        this.nameShort = nameShort;
        this.nameFull = nameFull;
        this.legalAddress = legalAddress;
        this.actualAddress = actualAddress;
    }

    public String inn() {
        return this.inn;
    }

    public LegalEntityTaxSystem taxSystem() {
        return this.taxSystem;
    }

    public LegalEntityBank bank() {
        return this.bank;
    }

    public LegalEntitySigner signer() {
        return this.signer;
    }

    public LegalEntityType type() {
        return this.type;
    }

    public String legalForm() {
        return this.legalForm;
    }

    public String kpp() {
        return this.kpp;
    }

    public String ogrn() {
        return this.ogrn;
    }

    public String nameShort() {
        return this.nameShort;
    }

    public String nameFull() {
        return this.nameFull;
    }

    public String legalAddress() {
        return this.legalAddress;
    }

    public String actualAddress() {
        return this.actualAddress;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegalEntity)) {
            return false;
        }
        LegalEntity other = (LegalEntity) obj;
        return java.util.Objects.equals(this.inn, other.inn)
                && java.util.Objects.equals(this.taxSystem, other.taxSystem)
                && java.util.Objects.equals(this.bank, other.bank)
                && java.util.Objects.equals(this.signer, other.signer)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.legalForm, other.legalForm)
                && java.util.Objects.equals(this.kpp, other.kpp)
                && java.util.Objects.equals(this.ogrn, other.ogrn)
                && java.util.Objects.equals(this.nameShort, other.nameShort)
                && java.util.Objects.equals(this.nameFull, other.nameFull)
                && java.util.Objects.equals(this.legalAddress, other.legalAddress)
                && java.util.Objects.equals(this.actualAddress, other.actualAddress);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.inn, this.taxSystem, this.bank, this.signer, this.type,
                this.legalForm, this.kpp, this.ogrn, this.nameShort, this.nameFull, this.legalAddress,
                this.actualAddress);
    }

    @Override
    public String toString() {
        return new StringBuilder("LegalEntity[")
                .append("inn=").append(this.inn)
                .append(", taxSystem=").append(this.taxSystem)
                .append(", bank=").append(this.bank)
                .append(", signer=").append(this.signer)
                .append(", type=").append(this.type)
                .append(", legalForm=").append(this.legalForm)
                .append(", kpp=").append(this.kpp)
                .append(", ogrn=").append(this.ogrn)
                .append(", nameShort=").append(this.nameShort)
                .append(", nameFull=").append(this.nameFull)
                .append(", legalAddress=").append(this.legalAddress)
                .append(", actualAddress=").append(this.actualAddress)
                .append(']').toString();
    }

    public void validate() {
        if (inn == null) {
            throw new IllegalArgumentException("LegalEntity.inn is required");
        }

        if (taxSystem == null) {
            throw new IllegalArgumentException("LegalEntity.taxSystem is required");
        }

        if (bank == null) {
            throw new IllegalArgumentException("LegalEntity.bank is required");
        }
        if (bank != null) {
            bank.validate();
        }

        if (signer == null) {
            throw new IllegalArgumentException("LegalEntity.signer is required");
        }
        if (signer != null) {
            signer.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String inn;
        private LegalEntityTaxSystem taxSystem;
        private LegalEntityBank bank;
        private LegalEntitySigner signer;
        private LegalEntityType type;
        private String legalForm;
        private String kpp;
        private String ogrn;
        private String nameShort;
        private String nameFull;
        private String legalAddress;
        private String actualAddress;

        public Builder inn(String value) {
            this.inn = value;
            return this;
        }

        public Builder taxSystem(LegalEntityTaxSystem value) {
            this.taxSystem = value;
            return this;
        }

        public Builder bank(LegalEntityBank value) {
            this.bank = value;
            return this;
        }

        public Builder signer(LegalEntitySigner value) {
            this.signer = value;
            return this;
        }

        public Builder type(LegalEntityType value) {
            this.type = value;
            return this;
        }

        public Builder legalForm(String value) {
            this.legalForm = value;
            return this;
        }

        public Builder kpp(String value) {
            this.kpp = value;
            return this;
        }

        public Builder ogrn(String value) {
            this.ogrn = value;
            return this;
        }

        public Builder nameShort(String value) {
            this.nameShort = value;
            return this;
        }

        public Builder nameFull(String value) {
            this.nameFull = value;
            return this;
        }

        public Builder legalAddress(String value) {
            this.legalAddress = value;
            return this;
        }

        public Builder actualAddress(String value) {
            this.actualAddress = value;
            return this;
        }

        public LegalEntity build() {
            return new LegalEntity(inn, taxSystem, bank, signer, type, legalForm, kpp, ogrn, nameShort,
                    nameFull, legalAddress, actualAddress);
        }
    }
}
