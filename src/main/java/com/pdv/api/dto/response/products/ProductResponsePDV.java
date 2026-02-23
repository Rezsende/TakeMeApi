package com.pdv.api.dto.response.products;

import java.math.BigDecimal;

import com.pdv.api.model.Product;

public record ProductResponsePDV(
        Long id,
        String name,
        BigDecimal price,
        BigDecimal pricePurchase,
        Integer stock,
        String category,
        String barcode,
        BigDecimal maxDiscount,
        Long companyId
) {

    public ProductResponsePDV(Product entity){
        this(
                    entity.getId(),
                    entity.getName(),
                    entity.getPrice(),
                    entity.getPricePurchase(),
                    entity.getStock(),
                    entity.getCategory(),
                    entity.getBarcode(),
                    entity.getMaxDiscount(),
                    entity.getCompany().getId()
                );
    }

}
