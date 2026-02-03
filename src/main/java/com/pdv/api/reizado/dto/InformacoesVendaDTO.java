package com.pdv.api.reizado.dto;

import com.pdv.api.reizado.model.InformacoesVenda;

public record InformacoesVendaDTO(
        String numero_sorteio,
        String data_sorteio,
        Long valor) {

    public InformacoesVendaDTO(InformacoesVenda entity) {
        this(entity.getNumero_sorteio(), entity.getData_sorteio(), entity.getValor());
    }
}
