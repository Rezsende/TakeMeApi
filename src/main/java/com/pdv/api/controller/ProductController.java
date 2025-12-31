package com.pdv.api.controller;

import com.pdv.api.dto.response.products.ProductListResponse;
import com.pdv.api.dto.response.products.productListTable;
import com.pdv.api.model.Company;
import com.pdv.api.model.Product;
import com.pdv.api.model.User;
import com.pdv.api.repository.CompanyRepository;
import com.pdv.api.repository.ProductRepository;
import com.pdv.api.repository.UserRepository;
import com.pdv.api.service.ProdutoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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

    @GetMapping("/products-to-company")
    public ResponseEntity<List<productListTable>> getAllProductsToCompany(Authentication authentication) {

        return ResponseEntity.ok(produtoService.listProductToCompanyService(authentication));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/company/{companyId}")
    public ResponseEntity<ProductListResponse> createProduct(
            @PathVariable Long companyId,
            @RequestBody Product product,
            Authentication authentication) {
        String email = authentication.getName();

        // pegar user logado via Optional
        User user = userRepository.findUserByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuário não encontrado"));

        Long loggedCompanyId = user.getCompany().getId();

        // impedir que usuário crie produto em outra empresa
        if (!loggedCompanyId.equals(companyId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Você não tem permissão para criar produtos nessa empresa");
        }

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Empresa não encontrada"));

        product.setCompany(company);

        Product savedProduct = productRepository.save(product);

        ProductListResponse response = new ProductListResponse(
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getBarcode(),
                "Produto criado com sucesso!"

        );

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
}
