package com.pdv.api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "companies")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @Column(unique = true, length = 100)
    private String email;
    @Column(unique = true, length = 14)
    private String phone;
    @Column(length = 100)
    public String responsible_name;
    @Column(unique = true, length = 11)
    public String cpf;
    @Column(unique = true, length = 14)
    public String cnpj;
    @Column(length = 100)
    public String social_reason;
    @Column(length = 100)
    public String fantasy;
    @Column(nullable = false)
    public Boolean status;
    @Column(length = 100)
    public String address;
    @Column(length = 100)
    public String road;
    @Column(length = 10)
    public String number_house;
    @Column(length = 100)
    public String neighborhood;
    @Column(length = 8)
    public String cep;
    @Column(length = 2)
    public String state;

    @OneToMany(mappedBy = "company")
    private List<User> users;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Product> products;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Client> clients;

}
