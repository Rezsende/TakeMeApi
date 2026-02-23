package com.pdv.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pdv.api.reizado.model.InformacoesVenda;

@Repository
public interface InformacaoVendaRepository extends JpaRepository<InformacoesVenda, Long> {
    InformacoesVenda findTopByOrderByIdDesc();
}
