package com.pdv.api.reizado.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pdv.api.reizado.dto.InformacoesVendaDTO;
import com.pdv.api.reizado.service.InformacaoVendaService;

@RestController
@RequestMapping("/api/informacoes-venda")
public class InformacaoVendaController {

    private final InformacaoVendaService informacaoVendaService;

    public InformacaoVendaController(InformacaoVendaService informacaoVendaService) {
        this.informacaoVendaService = informacaoVendaService;
    }

    @GetMapping
    public ResponseEntity<InformacoesVendaDTO> getInformacaoVenda() {
        return informacaoVendaService.getInformacoesVenda();
    }

}
