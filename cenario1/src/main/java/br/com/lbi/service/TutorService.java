package br.com.lbi.service;

import br.com.lbi.model.Tutor;
import br.com.lbi.repository.TutorRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class TutorService {

    private final TutorRepository tutorRepository = new TutorRepository();

    public Tutor cadastrar(String nome, String endereco, String telefone) throws SQLException {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome do tutor é obrigatório.");
        if (endereco == null || endereco.isBlank())
            throw new IllegalArgumentException("Endereço do tutor é obrigatório.");
        if (telefone == null || telefone.isBlank())
            throw new IllegalArgumentException("Telefone do tutor é obrigatório.");

        Tutor tutor = new Tutor(nome.trim(), endereco.trim(), telefone.trim());
        return tutorRepository.salvar(tutor);
    }

    public Optional<Tutor> buscarPorId(int id) throws SQLException {
        return tutorRepository.buscarPorId(id);
    }

    public List<Tutor> listarTodos() throws SQLException {
        return tutorRepository.listarTodos();
    }

    public void atualizar(Tutor tutor) throws SQLException {
        if (tutor.getNome() == null || tutor.getNome().isBlank())
            throw new IllegalArgumentException("Nome do tutor é obrigatório.");
        tutorRepository.atualizar(tutor);
    }

    public void deletar(int id) throws SQLException {
        tutorRepository.deletar(id);
    }
}
