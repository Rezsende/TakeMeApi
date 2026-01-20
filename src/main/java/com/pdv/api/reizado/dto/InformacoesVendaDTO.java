package com.pdv.api.reizado.dto;

public record InformacoesVendaDTO(
        String numero_sorteio,
        String data_sorteio,
        Long valor) {

    public InformacoesVendaDTO(com.pdv.api.reizado.model.InformacoesVenda entity) {
        this(entity.getNumero_sorteio(), entity.getData_sorteio(), entity.getValor());
    }
}
