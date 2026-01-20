package com.pdv.api.reizado.service;

import com.pdv.api.reizado.dto.InformacoesVendaDTO;
import com.pdv.api.repository.InformacaoVendaRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class InformacaoVendaService {

    private final InformacaoVendaRepository informacaoVendaRepository;

    public InformacaoVendaService(InformacaoVendaRepository informacaoVendaRepository) {
        this.informacaoVendaRepository = informacaoVendaRepository;
    }

    public ResponseEntity<InformacoesVendaDTO> getInformacoesVenda() {
        var entidade = informacaoVendaRepository.findTopByOrderByIdDesc();

        if (entidade == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new InformacoesVendaDTO(entidade));
    }

}
