package com.pdv.api.reizado.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pdv.api.reizado.dto.VendaDTO;
import com.pdv.api.reizado.model.Venda;
import com.pdv.api.reizado.service.VendaService;

@RestController
@RequestMapping("/api/vendas")
public class VendaController {

    private final VendaService service;

    public VendaController(VendaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Venda> criarVenda(@RequestBody VendaDTO dto) {
        Venda vendaSalva = service.salvar(dto);
        return ResponseEntity.ok(vendaSalva);
    }
}