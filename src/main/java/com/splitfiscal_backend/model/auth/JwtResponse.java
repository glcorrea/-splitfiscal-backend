package com.splitfiscal_backend.model.auth;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * JwtResponse é uma classe DTO (Data Transfer Object)
 * usada para encapsular e retornar o token JWT para o cliente.
 */
@Data // Anotação do Lombok para gerar getters, setters, etc.
@AllArgsConstructor // Anotação do Lombok para gerar um construtor com todos os argumentos
public class JwtResponse {

    private String jwtToken;
}
