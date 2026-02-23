package com.pdv.api.reizado.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Influencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String cod_influencia;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String instagran;
    private String facebook;
    private String chave_pix;

}
