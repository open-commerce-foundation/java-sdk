package dev.omninet.sdk.onboarding.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LegalEntityBank {

    @JsonProperty("bik")
    private final String bik;
    @JsonProperty("account")
    private final String account;
    @JsonProperty("bank_name")
    private final String bankName;
    @JsonProperty("corr_account")
    private final String corrAccount;
    @JsonProperty("city")
    private final String city;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LegalEntityBank(@JsonProperty("bik") String bik,
            @JsonProperty("account") String account,
            @JsonProperty("bank_name") String bankName,
            @JsonProperty("corr_account") String corrAccount,
            @JsonProperty("city") String city) {
        this.bik = bik;
        this.account = account;
        this.bankName = bankName;
        this.corrAccount = corrAccount;
        this.city = city;
    }

    public String bik() {
        return this.bik;
    }

    public String account() {
        return this.account;
    }

    public String bankName() {
        return this.bankName;
    }

    public String corrAccount() {
        return this.corrAccount;
    }

    public String city() {
        return this.city;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegalEntityBank)) {
            return false;
        }
        LegalEntityBank other = (LegalEntityBank) obj;
        return java.util.Objects.equals(this.bik, other.bik)
                && java.util.Objects.equals(this.account, other.account)
                && java.util.Objects.equals(this.bankName, other.bankName)
                && java.util.Objects.equals(this.corrAccount, other.corrAccount)
                && java.util.Objects.equals(this.city, other.city);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.bik, this.account, this.bankName, this.corrAccount, this.city);
    }

    @Override
    public String toString() {
        return new StringBuilder("LegalEntityBank[")
                .append("bik=").append(this.bik)
                .append(", account=").append(this.account)
                .append(", bankName=").append(this.bankName)
                .append(", corrAccount=").append(this.corrAccount)
                .append(", city=").append(this.city)
                .append(']').toString();
    }

    public void validate() {
        if (bik == null) {
            throw new IllegalArgumentException("LegalEntityBank.bik is required");
        }

        if (account == null) {
            throw new IllegalArgumentException("LegalEntityBank.account is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String bik;
        private String account;
        private String bankName;
        private String corrAccount;
        private String city;

        public Builder bik(String value) {
            this.bik = value;
            return this;
        }

        public Builder account(String value) {
            this.account = value;
            return this;
        }

        public Builder bankName(String value) {
            this.bankName = value;
            return this;
        }

        public Builder corrAccount(String value) {
            this.corrAccount = value;
            return this;
        }

        public Builder city(String value) {
            this.city = value;
            return this;
        }

        public LegalEntityBank build() {
            return new LegalEntityBank(bik, account, bankName, corrAccount, city);
        }
    }
}
