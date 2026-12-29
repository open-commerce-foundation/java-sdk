package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class LocationIssue {

    @JsonProperty("code")
    private final String code;
    @JsonProperty("message")
    private final String message;
    @JsonProperty("changed_at")
    private final OffsetDateTime changedAt;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public LocationIssue(@JsonProperty("code") String code,
            @JsonProperty("message") String message,
            @JsonProperty("changed_at") OffsetDateTime changedAt) {
        this.code = code;
        this.message = message;
        this.changedAt = changedAt;
    }

    public String code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public OffsetDateTime changedAt() {
        return this.changedAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationIssue)) {
            return false;
        }
        LocationIssue other = (LocationIssue) obj;
        return java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.message, other.message)
                && java.util.Objects.equals(this.changedAt, other.changedAt);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.code, this.message, this.changedAt);
    }

    @Override
    public String toString() {
        return new StringBuilder("LocationIssue[")
                .append("code=").append(this.code)
                .append(", message=").append(this.message)
                .append(", changedAt=").append(this.changedAt)
                .append(']').toString();
    }

    public void validate() {
        if (code == null) {
            throw new IllegalArgumentException("LocationIssue.code is required");
        }

        if (message == null) {
            throw new IllegalArgumentException("LocationIssue.message is required");
        }

        if (changedAt == null) {
            throw new IllegalArgumentException("LocationIssue.changedAt is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String code;
        private String message;
        private OffsetDateTime changedAt;

        public Builder code(String value) {
            this.code = value;
            return this;
        }

        public Builder message(String value) {
            this.message = value;
            return this;
        }

        public Builder changedAt(OffsetDateTime value) {
            this.changedAt = value;
            return this;
        }

        public LocationIssue build() {
            return new LocationIssue(code, message, changedAt);
        }
    }
}
