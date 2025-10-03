package com.example.abrigo.repository;

import com.example.abrigo.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {

    // Requisito 2: Listar animais não adotados, ordenados pela data de entrada
    List<Animal> findByAdotadoFalseOrderByDataEntradaAbrigoAsc();

    // Requisito 3: Listar animais adotados
    List<Animal> findByAdotadoTrue();

    // Exercício 2: Contar animais resgatados por funcionário em um período
    // O retorno pode ser um List<Object[]> ou um DTO personalizado para melhor clareza.
    // Usaremos um List<Object[]> para simplicidade aqui, mas um DTO seria mais robusto.
    @Query("SELECT f.nome, COUNT(a.id) FROM Animal a JOIN a.funcionarioResgate f WHERE a.dataEntradaAbrigo BETWEEN :dataInicio AND :dataFim GROUP BY f.nome")
    List<Object[]> countAnimalsRescuedByEmployeeBetweenDates(@Param("dataInicio") LocalDate dataInicio, @Param("dataFim") LocalDate dataFim);

    // Outra forma de fazer o Exercício 2, talvez mais flexível retornando diretamente o Funcionario
    // Poderíamos fazer um Map<Funcionario, Long> no serviço, processando uma lista de animais
    List<Animal> findByFuncionarioResgateIdAndDataEntradaAbrigoBetween(Long funcionarioId, LocalDate dataInicio, LocalDate dataFim);
}