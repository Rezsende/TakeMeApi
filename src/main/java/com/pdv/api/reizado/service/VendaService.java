package com.pdv.api.reizado.service;

import org.springframework.stereotype.Service;

import com.pdv.api.reizado.components.VendaMapper;
import com.pdv.api.reizado.dto.FinalizarCompraPixResponse;
import com.pdv.api.reizado.dto.PixQrCodeCreateRequest;
import com.pdv.api.reizado.dto.PixQrCodeCreateResponse;
import com.pdv.api.reizado.dto.PixWebhookDTO;
import com.pdv.api.reizado.dto.VendaDTO;
import com.pdv.api.reizado.dto.VendaResponseDTO;
import com.pdv.api.reizado.model.Venda;
import com.pdv.api.reizado.repository.VendaRepository;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Service
public class VendaService {

    private final VendaRepository repository;
    private final VendaMapper mapper;
    private final PixService pixService;

    public VendaService(VendaRepository repository, VendaMapper mapper, PixService pixService) {
        this.repository = repository;
        this.mapper = mapper;
        this.pixService = pixService;
    }

    public VendaResponseDTO salvar(VendaDTO dto) {
        PixQrCodeCreateRequest req = new PixQrCodeCreateRequest();
        req.setAmount(dto.total());
        req.setExpiresIn(3600);
        req.setDescription("Pagamento da venda");

        PixQrCodeCreateRequest.Customer customer = new PixQrCodeCreateRequest.Customer();
        customer.setName(dto.cliente().name());
        customer.setCellphone(dto.cliente().cellphone());
        customer.setEmail(dto.cliente().email());
        customer.setTaxId(dto.cliente().taxId());
        req.setCustomer(customer);

        PixQrCodeCreateRequest.Metadata metadata = new PixQrCodeCreateRequest.Metadata();
        metadata.setExternalId("VENDA_" + "jogo");
        req.setMetadata(metadata);

        PixQrCodeCreateResponse response = pixService.criarPix(req);

        Venda venda = mapper.toEntity(dto);
        venda.setStatus("PENDING");
        if (response != null && response.getData() != null) {
            venda.setPixId(response.getData().getId());
            venda.setBrCode(response.getData().getBrCode());
            venda.setBrCodeBase64(response.getData().getBrCodeBase64());
            venda.setCreatedAt(
                    LocalDateTime.ofInstant(
                            Instant.parse(response.getData().getCreatedAt()),
                            ZoneId.systemDefault()));
            venda.setUpdatedAt(
                    LocalDateTime.ofInstant(
                            Instant.parse(response.getData().getUpdatedAt()),
                            ZoneId.systemDefault()));
        }

        Venda saved = repository.save(venda);

        return mapper.toResponse(saved);
    }

    public void atualizarStatusPagamento(PixWebhookDTO webhook) {
        String pixId = webhook.getData().getPixQrCode().getId();
        String status = webhook.getData().getPixQrCode().getStatus();

        // Busca venda pelo pixId
        Venda venda = repository.findByPixId(pixId)
                .orElse(null);

        if (venda == null) {
            System.out.println("Venda não encontrada para pixId: " + pixId);
            return;
        }

        // Atualiza status
        if ("PAID".equalsIgnoreCase(status)) {
            venda.setStatus("PAID");
        } else if ("REFUNDED".equalsIgnoreCase(status)) {
            venda.setStatus("REFUNDED");
        } else if ("FAILED".equalsIgnoreCase(status)) {
            venda.setStatus("FAILED");
        }

        repository.save(venda);

        System.out.println("Status da venda atualizado para: " + venda.getStatus());
    }

    public FinalizarCompraPixResponse finalizarCompraPix(String pixId) {
        Venda venda = repository.findByPixId(pixId)
                .orElse(null);

        if (venda == null) {
            System.out.println("Venda não encontrada para pixId: " + pixId);
            return null;
        }

        return new FinalizarCompraPixResponse(venda.getBrCodeBase64(), venda.getBrCode(), venda.getStatus());
    }

}
