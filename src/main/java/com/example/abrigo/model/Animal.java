package com.example.abrigo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Entity
@Data // Gera getters, setters, toString, equals e hashCode
@NoArgsConstructor // Gera construtor sem argumentos
@AllArgsConstructor // Gera construtor com todos os argumentos
@Table(name = "animais") // Define o nome da tabela no BD
public class Animal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incremento para ID
    private Long id;

    private String nomeProvisorio;

    private Integer idadeEstimadaAnos; // Idade em anos para simplicidade

    private String raca;

    @Enumerated(EnumType.STRING) // Armazena o enum como String no BD
    private Porte porte; // PEQUENO, MEDIO, GRANDE

    private LocalDate dataEntradaAbrigo;

    private LocalDate dataAdocao; // Pode ser null se não adotado

    @Column(length = 1000) // Aumenta o tamanho da coluna para descrições mais longas
    private String descricaoCondicoesChegada;

    @ManyToOne(fetch = FetchType.LAZY) // Muitos animais para um funcionário
    @JoinColumn(name = "funcionario_resgate_id") // Coluna de chave estrangeira
    private Funcionario funcionarioResgate; // Quem resgatou o animal

    private LocalDate dataObito; // Pode ser null

    private boolean adotado; // Campo derivado da dataAdocao, mas útil para consultas rápidas

    // Enum para Porte do animal
    public enum Porte {
        PEQUENO,
        MEDIO,
        GRANDE
    }

    // Método para atualizar o status de adotado
    @PrePersist @PreUpdate // Chamado antes de persistir ou atualizar
    public void updateAdotadoStatus() {
        this.adotado = (this.dataAdocao != null);
    }
}