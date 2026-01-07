package com.pdv.api.reizado.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Venda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long valor;
    private Integer qtd;
    private Long total;
    private String status;
    private String pixId;
    private String brCode;
    private String brCodeBase64;

    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL)
    private List<Aposta> apostas;

    @ManyToOne(cascade = CascadeType.ALL)
    private Cliente cliente;

}
