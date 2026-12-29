package dev.omninet.sdk.fbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class OrdersFbsWarehousePassCreateResponse {

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrdersFbsWarehousePassCreateResponse() {

    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrdersFbsWarehousePassCreateResponse)) {
            return false;
        }
        OrdersFbsWarehousePassCreateResponse other = (OrdersFbsWarehousePassCreateResponse) obj;
        return true;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash();
    }

    @Override
    public String toString() {
        return new StringBuilder("OrdersFbsWarehousePassCreateResponse[")
                .append(']').toString();
    }

    public void validate() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        public OrdersFbsWarehousePassCreateResponse build() {
            return new OrdersFbsWarehousePassCreateResponse();
        }
    }
}
