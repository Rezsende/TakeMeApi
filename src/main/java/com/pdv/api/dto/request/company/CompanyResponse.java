package com.pdv.api.dto.request.company;

public record CompanyResponse(
        Long id,
        String fantasy,
        String social_reason,
        String email
) {
}
