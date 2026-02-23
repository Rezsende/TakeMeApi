package com.pdv.api.reizado.service;

import com.pdv.api.reizado.dto.InformacoesVendaDTO;
import com.pdv.api.reizado.dto.MessageDTO;
import com.pdv.api.repository.InformacaoVendaRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class InformacaoVendaService {

    private final InformacaoVendaRepository informacaoVendaRepository;

    public InformacaoVendaService(InformacaoVendaRepository informacaoVendaRepository) {
        this.informacaoVendaRepository = informacaoVendaRepository;
    }

    @GetMapping
    public ResponseEntity<?> getInformacoesVenda() {
        var entidade = informacaoVendaRepository.findTopByOrderByIdDesc();

        if (entidade == null) {
            return ResponseEntity.ok(new MessageDTO("Nenhuma informação encontrada no momento."));
        }

        return ResponseEntity.ok(new InformacoesVendaDTO(entidade));
    }

}
