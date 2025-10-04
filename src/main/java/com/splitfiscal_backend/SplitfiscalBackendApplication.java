package com.splitfiscal_backend;

import com.splitfiscal_backend.model.user.User;
import com.splitfiscal_backend.repository.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SplitfiscalBackendApplication {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(SplitfiscalBackendApplication.class, args);
    }

    @Bean
    public CommandLineRunner run() {
        return args -> {
            // Adiciona um usuário de teste se ele não existir
            if (userRepository.findByEmail("teste@email.com").isEmpty()) {
                User testUser = new User();
                testUser.setEmail("teste@email.com");
                testUser.setPassword(passwordEncoder.encode("senha123")); // Criptografa a senha
                userRepository.save(testUser);
                System.out.println("Usuário de teste 'teste@email.com' criado com sucesso!");
            }
        };
    }
}