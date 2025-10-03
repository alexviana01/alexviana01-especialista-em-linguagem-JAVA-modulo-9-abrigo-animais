package com.example.abrigo.controller;

import com.example.abrigo.model.Animal;
import com.example.abrigo.service.AnimalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/animais")
public class AnimalController {

    @Autowired
    private AnimalService animalService;

    @GetMapping
    public List<Animal> getAllAnimais() {
        return animalService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Animal> getAnimalById(@PathVariable Long id) {
        return animalService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Animal> createAnimal(@RequestBody Animal animal) {
        // Lógica para garantir que 'adotado' é calculado corretamente na entrada
        if (animal.getDataAdocao() != null) {
            animal.setAdotado(true);
        } else {
            animal.setAdotado(false);
        }
        Animal savedAnimal = animalService.save(animal);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAnimal);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Animal> updateAnimal(@PathVariable Long id, @RequestBody Animal animal) {
        return animalService.findById(id)
                .map(existingAnimal -> {
                    animal.setId(id); // Garante que o ID do animal a ser atualizado é o correto
                    if (animal.getDataAdocao() != null) {
                        animal.setAdotado(true);
                    } else {
                        animal.setAdotado(false);
                    }
                    return ResponseEntity.ok(animalService.save(animal));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnimal(@PathVariable Long id) {
        if (animalService.findById(id).isPresent()) {
            animalService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // Requisito 2: Listar animais não adotados
    @GetMapping("/nao-adotados")
    public List<Animal> getNonAdoptedAnimals() {
        return animalService.findNonAdoptedAnimals();
    }

    // Requisito 3: Listar animais adotados
    @GetMapping("/adotados")
    public List<Animal> getAdoptedAnimals() {
        return animalService.findAdoptedAnimals();
    }

    // Exercício 2: Nova API para contar animais resgatados por funcionário em um período
    @GetMapping("/resgate-por-funcionario")
    public ResponseEntity<Map<String, Long>> getAnimalsRescuedByEmployee(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {
        try {
            Map<String, Long> result = animalService.countAnimalsRescuedByEmployee(dataInicio, dataFim);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}