package com.pdv.api.reizado.dto;

public record ClienteResponseDTO(
        Long id,
        String name,
        String cellphone,
        String email,
        String taxId) {

}
