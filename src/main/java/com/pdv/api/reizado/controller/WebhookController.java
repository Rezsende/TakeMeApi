package com.pdv.api.reizado.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pdv.api.reizado.dto.PixWebhookDTO;
import com.pdv.api.reizado.service.VendaService;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    private final VendaService vendaService;

    public WebhookController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    @PostMapping("/pix")
    public ResponseEntity<String> receberWebhookPix(@RequestBody PixWebhookDTO payload) {

        vendaService.atualizarStatusPagamento(payload);

        return ResponseEntity.ok("Webhook recebido com sucesso!");
    }
}
