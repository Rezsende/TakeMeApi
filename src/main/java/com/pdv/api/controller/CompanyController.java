package com.pdv.api.controller;

import com.pdv.api.dto.request.company.CompanyRequest;
import com.pdv.api.dto.request.company.CompanyResponse;
import com.pdv.api.dto.request.company.CompanyResponseheader;
import com.pdv.api.dto.response.RegisterUserResponse;
import com.pdv.api.service.CompanyService;

import org.springframework.security.core.Authentication;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/company")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService){
        this.companyService = companyService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponseheader> companyHeader(@PathVariable Long id) {

        CompanyResponseheader response = companyService.companyData(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<CompanyResponseheader> companyHeader(Authentication authentication) {

        // pega o email do usuário logado
        String email = authentication.getName();

        CompanyResponseheader response = companyService.companyDataByUser(email);

        return ResponseEntity.ok(response);
    }




    @PostMapping("create")
    public ResponseEntity<CompanyResponse> create(
            @RequestBody CompanyRequest request
    ){
        return ResponseEntity.status(HttpStatus.CREATED).body(companyService.CreateCompany(request));
    }
}

