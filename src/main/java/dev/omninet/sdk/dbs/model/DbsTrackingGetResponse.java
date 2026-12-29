package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class DbsTrackingGetResponse {

    @JsonProperty("trackings")
    private final List<DbsTrackingGetItem> trackings;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public DbsTrackingGetResponse(@JsonProperty("trackings") List<DbsTrackingGetItem> trackings) {
        this.trackings = trackings;
    }

    public List<DbsTrackingGetItem> trackings() {
        return this.trackings;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DbsTrackingGetResponse)) {
            return false;
        }
        DbsTrackingGetResponse other = (DbsTrackingGetResponse) obj;
        return java.util.Objects.equals(this.trackings, other.trackings);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.trackings);
    }

    @Override
    public String toString() {
        return new StringBuilder("DbsTrackingGetResponse[")
                .append("trackings=").append(this.trackings)
                .append(']').toString();
    }

    public void validate() {
        if (trackings == null) {
            throw new IllegalArgumentException("DbsTrackingGetResponse.trackings is required");
        }
        if (trackings != null) {
            for (var item2 : trackings) {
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

        private List<DbsTrackingGetItem> trackings;

        public Builder trackings(List<DbsTrackingGetItem> value) {
            this.trackings = value;
            return this;
        }

        public DbsTrackingGetResponse build() {
            return new DbsTrackingGetResponse(trackings);
        }
    }
}
