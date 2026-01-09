package com.pdv.api.reizado.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class InformacoesVenda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numero_sorteio;
    private String data_sorteio;
    private Long valor;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
