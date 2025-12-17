package com.pdv.api.dto.request;

import jakarta.validation.constraints.NotEmpty;

public record LoginRequest(
        @NotEmpty(message= "Email é o obrigatorio!")
        String email,
        @NotEmpty(message= "Senha é o obrigatoria!")
        String password){}
        

