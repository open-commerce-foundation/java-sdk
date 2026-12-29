package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class OrdersFbsShipmentFbsStatusUpdateResponse {

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsShipmentFbsStatusUpdateResponse() {

    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsShipmentFbsStatusUpdateResponse)) {
            return false;
        }
        OrdersFbsShipmentFbsStatusUpdateResponse other = (OrdersFbsShipmentFbsStatusUpdateResponse) obj;
        return true;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash();
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsShipmentFbsStatusUpdateResponse[")
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        public OrdersFbsShipmentFbsStatusUpdateResponse build() {
            return new OrdersFbsShipmentFbsStatusUpdateResponse();
        }
    }
}
