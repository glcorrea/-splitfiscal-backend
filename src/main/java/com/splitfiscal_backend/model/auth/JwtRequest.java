package com.splitfiscal_backend.model.auth;

import lombok.Data;

/**
 * JwtRequest é uma classe DTO (Data Transfer Object)
 * usada para encapsular as credenciais de login
 * (e-mail e senha) enviadas na requisição HTTP.
 */
@Data // Anotação do Lombok para gerar getters e setters
public class JwtRequest {

    private String email;
    private String password;
}
