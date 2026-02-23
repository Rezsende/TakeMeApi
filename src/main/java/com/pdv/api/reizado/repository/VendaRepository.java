package com.pdv.api.reizado.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pdv.api.reizado.model.Venda;

@Repository
public interface VendaRepository extends JpaRepository<Venda, Long> {
    Optional<Venda> findByPixId(String pixId);

}
