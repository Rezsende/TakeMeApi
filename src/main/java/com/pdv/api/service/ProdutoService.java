package com.pdv.api.service;

import com.pdv.api.dto.request.company.CompanyResponseheader;
import com.pdv.api.dto.response.products.ProductResponsePDV;
import com.pdv.api.dto.response.products.productListTable;
import com.pdv.api.model.Company;
import com.pdv.api.model.Product;
import com.pdv.api.model.User;
import com.pdv.api.repository.CompanyRepository;
import com.pdv.api.repository.ProductRepository;
import com.pdv.api.repository.UserRepository;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProdutoService {

        private final ProductRepository productRepository;
        private final CompanyService companyService;
        private final UserRepository userRepository;
        private final CompanyRepository companyRepository;

        public ProdutoService(ProductRepository productRepository, CompanyService companyService,
                        UserRepository userRepository, CompanyRepository companyRepository) {
                this.productRepository = productRepository;
                this.companyService = companyService;
                this.userRepository = userRepository;
                this.companyRepository = companyRepository;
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

        public Product createProduct(Product product, Authentication authentication) {

                // Pega email do usuário autenticado
                String email = authentication.getName();

                User user = userRepository.findUserByEmail(email)
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.UNAUTHORIZED, "Usuário não encontrado"));

                Long loggedCompanyId = user.getCompany().getId();

                // Busca a empresa do usuário autenticado
                Company company = companyRepository.findById(loggedCompanyId)
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "Empresa não encontrada"));

                // Garante que o produto SEMPRE pertence à empresa do usuário
                product.setCompany(company);

                // Salva o produto
                return productRepository.save(product);
        }

        public Product getProductById(Long id, Authentication authentication) {

                String email = authentication.getName();

                User user = userRepository.findUserByEmail(email)
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.UNAUTHORIZED, "Usuário não encontrado"));

                Long companyId = user.getCompany().getId();

                Product product = productRepository.findById(id)
                                .orElseThrow(() -> new ResponseStatusException(
                                                HttpStatus.NOT_FOUND,
                                                "Produto não encontrado"));

                if (!product.getCompany().getId().equals(companyId)) {
                        throw new ResponseStatusException(
                                        HttpStatus.FORBIDDEN,
                                        "Você não tem permissão para acessar este produto");
                }

                return product;
        }

    public List<ProductResponsePDV> search(String query,Authentication authentication) {

    String email = authentication.getName();
    CompanyResponseheader userCompany = companyService.companyDataByUser(email);
    Long companyId = userCompany.id();

    // 1) Buscar por ID numérico
    if (query.matches("\\d+") && query.length() < 10) {
        Long id = Long.valueOf(query);

        return productRepository.findByIdAndCompanyId(id, companyId)
                .map(product -> List.of(
                        new ProductResponsePDV(product)
                ))
                .orElse(List.of());
    }

    // 2) Buscar por código de barras (≥ 10 dígitos)
    if (query.matches("\\d{10,}")) {
        return productRepository.findByBarcodeAndCompanyId(query, companyId)
                .map(product -> List.of(
                        new ProductResponsePDV(product)
                ))
                .orElse(List.of());
    }

    // 3) Buscar por nome
    return productRepository.findByNameContainingIgnoreCaseAndCompanyId(query, companyId)
            .stream()
            .map(product -> new ProductResponsePDV(product))
            .toList();
}



        
}
