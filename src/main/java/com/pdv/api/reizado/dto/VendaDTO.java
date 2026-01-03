package com.pdv.api.reizado.dto;

import java.util.List;

public record VendaDTO(

        Double valor,
        Integer qtd,
        Double total,
        List<ApostaDTO> apostas,
        ClienteDTO cliente) {

}
