package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class CancellationListResponse {

    @JsonProperty("cancellations")
    private final List<CancellationListItem> cancellations;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CancellationListResponse(@JsonProperty("cancellations") List<CancellationListItem> cancellations,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.cancellations = cancellations;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<CancellationListItem> cancellations() {
        return this.cancellations;
    }

    public String nextCursor() {
        return this.nextCursor;
    }

    public Long total() {
        return this.total;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CancellationListResponse)) {
            return false;
        }
        CancellationListResponse other = (CancellationListResponse) obj;
        return java.util.Objects.equals(this.cancellations, other.cancellations)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.cancellations, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("CancellationListResponse[")
                .append("cancellations=").append(this.cancellations)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (cancellations != null) {
            for (var item2 : cancellations) {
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

        private List<CancellationListItem> cancellations;
        private String nextCursor;
        private Long total;

        public Builder cancellations(List<CancellationListItem> value) {
            this.cancellations = value;
            return this;
        }

        public Builder nextCursor(String value) {
            this.nextCursor = value;
            return this;
        }

        public Builder total(Long value) {
            this.total = value;
            return this;
        }

        public CancellationListResponse build() {
            return new CancellationListResponse(cancellations, nextCursor, total);
        }
    }
}
