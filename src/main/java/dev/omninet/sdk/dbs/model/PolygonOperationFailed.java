package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class PolygonOperationFailed {

    @JsonProperty("polygon_id")
    private final String polygonId;
    @JsonProperty("error_message")
    private final String errorMessage;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public PolygonOperationFailed(@JsonProperty("polygon_id") String polygonId,
            @JsonProperty("error_message") String errorMessage) {
        this.polygonId = polygonId;
        this.errorMessage = errorMessage;
    }

    public String polygonId() {
        return this.polygonId;
    }

    public String errorMessage() {
        return this.errorMessage;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PolygonOperationFailed)) {
            return false;
        }
        PolygonOperationFailed other = (PolygonOperationFailed) obj;
        return java.util.Objects.equals(this.polygonId, other.polygonId)
                && java.util.Objects.equals(this.errorMessage, other.errorMessage);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.polygonId, this.errorMessage);
    }

    @Override
    public String toString() {
        return new StringBuilder("PolygonOperationFailed[")
                .append("polygonId=").append(this.polygonId)
                .append(", errorMessage=").append(this.errorMessage)
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String polygonId;
        private String errorMessage;

        public Builder polygonId(String value) {
            this.polygonId = value;
            return this;
        }

        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        public PolygonOperationFailed build() {
            return new PolygonOperationFailed(polygonId, errorMessage);
        }
    }
}
