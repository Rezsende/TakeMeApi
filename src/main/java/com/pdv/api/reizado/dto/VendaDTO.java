package com.pdv.api.reizado.dto;

import java.util.List;

public record VendaDTO(

        Double valor,
        Integer qtd,
        double total,
        List<ApostaDTO> apostas,
        ClienteDTO cliente,
        String status,
        String pixId) {

}
