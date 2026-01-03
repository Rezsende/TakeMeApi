package com.pdv.api.reizado.service;

import org.springframework.stereotype.Service;

import com.pdv.api.reizado.components.VendaMapper;
import com.pdv.api.reizado.dto.VendaDTO;
import com.pdv.api.reizado.model.Venda;
import com.pdv.api.reizado.repository.VendaRepository;

@Service
public class VendaService {

    private final VendaRepository repository;
    private final VendaMapper mapper;

    public VendaService(VendaRepository repository, VendaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Venda salvar(VendaDTO dto) {
        Venda venda = mapper.toEntity(dto);
        return repository.save(venda);
    }
}
