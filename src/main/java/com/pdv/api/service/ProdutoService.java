package com.pdv.api.service;

import com.pdv.api.dto.request.company.CompanyResponseheader;
import com.pdv.api.dto.response.products.productListTable;
import com.pdv.api.repository.ProductRepository;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class ProdutoService {

    private final ProductRepository productRepository;
    private final CompanyService companyService;

    public ProdutoService(ProductRepository productRepository, CompanyService companyService) {
        this.productRepository = productRepository;
        this.companyService = companyService;
    }

    public List<productListTable> listProductToCompanyService(Authentication authentication) {
        String email = authentication.getName();
        CompanyResponseheader response = companyService.companyDataByUser(email);

        Long companyId = response.id();

        return productRepository.findByCompanyId(companyId).stream()
                .map(product -> new productListTable(
                        product.getId(),
                        product.getName(),
                        product.getPrice(),
                        product.getPricePurchase(),
                        product.getStock(),
                        product.getCategory(),
                        product.getBarcode(),
                        product.getMaxDiscount(),
                        product.getCompany().getId()))
                .toList();
    }

}
