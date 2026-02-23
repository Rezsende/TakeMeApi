package com.pdv.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name ="cliente")
public class Client {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id; 

@Column(nullable = false)
private String name;

@Column(unique = true, length = 11)
private String cpf;

private Long limit;

@ManyToOne
@JoinColumn(name = "status_id")
private GeneralStatus status;

@ManyToOne
@JoinColumn(name = "company_id")
private Company company;

}
