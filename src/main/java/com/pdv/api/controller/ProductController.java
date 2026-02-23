package com.pdv.api.controller;

import com.pdv.api.dto.response.products.ProductListResponse;
import com.pdv.api.dto.response.products.ProductResponsePDV;
import com.pdv.api.dto.response.products.productListTable;
import com.pdv.api.model.Product;
import com.pdv.api.repository.CompanyRepository;
import com.pdv.api.repository.ProductRepository;
import com.pdv.api.repository.UserRepository;
import com.pdv.api.service.ProdutoService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final ProdutoService produtoService;

    public ProductController(
            ProdutoService produtoService,
            ProductRepository productRepository,
            CompanyRepository companyRepository,
            UserRepository userRepository) {
        this.productRepository = productRepository;
        this.companyRepository = companyRepository;
        this.userRepository = userRepository;
        this.produtoService = produtoService;
    }

    // Esta rota Lista de produtos com usuario logado ja esta em uso no frontend
    @GetMapping("/products-to-company")
    public ResponseEntity<List<productListTable>> getAllProductsToCompany(Authentication authentication) {

        return ResponseEntity.ok(produtoService.listProductToCompanyService(authentication));
    }

    // Esta rota de criação de produtos com usuario logado ja esta em uso no
    // frontend
    @PostMapping("/create")
    public ResponseEntity<ProductListResponse> createProduct(
            @RequestBody Product product,
            Authentication authentication) {
        Product saved = produtoService.createProduct(product, authentication);

        ProductListResponse response = new ProductListResponse(
                saved.getId(),
                saved.getName(),
                saved.getBarcode(),
                "Produto criado com sucesso!");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<productListTable> getProductById(@PathVariable Long id, Authentication authentication) {
        Product product = produtoService.getProductById(id, authentication);

        productListTable response = new productListTable(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getPricePurchase(),
                product.getStock(),
                product.getCategory(),
                product.getBarcode(),
                product.getMaxDiscount(),
                product.getCompany().getId());

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setName(productDetails.getName());
                    product.setPrice(productDetails.getPrice());
                    product.setStock(productDetails.getStock());
                    product.setCategory(productDetails.getCategory());
                    product.setBarcode(productDetails.getBarcode());
                    product.setMaxDiscount(productDetails.getMaxDiscount());
                    return ResponseEntity.ok(productRepository.save(product));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }


@GetMapping("/search")
public ResponseEntity<List<ProductResponsePDV>> search(@RequestParam String query, Authentication authentication) {
    List<ProductResponsePDV> result = produtoService.search(query,authentication);
    return ResponseEntity.ok(result);
}

    
}
