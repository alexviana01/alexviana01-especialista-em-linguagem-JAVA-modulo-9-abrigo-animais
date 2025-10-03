package com.example.abrigo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data // Gera getters, setters, toString, equals e hashCode
@NoArgsConstructor // Gera construtor sem argumentos
@AllArgsConstructor // Gera construtor com todos os argumentos
@Table(name = "funcionarios") // Define o nome da tabela no BD
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incremento para ID
    private Long id;
    private String nome;
    private String cargo; // Ex: "Resgatador", "Veterinário"

    // Pode adicionar outros campos relevantes para funcionário
}