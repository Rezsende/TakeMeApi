package com.pdv.api.reizado.dto;

import java.util.List;

public record VendaResponseDTO(
        Long id,
        Long valor,
        Integer qtd,
        Long total,
        String status,
        String pixId,
        String brCode,
        String brCodeBase64,
        ClienteResponseDTO cliente,
        List<ApostaResponseDTO> apostas) {

}
