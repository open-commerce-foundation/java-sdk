package dev.omninet.sdk.dbs.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class OrderUpdGetResponse {

    @JsonProperty("documents")
    private final List<OrderUpdDocument> documents;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public OrderUpdGetResponse(@JsonProperty("documents") List<OrderUpdDocument> documents) {
        this.documents = documents;
    }

    public List<OrderUpdDocument> documents() {
        return this.documents;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderUpdGetResponse)) {
            return false;
        }
        OrderUpdGetResponse other = (OrderUpdGetResponse) obj;
        return java.util.Objects.equals(this.documents, other.documents);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.documents);
    }

    @Override
    public String toString() {
        return new StringBuilder("OrderUpdGetResponse[")
                .append("documents=").append(this.documents)
                .append(']').toString();
    }

    public void validate() {
        if (documents == null) {
            throw new IllegalArgumentException("OrderUpdGetResponse.documents is required");
        }
        if (documents != null) {
            for (var item2 : documents) {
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

        private List<OrderUpdDocument> documents;

        public Builder documents(List<OrderUpdDocument> value) {
            this.documents = value;
            return this;
        }

        public OrderUpdGetResponse build() {
            return new OrderUpdGetResponse(documents);
        }
    }
}
