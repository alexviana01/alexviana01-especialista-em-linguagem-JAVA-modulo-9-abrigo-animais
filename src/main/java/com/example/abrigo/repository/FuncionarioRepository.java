package com.example.abrigo.repository;

import com.example.abrigo.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
    // Spring Data JPA já fornece métodos CRUD básicos (save, findById, findAll, delete)
    // Podemos adicionar métodos personalizados aqui, se necessário.
}