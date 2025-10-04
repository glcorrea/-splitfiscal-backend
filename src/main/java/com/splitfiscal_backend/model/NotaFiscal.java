package com.splitfiscal_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Entity // Anotação do JPA para mapear a tabela no banco
@Data // Anotação do Lombok para gerar getters, setters, etc.
public class NotaFiscal {
    @Id // Chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroNf;
    private double valorTotal;
    private double valorIbs;
    private double valorCbs;
    private double valorLiquido;
    private LocalDateTime dataProcessamento;
    private String statusProcessamento; // Novo campo adicionado para o status

    // Construtores, getters e setters são gerados automaticamente pelo Lombok
}
