package com.splitfiscal_backend.repository;


import com.splitfiscal_backend.model.NotaFiscal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Anotação opcional para clareza
public interface NotaFiscalRepository extends JpaRepository<NotaFiscal, Long> {
    // Métodos personalizados, como `findByNumeroNf`, podem ser adicionados aqui
}
