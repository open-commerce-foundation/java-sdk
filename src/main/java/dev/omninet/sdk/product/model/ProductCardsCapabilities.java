package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardsCapabilities {

    @JsonProperty("multilanguage")
    private final Boolean multilanguage;
    @JsonProperty("union_enabled")
    private final Boolean unionEnabled;
    @JsonProperty("union_attibutes_max_count")
    private final Long unionAttibutesMaxCount;
    @JsonProperty("union_sku_in_spu_migration_mode")
    private final ProductCardsCapabilitiesUnionSkuInSpuMigrationMode unionSkuInSpuMigrationMode;
    @JsonProperty("sample_items")
    private final Boolean sampleItems;
    @JsonProperty("set_max_cards_count")
    private final Long setMaxCardsCount;
    @JsonProperty("set_max_http_request_bytes")
    private final Long setMaxHttpRequestBytes;
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("set_request_limits")
    private final List<ProductCardsCapabilitiesRequestLimit> setRequestLimits;
    @JsonProperty("unsupported_field_reaction")
    private final ProductCardsCapabilitiesExtraParamReaction unsupportedFieldReaction;
    @JsonProperty("extra_attribute_template_reaction")
    private final ProductCardsCapabilitiesExtraAttributeTemplateReaction extraAttributeTemplateReaction;
    @JsonProperty("succeeded_partially_mode")
    private final ProductCardsCapabilitiesSucceededPartiallyMode succeededPartiallyMode;
    @JsonProperty("max_wh_barcodes_per_card")
    private final Long maxWhBarcodesPerCard;
    @JsonProperty("max_images_per_card")
    private final Long maxImagesPerCard;
    @JsonProperty("max_videos_per_card")
    private final Long maxVideosPerCard;
    @JsonProperty("max_legal_documents_per_card")
    private final Long maxLegalDocumentsPerCard;
    @JsonProperty("max_manuals_per_card")
    private final Long maxManualsPerCard;
    @JsonProperty("supported_image_formats")
    private final List<String> supportedImageFormats;
    @JsonProperty("supported_video_formats")
    private final List<String> supportedVideoFormats;
    @JsonProperty("supported_legal_documents_formats")
    private final List<String> supportedLegalDocumentsFormats;
    @JsonProperty("supported_manual_formats")
    private final List<String> supportedManualFormats;
    @JsonProperty("max_image_size_bytes")
    private final Long maxImageSizeBytes;
    @JsonProperty("max_video_size_bytes")
    private final Long maxVideoSizeBytes;
    @JsonProperty("max_legal_document_size_bytes")
    private final Long maxLegalDocumentSizeBytes;
    @JsonProperty("max_manual_size_bytes")
    private final Long maxManualSizeBytes;
    @JsonProperty("required_fields")
    private final ProductCardsCapabilitiesRequiredFields requiredFields;
    @JsonProperty("unsupported_fields")
    private final ProductCardsCapabilitiesUnsupportedFields unsupportedFields;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardsCapabilities(@JsonProperty("multilanguage") Boolean multilanguage,
            @JsonProperty("union_enabled") Boolean unionEnabled,
            @JsonProperty("union_attibutes_max_count") Long unionAttibutesMaxCount,
            @JsonProperty("union_sku_in_spu_migration_mode") ProductCardsCapabilitiesUnionSkuInSpuMigrationMode unionSkuInSpuMigrationMode,
            @JsonProperty("sample_items") Boolean sampleItems,
            @JsonProperty("set_max_cards_count") Long setMaxCardsCount,
            @JsonProperty("set_max_http_request_bytes") Long setMaxHttpRequestBytes,
            @JsonProperty("set_request_limits") List<ProductCardsCapabilitiesRequestLimit> setRequestLimits,
            @JsonProperty("unsupported_field_reaction") ProductCardsCapabilitiesExtraParamReaction unsupportedFieldReaction,
            @JsonProperty("extra_attribute_template_reaction") ProductCardsCapabilitiesExtraAttributeTemplateReaction extraAttributeTemplateReaction,
            @JsonProperty("succeeded_partially_mode") ProductCardsCapabilitiesSucceededPartiallyMode succeededPartiallyMode,
            @JsonProperty("max_wh_barcodes_per_card") Long maxWhBarcodesPerCard,
            @JsonProperty("max_images_per_card") Long maxImagesPerCard,
            @JsonProperty("max_videos_per_card") Long maxVideosPerCard,
            @JsonProperty("max_legal_documents_per_card") Long maxLegalDocumentsPerCard,
            @JsonProperty("max_manuals_per_card") Long maxManualsPerCard,
            @JsonProperty("supported_image_formats") List<String> supportedImageFormats,
            @JsonProperty("supported_video_formats") List<String> supportedVideoFormats,
            @JsonProperty("supported_legal_documents_formats") List<String> supportedLegalDocumentsFormats,
            @JsonProperty("supported_manual_formats") List<String> supportedManualFormats,
            @JsonProperty("max_image_size_bytes") Long maxImageSizeBytes,
            @JsonProperty("max_video_size_bytes") Long maxVideoSizeBytes,
            @JsonProperty("max_legal_document_size_bytes") Long maxLegalDocumentSizeBytes,
            @JsonProperty("max_manual_size_bytes") Long maxManualSizeBytes,
            @JsonProperty("required_fields") ProductCardsCapabilitiesRequiredFields requiredFields,
            @JsonProperty("unsupported_fields") ProductCardsCapabilitiesUnsupportedFields unsupportedFields) {
        this.multilanguage = multilanguage;
        this.unionEnabled = unionEnabled;
        this.unionAttibutesMaxCount = unionAttibutesMaxCount;
        this.unionSkuInSpuMigrationMode = unionSkuInSpuMigrationMode;
        this.sampleItems = sampleItems;
        this.setMaxCardsCount = setMaxCardsCount;
        this.setMaxHttpRequestBytes = setMaxHttpRequestBytes;
        this.setRequestLimits = setRequestLimits;
        this.unsupportedFieldReaction = unsupportedFieldReaction;
        this.extraAttributeTemplateReaction = extraAttributeTemplateReaction;
        this.succeededPartiallyMode = succeededPartiallyMode;
        this.maxWhBarcodesPerCard = maxWhBarcodesPerCard;
        this.maxImagesPerCard = maxImagesPerCard;
        this.maxVideosPerCard = maxVideosPerCard;
        this.maxLegalDocumentsPerCard = maxLegalDocumentsPerCard;
        this.maxManualsPerCard = maxManualsPerCard;
        this.supportedImageFormats = supportedImageFormats;
        this.supportedVideoFormats = supportedVideoFormats;
        this.supportedLegalDocumentsFormats = supportedLegalDocumentsFormats;
        this.supportedManualFormats = supportedManualFormats;
        this.maxImageSizeBytes = maxImageSizeBytes;
        this.maxVideoSizeBytes = maxVideoSizeBytes;
        this.maxLegalDocumentSizeBytes = maxLegalDocumentSizeBytes;
        this.maxManualSizeBytes = maxManualSizeBytes;
        this.requiredFields = requiredFields;
        this.unsupportedFields = unsupportedFields;
    }

    public Boolean multilanguage() {
        return this.multilanguage;
    }

    public Boolean unionEnabled() {
        return this.unionEnabled;
    }

    public Long unionAttibutesMaxCount() {
        return this.unionAttibutesMaxCount;
    }

    public ProductCardsCapabilitiesUnionSkuInSpuMigrationMode unionSkuInSpuMigrationMode() {
        return this.unionSkuInSpuMigrationMode;
    }

    public Boolean sampleItems() {
        return this.sampleItems;
    }

    public Long setMaxCardsCount() {
        return this.setMaxCardsCount;
    }

    public Long setMaxHttpRequestBytes() {
        return this.setMaxHttpRequestBytes;
    }

    public List<ProductCardsCapabilitiesRequestLimit> setRequestLimits() {
        return this.setRequestLimits;
    }

    public ProductCardsCapabilitiesExtraParamReaction unsupportedFieldReaction() {
        return this.unsupportedFieldReaction;
    }

    public ProductCardsCapabilitiesExtraAttributeTemplateReaction extraAttributeTemplateReaction() {
        return this.extraAttributeTemplateReaction;
    }

    public ProductCardsCapabilitiesSucceededPartiallyMode succeededPartiallyMode() {
        return this.succeededPartiallyMode;
    }

    public Long maxWhBarcodesPerCard() {
        return this.maxWhBarcodesPerCard;
    }

    public Long maxImagesPerCard() {
        return this.maxImagesPerCard;
    }

    public Long maxVideosPerCard() {
        return this.maxVideosPerCard;
    }

    public Long maxLegalDocumentsPerCard() {
        return this.maxLegalDocumentsPerCard;
    }

    public Long maxManualsPerCard() {
        return this.maxManualsPerCard;
    }

    public List<String> supportedImageFormats() {
        return this.supportedImageFormats;
    }

    public List<String> supportedVideoFormats() {
        return this.supportedVideoFormats;
    }

    public List<String> supportedLegalDocumentsFormats() {
        return this.supportedLegalDocumentsFormats;
    }

    public List<String> supportedManualFormats() {
        return this.supportedManualFormats;
    }

    public Long maxImageSizeBytes() {
        return this.maxImageSizeBytes;
    }

    public Long maxVideoSizeBytes() {
        return this.maxVideoSizeBytes;
    }

    public Long maxLegalDocumentSizeBytes() {
        return this.maxLegalDocumentSizeBytes;
    }

    public Long maxManualSizeBytes() {
        return this.maxManualSizeBytes;
    }

    public ProductCardsCapabilitiesRequiredFields requiredFields() {
        return this.requiredFields;
    }

    public ProductCardsCapabilitiesUnsupportedFields unsupportedFields() {
        return this.unsupportedFields;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardsCapabilities)) {
            return false;
        }
        ProductCardsCapabilities other = (ProductCardsCapabilities) obj;
        return java.util.Objects.equals(this.multilanguage, other.multilanguage)
                && java.util.Objects.equals(this.unionEnabled, other.unionEnabled)
                && java.util.Objects.equals(this.unionAttibutesMaxCount, other.unionAttibutesMaxCount)
                && java.util.Objects.equals(this.unionSkuInSpuMigrationMode, other.unionSkuInSpuMigrationMode)
                && java.util.Objects.equals(this.sampleItems, other.sampleItems)
                && java.util.Objects.equals(this.setMaxCardsCount, other.setMaxCardsCount)
                && java.util.Objects.equals(this.setMaxHttpRequestBytes, other.setMaxHttpRequestBytes)
                && java.util.Objects.equals(this.setRequestLimits, other.setRequestLimits)
                && java.util.Objects.equals(this.unsupportedFieldReaction, other.unsupportedFieldReaction)
                && java.util.Objects.equals(this.extraAttributeTemplateReaction,
                        other.extraAttributeTemplateReaction)
                && java.util.Objects.equals(this.succeededPartiallyMode, other.succeededPartiallyMode)
                && java.util.Objects.equals(this.maxWhBarcodesPerCard, other.maxWhBarcodesPerCard)
                && java.util.Objects.equals(this.maxImagesPerCard, other.maxImagesPerCard)
                && java.util.Objects.equals(this.maxVideosPerCard, other.maxVideosPerCard)
                && java.util.Objects.equals(this.maxLegalDocumentsPerCard, other.maxLegalDocumentsPerCard)
                && java.util.Objects.equals(this.maxManualsPerCard, other.maxManualsPerCard)
                && java.util.Objects.equals(this.supportedImageFormats, other.supportedImageFormats)
                && java.util.Objects.equals(this.supportedVideoFormats, other.supportedVideoFormats)
                && java.util.Objects.equals(this.supportedLegalDocumentsFormats,
                        other.supportedLegalDocumentsFormats)
                && java.util.Objects.equals(this.supportedManualFormats, other.supportedManualFormats)
                && java.util.Objects.equals(this.maxImageSizeBytes, other.maxImageSizeBytes)
                && java.util.Objects.equals(this.maxVideoSizeBytes, other.maxVideoSizeBytes)
                && java.util.Objects.equals(this.maxLegalDocumentSizeBytes, other.maxLegalDocumentSizeBytes)
                && java.util.Objects.equals(this.maxManualSizeBytes, other.maxManualSizeBytes)
                && java.util.Objects.equals(this.requiredFields, other.requiredFields)
                && java.util.Objects.equals(this.unsupportedFields, other.unsupportedFields);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.multilanguage, this.unionEnabled, this.unionAttibutesMaxCount,
                this.unionSkuInSpuMigrationMode, this.sampleItems, this.setMaxCardsCount,
                this.setMaxHttpRequestBytes, this.setRequestLimits, this.unsupportedFieldReaction,
                this.extraAttributeTemplateReaction, this.succeededPartiallyMode, this.maxWhBarcodesPerCard,
                this.maxImagesPerCard, this.maxVideosPerCard, this.maxLegalDocumentsPerCard,
                this.maxManualsPerCard, this.supportedImageFormats, this.supportedVideoFormats,
                this.supportedLegalDocumentsFormats, this.supportedManualFormats, this.maxImageSizeBytes,
                this.maxVideoSizeBytes, this.maxLegalDocumentSizeBytes, this.maxManualSizeBytes,
                this.requiredFields, this.unsupportedFields);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardsCapabilities[")
                .append("multilanguage=").append(this.multilanguage)
                .append(", unionEnabled=").append(this.unionEnabled)
                .append(", unionAttibutesMaxCount=").append(this.unionAttibutesMaxCount)
                .append(", unionSkuInSpuMigrationMode=").append(this.unionSkuInSpuMigrationMode)
                .append(", sampleItems=").append(this.sampleItems)
                .append(", setMaxCardsCount=").append(this.setMaxCardsCount)
                .append(", setMaxHttpRequestBytes=").append(this.setMaxHttpRequestBytes)
                .append(", setRequestLimits=").append(this.setRequestLimits)
                .append(", unsupportedFieldReaction=").append(this.unsupportedFieldReaction)
                .append(", extraAttributeTemplateReaction=").append(this.extraAttributeTemplateReaction)
                .append(", succeededPartiallyMode=").append(this.succeededPartiallyMode)
                .append(", maxWhBarcodesPerCard=").append(this.maxWhBarcodesPerCard)
                .append(", maxImagesPerCard=").append(this.maxImagesPerCard)
                .append(", maxVideosPerCard=").append(this.maxVideosPerCard)
                .append(", maxLegalDocumentsPerCard=").append(this.maxLegalDocumentsPerCard)
                .append(", maxManualsPerCard=").append(this.maxManualsPerCard)
                .append(", supportedImageFormats=").append(this.supportedImageFormats)
                .append(", supportedVideoFormats=").append(this.supportedVideoFormats)
                .append(", supportedLegalDocumentsFormats=").append(this.supportedLegalDocumentsFormats)
                .append(", supportedManualFormats=").append(this.supportedManualFormats)
                .append(", maxImageSizeBytes=").append(this.maxImageSizeBytes)
                .append(", maxVideoSizeBytes=").append(this.maxVideoSizeBytes)
                .append(", maxLegalDocumentSizeBytes=").append(this.maxLegalDocumentSizeBytes)
                .append(", maxManualSizeBytes=").append(this.maxManualSizeBytes)
                .append(", requiredFields=").append(this.requiredFields)
                .append(", unsupportedFields=").append(this.unsupportedFields)
                .append(']').toString();
    }

    public void validate() {
        if (multilanguage == null) {
            throw new IllegalArgumentException("ProductCardsCapabilities.multilanguage is required");
        }

        if (unionEnabled == null) {
            throw new IllegalArgumentException("ProductCardsCapabilities.unionEnabled is required");
        }

        if (sampleItems == null) {
            throw new IllegalArgumentException("ProductCardsCapabilities.sampleItems is required");
        }

        if (setMaxCardsCount == null) {
            throw new IllegalArgumentException("ProductCardsCapabilities.setMaxCardsCount is required");
        }

        if (setMaxHttpRequestBytes == null) {
            throw new IllegalArgumentException("ProductCardsCapabilities.setMaxHttpRequestBytes is required");
        }

        if (setRequestLimits != null) {
            for (var item2 : setRequestLimits) {
                if (item2 != null) {
                    item2.validate();
                }
            }
        }

        if (unsupportedFieldReaction == null) {
            throw new IllegalArgumentException(
                    "ProductCardsCapabilities.unsupportedFieldReaction is required");
        }

        if (extraAttributeTemplateReaction == null) {
            throw new IllegalArgumentException(
                    "ProductCardsCapabilities.extraAttributeTemplateReaction is required");
        }

        if (succeededPartiallyMode == null) {
            throw new IllegalArgumentException("ProductCardsCapabilities.succeededPartiallyMode is required");
        }

        if (requiredFields == null) {
            throw new IllegalArgumentException("ProductCardsCapabilities.requiredFields is required");
        }
        if (requiredFields != null) {
            requiredFields.validate();
        }

        if (unsupportedFields == null) {
            throw new IllegalArgumentException("ProductCardsCapabilities.unsupportedFields is required");
        }
        if (unsupportedFields != null) {
            unsupportedFields.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Boolean multilanguage;
        private Boolean unionEnabled;
        private Long unionAttibutesMaxCount;
        private ProductCardsCapabilitiesUnionSkuInSpuMigrationMode unionSkuInSpuMigrationMode;
        private Boolean sampleItems;
        private Long setMaxCardsCount;
        private Long setMaxHttpRequestBytes;
        private List<ProductCardsCapabilitiesRequestLimit> setRequestLimits;
        private ProductCardsCapabilitiesExtraParamReaction unsupportedFieldReaction;
        private ProductCardsCapabilitiesExtraAttributeTemplateReaction extraAttributeTemplateReaction;
        private ProductCardsCapabilitiesSucceededPartiallyMode succeededPartiallyMode;
        private Long maxWhBarcodesPerCard;
        private Long maxImagesPerCard;
        private Long maxVideosPerCard;
        private Long maxLegalDocumentsPerCard;
        private Long maxManualsPerCard;
        private List<String> supportedImageFormats;
        private List<String> supportedVideoFormats;
        private List<String> supportedLegalDocumentsFormats;
        private List<String> supportedManualFormats;
        private Long maxImageSizeBytes;
        private Long maxVideoSizeBytes;
        private Long maxLegalDocumentSizeBytes;
        private Long maxManualSizeBytes;
        private ProductCardsCapabilitiesRequiredFields requiredFields;
        private ProductCardsCapabilitiesUnsupportedFields unsupportedFields;

        public Builder multilanguage(Boolean value) {
            this.multilanguage = value;
            return this;
        }

        public Builder unionEnabled(Boolean value) {
            this.unionEnabled = value;
            return this;
        }

        public Builder unionAttibutesMaxCount(Long value) {
            this.unionAttibutesMaxCount = value;
            return this;
        }

        public Builder unionSkuInSpuMigrationMode(ProductCardsCapabilitiesUnionSkuInSpuMigrationMode value) {
            this.unionSkuInSpuMigrationMode = value;
            return this;
        }

        public Builder sampleItems(Boolean value) {
            this.sampleItems = value;
            return this;
        }

        public Builder setMaxCardsCount(Long value) {
            this.setMaxCardsCount = value;
            return this;
        }

        public Builder setMaxHttpRequestBytes(Long value) {
            this.setMaxHttpRequestBytes = value;
            return this;
        }

        public Builder setRequestLimits(List<ProductCardsCapabilitiesRequestLimit> value) {
            this.setRequestLimits = value;
            return this;
        }

        public Builder unsupportedFieldReaction(ProductCardsCapabilitiesExtraParamReaction value) {
            this.unsupportedFieldReaction = value;
            return this;
        }

        public Builder extraAttributeTemplateReaction(
                ProductCardsCapabilitiesExtraAttributeTemplateReaction value) {
            this.extraAttributeTemplateReaction = value;
            return this;
        }

        public Builder succeededPartiallyMode(ProductCardsCapabilitiesSucceededPartiallyMode value) {
            this.succeededPartiallyMode = value;
            return this;
        }

        public Builder maxWhBarcodesPerCard(Long value) {
            this.maxWhBarcodesPerCard = value;
            return this;
        }

        public Builder maxImagesPerCard(Long value) {
            this.maxImagesPerCard = value;
            return this;
        }

        public Builder maxVideosPerCard(Long value) {
            this.maxVideosPerCard = value;
            return this;
        }

        public Builder maxLegalDocumentsPerCard(Long value) {
            this.maxLegalDocumentsPerCard = value;
            return this;
        }

        public Builder maxManualsPerCard(Long value) {
            this.maxManualsPerCard = value;
            return this;
        }

        public Builder supportedImageFormats(List<String> value) {
            this.supportedImageFormats = value;
            return this;
        }

        public Builder supportedVideoFormats(List<String> value) {
            this.supportedVideoFormats = value;
            return this;
        }

        public Builder supportedLegalDocumentsFormats(List<String> value) {
            this.supportedLegalDocumentsFormats = value;
            return this;
        }

        public Builder supportedManualFormats(List<String> value) {
            this.supportedManualFormats = value;
            return this;
        }

        public Builder maxImageSizeBytes(Long value) {
            this.maxImageSizeBytes = value;
            return this;
        }

        public Builder maxVideoSizeBytes(Long value) {
            this.maxVideoSizeBytes = value;
            return this;
        }

        public Builder maxLegalDocumentSizeBytes(Long value) {
            this.maxLegalDocumentSizeBytes = value;
            return this;
        }

        public Builder maxManualSizeBytes(Long value) {
            this.maxManualSizeBytes = value;
            return this;
        }

        public Builder requiredFields(ProductCardsCapabilitiesRequiredFields value) {
            this.requiredFields = value;
            return this;
        }

        public Builder unsupportedFields(ProductCardsCapabilitiesUnsupportedFields value) {
            this.unsupportedFields = value;
            return this;
        }

        public ProductCardsCapabilities build() {
            return new ProductCardsCapabilities(multilanguage, unionEnabled, unionAttibutesMaxCount,
                    unionSkuInSpuMigrationMode, sampleItems, setMaxCardsCount, setMaxHttpRequestBytes,
                    setRequestLimits, unsupportedFieldReaction, extraAttributeTemplateReaction,
                    succeededPartiallyMode, maxWhBarcodesPerCard, maxImagesPerCard, maxVideosPerCard,
                    maxLegalDocumentsPerCard, maxManualsPerCard, supportedImageFormats, supportedVideoFormats,
                    supportedLegalDocumentsFormats, supportedManualFormats, maxImageSizeBytes,
                    maxVideoSizeBytes, maxLegalDocumentSizeBytes, maxManualSizeBytes, requiredFields,
                    unsupportedFields);
        }
    }
}
