package com.example.abrigo.service;

import com.example.abrigo.model.Animal;
import com.example.abrigo.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AnimalService {

    @Autowired
    private AnimalRepository animalRepository;

    @Autowired
    private FuncionarioService funcionarioService; // Para associar funcionários existentes

    public List<Animal> findAll() {
        return animalRepository.findAll();
    }

    public Optional<Animal> findById(Long id) {
        return animalRepository.findById(id);
    }

    public Animal save(Animal animal) {
        // Validação básica: garantir que o funcionário de resgate exista
        if (animal.getFuncionarioResgate() != null && animal.getFuncionarioResgate().getId() != null) {
            funcionarioService.findById(animal.getFuncionarioResgate().getId())
                .ifPresent(animal::setFuncionarioResgate);
        } else {
            // Se o funcionário não for fornecido ou não existir, defina como null ou trate o erro
            animal.setFuncionarioResgate(null);
        }
        return animalRepository.save(animal);
    }

    public void deleteById(Long id) {
        animalRepository.deleteById(id);
    }

    // Requisito 2: Listar animais não adotados
    public List<Animal> findNonAdoptedAnimals() {
        return animalRepository.findByAdotadoFalseOrderByDataEntradaAbrigoAsc();
    }

    // Requisito 3: Listar animais adotados
    public List<Animal> findAdoptedAnimals() {
        return animalRepository.findByAdotadoTrue();
    }

    /**
     * Exercício 2: Retorna a quantidade de animais resgatados por cada funcionário
     * em um determinado intervalo de datas.
     * O intervalo máximo de datas é de um ano.
     *
     * @param dataInicio Data de início do intervalo.
     * @param dataFim Data de fim do intervalo.
     * @return Um mapa onde a chave é o nome do funcionário e o valor é a contagem de animais resgatados.
     * @throws IllegalArgumentException Se o intervalo de datas exceder um ano.
     */
    public Map<String, Long> countAnimalsRescuedByEmployee(LocalDate dataInicio, LocalDate dataFim) {
        // Validação do intervalo máximo de datas (um ano)
        if (dataInicio.isAfter(dataFim)) {
            throw new IllegalArgumentException("A data de início não pode ser posterior à data de fim.");
        }
        if (dataInicio.plusYears(1).isBefore(dataFim)) {
            throw new IllegalArgumentException("O intervalo de datas não pode exceder um ano.");
        }

        List<Object[]> result = animalRepository.countAnimalsRescuedByEmployeeBetweenDates(dataInicio, dataFim);

        // Convertendo o resultado da query para um Map legível
        return result.stream()
                .collect(Collectors.toMap(
                    arr -> (String) arr[0], // Nome do funcionário
                    arr -> (Long) arr[1]    // Contagem
                ));
    }
}