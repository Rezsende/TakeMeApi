package com.pdv.api.repository;

import com.pdv.api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCompanyId(Long companyId);
    Optional<Product> findByBarcode(String barcode);
    List<Product> findByNameContainingIgnoreCase(String name);
    
    //nao esta sendo usada
    // Product findByBarcode(String barcode);
    Optional<Product> findByIdAndCompanyId(Long id, Long companyId);
    // List<Product> findByNameContainingIgnoreCase(String name);

    


    List<Product> findByNameContainingIgnoreCaseAndCompanyId(String name, Long companyId);


Optional<Product> findByBarcodeAndCompanyId(String barcode, Long companyId);
















}
