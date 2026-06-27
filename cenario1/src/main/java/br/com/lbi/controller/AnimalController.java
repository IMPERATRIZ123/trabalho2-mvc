package br.com.lbi.controller;

import br.com.lbi.model.Animal;
import br.com.lbi.service.AnimalService;

import java.sql.SQLException;
import java.util.List;

public class AnimalController {

    private final AnimalService animalService = new AnimalService();

    public Animal cadastrar(String nome, String especie, String raca, int idTutor) {
        try {
            Animal animal = animalService.cadastrar(nome, especie, raca, idTutor);
            System.out.println("[OK] Animal cadastrado: " + animal);
            return animal;
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getMessage());
            return null;
        }
    }

    public void listarTodos() {
        try {
            List<Animal> lista = animalService.listarTodos();
            System.out.println("=== Animais cadastrados ===");
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }
}
