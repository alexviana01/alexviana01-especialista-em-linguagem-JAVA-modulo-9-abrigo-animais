package com.example.abrigo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnimalResgateDTO {
    private String nomeFuncionario;
    private Long quantidadeResgatada;
}