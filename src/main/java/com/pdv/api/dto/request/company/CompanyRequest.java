package com.pdv.api.dto.request.company;

import jakarta.validation.constraints.NotEmpty;
import org.hibernate.validator.constraints.Length;

public record CompanyRequest(
                String email,
                String phone,
                String responsible_name,
                @NotEmpty(message = "CPF é o obrigatorio!") @Length(max = 11, message = "O campo tem que ter no maximo 11 caracter") String cpf,
                String cnpj,
                String social_reason,
                String fantasy,
                String address,
                String road,
                String number_house,
                String neighborhood,
                String cep,
                String state) {
}
