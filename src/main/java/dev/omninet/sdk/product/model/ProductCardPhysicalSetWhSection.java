package dev.omninet.sdk.product.model;

import com.fasterxml.jackson.annotation.*;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

public final class ProductCardPhysicalSetWhSection {

    @JsonProperty("pallets_per_layer")
    private final Long palletsPerLayer;
    @JsonProperty("layers_per_pallet")
    private final Long layersPerPallet;
    @JsonProperty("items_per_pallet")
    private final Long itemsPerPallet;
    @JsonProperty("items_per_box")
    private final Long itemsPerBox;
    @JsonProperty("box_barcode")
    private final String boxBarcode;
    @JsonProperty("pallet_barcode")
    private final String palletBarcode;
    @JsonProperty("is_fragile")
    private final Boolean isFragile;
    @JsonProperty("generate_barcodes")
    private final Boolean generateBarcodes;
    @JsonProperty("barcodes")
    private final List<String> barcodes;
    @JsonProperty("storage_temperature")
    private final ProductCardPhysicalSetWhSectionStorageTemperature storageTemperature;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductCardPhysicalSetWhSection(@JsonProperty("pallets_per_layer") Long palletsPerLayer,
            @JsonProperty("layers_per_pallet") Long layersPerPallet,
            @JsonProperty("items_per_pallet") Long itemsPerPallet,
            @JsonProperty("items_per_box") Long itemsPerBox,
            @JsonProperty("box_barcode") String boxBarcode,
            @JsonProperty("pallet_barcode") String palletBarcode,
            @JsonProperty("is_fragile") Boolean isFragile,
            @JsonProperty("generate_barcodes") Boolean generateBarcodes,
            @JsonProperty("barcodes") List<String> barcodes,
            @JsonProperty("storage_temperature") ProductCardPhysicalSetWhSectionStorageTemperature storageTemperature) {
        this.palletsPerLayer = palletsPerLayer;
        this.layersPerPallet = layersPerPallet;
        this.itemsPerPallet = itemsPerPallet;
        this.itemsPerBox = itemsPerBox;
        this.boxBarcode = boxBarcode;
        this.palletBarcode = palletBarcode;
        this.isFragile = isFragile;
        this.generateBarcodes = generateBarcodes;
        this.barcodes = barcodes;
        this.storageTemperature = storageTemperature;
    }

    public Long palletsPerLayer() {
        return this.palletsPerLayer;
    }

    public Long layersPerPallet() {
        return this.layersPerPallet;
    }

    public Long itemsPerPallet() {
        return this.itemsPerPallet;
    }

    public Long itemsPerBox() {
        return this.itemsPerBox;
    }

    public String boxBarcode() {
        return this.boxBarcode;
    }

    public String palletBarcode() {
        return this.palletBarcode;
    }

    public Boolean isFragile() {
        return this.isFragile;
    }

    public Boolean generateBarcodes() {
        return this.generateBarcodes;
    }

    public List<String> barcodes() {
        return this.barcodes;
    }

    public ProductCardPhysicalSetWhSectionStorageTemperature storageTemperature() {
        return this.storageTemperature;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCardPhysicalSetWhSection)) {
            return false;
        }
        ProductCardPhysicalSetWhSection other = (ProductCardPhysicalSetWhSection) obj;
        return java.util.Objects.equals(this.palletsPerLayer, other.palletsPerLayer)
                && java.util.Objects.equals(this.layersPerPallet, other.layersPerPallet)
                && java.util.Objects.equals(this.itemsPerPallet, other.itemsPerPallet)
                && java.util.Objects.equals(this.itemsPerBox, other.itemsPerBox)
                && java.util.Objects.equals(this.boxBarcode, other.boxBarcode)
                && java.util.Objects.equals(this.palletBarcode, other.palletBarcode)
                && java.util.Objects.equals(this.isFragile, other.isFragile)
                && java.util.Objects.equals(this.generateBarcodes, other.generateBarcodes)
                && java.util.Objects.equals(this.barcodes, other.barcodes)
                && java.util.Objects.equals(this.storageTemperature, other.storageTemperature);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.palletsPerLayer, this.layersPerPallet, this.itemsPerPallet,
                this.itemsPerBox, this.boxBarcode, this.palletBarcode, this.isFragile, this.generateBarcodes,
                this.barcodes, this.storageTemperature);
    }

    @Override
    public String toString() {
        return new StringBuilder("ProductCardPhysicalSetWhSection[")
                .append("palletsPerLayer=").append(this.palletsPerLayer)
                .append(", layersPerPallet=").append(this.layersPerPallet)
                .append(", itemsPerPallet=").append(this.itemsPerPallet)
                .append(", itemsPerBox=").append(this.itemsPerBox)
                .append(", boxBarcode=").append(this.boxBarcode)
                .append(", palletBarcode=").append(this.palletBarcode)
                .append(", isFragile=").append(this.isFragile)
                .append(", generateBarcodes=").append(this.generateBarcodes)
                .append(", barcodes=").append(this.barcodes)
                .append(", storageTemperature=").append(this.storageTemperature)
                .append(']').toString();
    }

    public void validate() {
        if (storageTemperature != null) {
            storageTemperature.validate();
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long palletsPerLayer;
        private Long layersPerPallet;
        private Long itemsPerPallet;
        private Long itemsPerBox;
        private String boxBarcode;
        private String palletBarcode;
        private Boolean isFragile;
        private Boolean generateBarcodes;
        private List<String> barcodes;
        private ProductCardPhysicalSetWhSectionStorageTemperature storageTemperature;

        public Builder palletsPerLayer(Long value) {
            this.palletsPerLayer = value;
            return this;
        }

        public Builder layersPerPallet(Long value) {
            this.layersPerPallet = value;
            return this;
        }

        public Builder itemsPerPallet(Long value) {
            this.itemsPerPallet = value;
            return this;
        }

        public Builder itemsPerBox(Long value) {
            this.itemsPerBox = value;
            return this;
        }

        public Builder boxBarcode(String value) {
            this.boxBarcode = value;
            return this;
        }

        public Builder palletBarcode(String value) {
            this.palletBarcode = value;
            return this;
        }

        public Builder isFragile(Boolean value) {
            this.isFragile = value;
            return this;
        }

        public Builder generateBarcodes(Boolean value) {
            this.generateBarcodes = value;
            return this;
        }

        public Builder barcodes(List<String> value) {
            this.barcodes = value;
            return this;
        }

        public Builder storageTemperature(ProductCardPhysicalSetWhSectionStorageTemperature value) {
            this.storageTemperature = value;
            return this;
        }

        public ProductCardPhysicalSetWhSection build() {
            return new ProductCardPhysicalSetWhSection(palletsPerLayer, layersPerPallet, itemsPerPallet,
                    itemsPerBox, boxBarcode, palletBarcode, isFragile, generateBarcodes, barcodes,
                    storageTemperature);
        }
    }
}
