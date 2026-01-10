package com.pdv.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(name = "price_purchase")
    private BigDecimal pricePurchase;

    private String category;

    private Integer stock;

    private String barcode;

    @Column(name = "max_discount")
    private BigDecimal maxDiscount;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;
}
