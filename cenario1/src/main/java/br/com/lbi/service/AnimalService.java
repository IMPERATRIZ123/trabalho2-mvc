package br.com.lbi.service;

import br.com.lbi.model.Animal;
import br.com.lbi.repository.AnimalRepository;
import br.com.lbi.repository.TutorRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class AnimalService {

    private final AnimalRepository animalRepository = new AnimalRepository();
    private final TutorRepository tutorRepository   = new TutorRepository();

    public Animal cadastrar(String nome, String especie, String raca, int idTutor) throws SQLException {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome do animal é obrigatório.");
        if (especie == null || especie.isBlank())
            throw new IllegalArgumentException("Espécie do animal é obrigatória.");
        if (raca == null || raca.isBlank())
            throw new IllegalArgumentException("Raça do animal é obrigatória.");

        // RN04 — tutor deve existir
        tutorRepository.buscarPorId(idTutor)
            .orElseThrow(() -> new IllegalArgumentException("Tutor com id " + idTutor + " não encontrado."));

        Animal animal = new Animal(nome.trim(), especie.trim(), raca.trim(), idTutor);
        return animalRepository.salvar(animal);
    }

    public Optional<Animal> buscarPorId(int id) throws SQLException {
        return animalRepository.buscarPorId(id);
    }

    public List<Animal> listarTodos() throws SQLException {
        return animalRepository.listarTodos();
    }

    // RN06 — listar animais de um tutor
    public List<Animal> listarPorTutor(int idTutor) throws SQLException {
        return animalRepository.listarPorTutor(idTutor);
    }

    public void atualizar(Animal animal) throws SQLException {
        animalRepository.atualizar(animal);
    }

    public void deletar(int id) throws SQLException {
        animalRepository.deletar(id);
    }
}
