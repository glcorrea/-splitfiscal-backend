package com.splitfiscal_backend.model;

import lombok.Data;

@Data // Gera getters, setters, toString, etc.
public class TransacaoRequest {
    private double valorTotal;
    private String descricao;
    private String cnpj;
}
