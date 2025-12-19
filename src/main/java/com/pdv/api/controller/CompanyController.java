package com.pdv.api.controller;

import com.pdv.api.dto.request.company.CompanyRequest;
import com.pdv.api.dto.request.company.CompanyResponse;
import com.pdv.api.dto.response.RegisterUserResponse;
import com.pdv.api.service.CompanyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/company")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService){
        this.companyService = companyService;
    }

    @PostMapping("create")
    public ResponseEntity<CompanyResponse> create(
            @RequestBody CompanyRequest request
    ){
        return ResponseEntity.status(HttpStatus.CREATED).body(companyService.CreateCompany(request));
    }
}

