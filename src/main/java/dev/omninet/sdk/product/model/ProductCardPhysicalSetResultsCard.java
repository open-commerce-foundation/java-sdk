package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetResultsCard {

    @JsonProperty("seller_sku_id")
    private final String sellerSkuId;
    @JsonProperty("showcase_sku_id")
    private final String showcaseSkuId;
    @JsonProperty("card_processing_status")
    private final ProductCardPhysicalSetResultsCardCardProcessingStatusValue cardProcessingStatus;
    @JsonProperty("card_errors")
    private final List<ProductCardPhysicalSetResultsCardError> cardErrors;
    @JsonProperty("card")
    private final ProductCardPhysicalSetProductCardItem card;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetResultsCard(@JsonProperty("seller_sku_id") String sellerSkuId,
            @JsonProperty("showcase_sku_id") String showcaseSkuId,
            @JsonProperty("card_processing_status") ProductCardPhysicalSetResultsCardCardProcessingStatusValue cardProcessingStatus,
            @JsonProperty("card_errors") List<ProductCardPhysicalSetResultsCardError> cardErrors,
            @JsonProperty("card") ProductCardPhysicalSetProductCardItem card) {
        this.sellerSkuId = sellerSkuId;
        this.showcaseSkuId = showcaseSkuId;
        this.cardProcessingStatus = cardProcessingStatus;
        this.cardErrors = cardErrors;
        this.card = card;
    }

    public String sellerSkuId() {
        return this.sellerSkuId;
    }

    public String showcaseSkuId() {
        return this.showcaseSkuId;
    }

    public ProductCardPhysicalSetResultsCardCardProcessingStatusValue cardProcessingStatus() {
        return this.cardProcessingStatus;
    }

    public List<ProductCardPhysicalSetResultsCardError> cardErrors() {
        return this.cardErrors;
    }

    public ProductCardPhysicalSetProductCardItem card() {
        return this.card;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetResultsCard)) {
            return false;
        }
        ProductCardPhysicalSetResultsCard other = (ProductCardPhysicalSetResultsCard) obj;
        return java.util.Objects.equals(this.sellerSkuId, other.sellerSkuId)
                && java.util.Objects.equals(this.showcaseSkuId, other.showcaseSkuId)
                && java.util.Objects.equals(this.cardProcessingStatus, other.cardProcessingStatus)
                && java.util.Objects.equals(this.cardErrors, other.cardErrors)
                && java.util.Objects.equals(this.card, other.card);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.sellerSkuId, this.showcaseSkuId, this.cardProcessingStatus,
                this.cardErrors, this.card);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetResultsCard[")
                .append("sellerSkuId=").append(this.sellerSkuId)
                .append(", showcaseSkuId=").append(this.showcaseSkuId)
                .append(", cardProcessingStatus=").append(this.cardProcessingStatus)
                .append(", cardErrors=").append(this.cardErrors)
                .append(", card=").append(this.card)
                .append(']').toString();
    }

    public void validate() {
        if (sellerSkuId == null) {
            throw new IllegalArgumentException("ProductCardPhysicalSetResultsCard.sellerSkuId is required");
        }

        if (cardProcessingStatus == null) {
            throw new IllegalArgumentException(
                    "ProductCardPhysicalSetResultsCard.cardProcessingStatus is required");
        }

        if (cardErrors != null) {
            for (var item2 : cardErrors) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (card != null) {
            card.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String sellerSkuId;
        private String showcaseSkuId;
        private ProductCardPhysicalSetResultsCardCardProcessingStatusValue cardProcessingStatus;
        private List<ProductCardPhysicalSetResultsCardError> cardErrors;
        private ProductCardPhysicalSetProductCardItem card;

        public Builder sellerSkuId(String value) {
            this.sellerSkuId = value;
            return this;
        }

        public Builder showcaseSkuId(String value) {
            this.showcaseSkuId = value;
            return this;
        }

        public Builder cardProcessingStatus(
                ProductCardPhysicalSetResultsCardCardProcessingStatusValue value) {
            this.cardProcessingStatus = value;
            return this;
        }

        public Builder cardErrors(List<ProductCardPhysicalSetResultsCardError> value) {
            this.cardErrors = value;
            return this;
        }

        public Builder card(ProductCardPhysicalSetProductCardItem value) {
            this.card = value;
            return this;
        }

        public ProductCardPhysicalSetResultsCard build() {
            return new ProductCardPhysicalSetResultsCard(sellerSkuId, showcaseSkuId, cardProcessingStatus,
                    cardErrors, card);
        }
    }
}
