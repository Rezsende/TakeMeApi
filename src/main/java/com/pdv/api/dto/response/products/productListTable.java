package com.pdv.api.dto.response.products;

import java.math.BigDecimal;

public record productListTable(
        Long id,
        String name,
        BigDecimal price,
        BigDecimal pricePurchase,
        Integer stock,
        String category,
        String barcode,
        BigDecimal maxDiscount,
        Long companyId) {

}
