package com.pdv.api.reizado.dto;

import java.util.List;

public record VendaDTO(

                Long valor,
                Integer qtd,
                Long total,
                List<ApostaDTO> apostas,
                ClienteDTO cliente,
                String status,
                String pixId) {

}
