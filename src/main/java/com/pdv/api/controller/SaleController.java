package com.pdv.api.controller;

import com.pdv.api.model.Sale;
import com.pdv.api.repository.ProductRepository;
import com.pdv.api.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    @PostMapping
    @Transactional
    public Sale createSale(@RequestBody Sale sale) {
        sale.setDate(LocalDateTime.now());

        // Calcular total e vincular itens
        BigDecimal total = BigDecimal.ZERO;

        if (sale.getItems() != null) {
            for (var item : sale.getItems()) {
                item.setSale(sale);
                // Buscar preço atual do produto se necessário, mas vamos confiar no front por
                // enquanto ou validar
                // Para MVP, assumimos que o item vem com product_id
                var product = productRepository.findById(item.getProduct().getId()).orElseThrow();

                // Setar preço do momento (snapshot)
                item.setPrice(product.getPrice());

                // Baixar estoque
                product.setStock(product.getStock() - item.getQuantity());
                productRepository.save(product);

                total = total.add(item.getPrice().multiply(new BigDecimal(item.getQuantity())));
            }
        }

        sale.setTotal(total);
        return saleRepository.save(sale);
    }
}
