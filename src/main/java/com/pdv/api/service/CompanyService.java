package com.pdv.api.service;

import com.pdv.api.dto.request.company.CompanyRequest;
import com.pdv.api.dto.request.company.CompanyResponse;
import com.pdv.api.model.Company;
import com.pdv.api.repository.CompanyRepository;
import org.springframework.stereotype.Service;

@Service
public class CompanyService {
    private final CompanyRepository companyRepository;

    public  CompanyService(CompanyRepository companyRepository){
        this.companyRepository = companyRepository;
    }

    public CompanyResponse CreateCompany(CompanyRequest request){

        Company company = new Company();

        company.setEmail(request.email());
        company.setPhone(request.phone());
        company.setResponsible_name(request.responsible_name());
        company.setCpf(request.cpf());
        company.setCnpj(request.cnpj());
        company.setSocial_reason(request.social_reason());
        company.setFantasy(request.fantasy());
        company.setStatus(true);
        company.setAddress(request.address());
        company.setRoad(request.road());
        company.setNumber_house(request.number_house());
        company.setNeighborhood(request.neighborhood());
        company.setCep(request.cep());
        company.setState(request.state());

        companyRepository.save(company);

        return new CompanyResponse(
                company.getId(),
                company.getFantasy(),
                company.getSocial_reason(),
                company.getEmail()
        );

    }
}
