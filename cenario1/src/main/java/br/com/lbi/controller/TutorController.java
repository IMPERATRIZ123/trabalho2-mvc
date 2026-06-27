package br.com.lbi.controller;

import br.com.lbi.model.Animal;
import br.com.lbi.model.Tutor;
import br.com.lbi.service.AnimalService;
import br.com.lbi.service.TutorService;

import java.sql.SQLException;
import java.util.List;

public class TutorController {

    private final TutorService tutorService   = new TutorService();
    private final AnimalService animalService = new AnimalService();

    public Tutor cadastrar(String nome, String endereco, String telefone) {
        try {
            Tutor tutor = tutorService.cadastrar(nome, endereco, telefone);
            System.out.println("[OK] Tutor cadastrado: " + tutor);
            return tutor;
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getMessage());
            return null;
        }
    }

    public void listarTodos() {
        try {
            List<Tutor> lista = tutorService.listarTodos();
            System.out.println("=== Tutores cadastrados ===");
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    public void listarAnimaisDoTutor(int idTutor) {
        try {
            List<Animal> animais = animalService.listarPorTutor(idTutor);
            System.out.println("=== Animais do tutor id=" + idTutor + " ===");
            animais.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }
}
