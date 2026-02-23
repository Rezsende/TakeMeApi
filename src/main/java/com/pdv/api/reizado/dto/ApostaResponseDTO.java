package com.pdv.api.reizado.dto;

import java.util.List;

public record ApostaResponseDTO(
        Long id,
        List<Integer> bolas) {

}
