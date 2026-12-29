package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class MarketLocationListResponse {

    @JsonProperty("locations")
    private final List<MarketLocationListItem> locations;
    @JsonProperty("next_cursor")
    private final String nextCursor;
    @JsonProperty("total")
    private final Long total;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public MarketLocationListResponse(@JsonProperty("locations") List<MarketLocationListItem> locations,
            @JsonProperty("next_cursor") String nextCursor,
            @JsonProperty("total") Long total) {
        this.locations = locations;
        this.nextCursor = nextCursor;
        this.total = total;
    }

    public List<MarketLocationListItem> locations() {
        return this.locations;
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
        if (!(obj instanceof MarketLocationListResponse)) {
            return false;
        }
        MarketLocationListResponse other = (MarketLocationListResponse) obj;
        return java.util.Objects.equals(this.locations, other.locations)
                && java.util.Objects.equals(this.nextCursor, other.nextCursor)
                && java.util.Objects.equals(this.total, other.total);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.locations, this.nextCursor, this.total);
    }

    @Override
    public String toString() {
        return new StringBuilder("MarketLocationListResponse[")
                .append("locations=").append(this.locations)
                .append(", nextCursor=").append(this.nextCursor)
                .append(", total=").append(this.total)
                .append(']').toString();
    }

    public void validate() {
        if (locations == null) {
            throw new IllegalArgumentException("MarketLocationListResponse.locations is required");
        }
        if (locations != null) {
            for (var item2 : locations) {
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

        private List<MarketLocationListItem> locations;
        private String nextCursor;
        private Long total;

        public Builder locations(List<MarketLocationListItem> value) {
            this.locations = value;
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

        public MarketLocationListResponse build() {
            return new MarketLocationListResponse(locations, nextCursor, total);
        }
    }
}
