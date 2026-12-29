package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CancelReasonListItem {

    @JsonProperty("code")
    private final String code;
    @JsonProperty("title")
    private final String title;
    @JsonProperty("description")
    private final String description;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CancelReasonListItem(@JsonProperty("code") String code,
            @JsonProperty("title") String title,
            @JsonProperty("description") String description) {
        this.code = code;
        this.title = title;
        this.description = description;
    }

    public String code() {
        return this.code;
    }

    public String title() {
        return this.title;
    }

    public String description() {
        return this.description;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CancelReasonListItem)) {
            return false;
        }
        CancelReasonListItem other = (CancelReasonListItem) obj;
        return java.util.Objects.equals(this.code, other.code)
                && java.util.Objects.equals(this.title, other.title)
                && java.util.Objects.equals(this.description, other.description);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.code, this.title, this.description);
    }

    @Override
    public String toString() {
        return new StringBuilder("CancelReasonListItem[")
                .append("code=").append(this.code)
                .append(", title=").append(this.title)
                .append(", description=").append(this.description)
                .append(']').toString();
    }

    public void validate() {
        if (code == null) {
            throw new IllegalArgumentException("CancelReasonListItem.code is required");
        }

        if (title == null) {
            throw new IllegalArgumentException("CancelReasonListItem.title is required");
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String code;
        private String title;
        private String description;

        public Builder code(String value) {
            this.code = value;
            return this;
        }

        public Builder title(String value) {
            this.title = value;
            return this;
        }

        public Builder description(String value) {
            this.description = value;
            return this;
        }

        public CancelReasonListItem build() {
            return new CancelReasonListItem(code, title, description);
        }
    }
}
