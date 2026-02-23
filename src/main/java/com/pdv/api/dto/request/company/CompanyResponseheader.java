package com.pdv.api.dto.request.company;

public record CompanyResponseheader(
                Long id,
                String email,
                String phone,
                String responsible_name,
                String cpf,
                String cnpj,
                String social_reason,
                String fantasy,
                Boolean status,
                String address,
                String road,
                String number_house,
                String neighborhood,
                String cep,
                String state) {
}
