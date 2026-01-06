package com.pdv.api.reizado.service;

import org.springframework.stereotype.Service;

import com.pdv.api.reizado.components.VendaMapper;
import com.pdv.api.reizado.dto.PixQrCodeCreateRequest;
import com.pdv.api.reizado.dto.PixQrCodeCreateResponse;
import com.pdv.api.reizado.dto.VendaDTO;
import com.pdv.api.reizado.model.Venda;
import com.pdv.api.reizado.repository.VendaRepository;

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

    public Venda salvar(VendaDTO dto) {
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
        }
        return repository.save(venda);
    }
}
