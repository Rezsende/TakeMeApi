package com.pdv.api.dto.request;

import jakarta.validation.constraints.NotEmpty;

public record ResgisteUserRequest(
        @NotEmpty(message= "O nome é o obrigatoria!")
        String name,
        @NotEmpty(message= "Email é o obrigatoria!")
        String email,
        @NotEmpty(message= "Senha é o obrigatoria!")
        String password) {
}
