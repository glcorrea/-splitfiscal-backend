package com.splitfiscal_backend.model;

import lombok.Data;

/**
 * SplitResponse é uma classe DTO (Data Transfer Object)
 * usada para encapsular e retornar os valores calculados de IBS e CBS.
 * Ela representa a resposta da API após o cálculo do 'split payment'.
 */
@Data // Anotação do Lombok para gerar getters, setters, toString, etc., automaticamente.
public class SplitResponse {

    // Valor do Imposto sobre Bens e Serviços (IBS)
    private double ibs;

    // Valor da Contribuição sobre Bens e Serviços (CBS)
    private double cbs;

    // Valor líquido que a empresa fornecedora irá receber
    private double valorLiquido;

    // Valor total da transação antes do split
    private double total;
}

