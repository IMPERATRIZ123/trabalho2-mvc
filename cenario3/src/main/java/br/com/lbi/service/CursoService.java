package br.com.lbi.service;

import br.com.lbi.model.Curso;
import br.com.lbi.repository.CursoRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class CursoService {

    private final CursoRepository cursoRepository = new CursoRepository();

    public Curso cadastrar(String nome, String descricao, int cargaHoraria, int vagasTotais) throws SQLException {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome do curso é obrigatório.");
        if (vagasTotais <= 0)
            throw new IllegalArgumentException("O número de vagas deve ser maior que zero.");
        return cursoRepository.salvar(new Curso(nome.trim(), descricao, cargaHoraria, vagasTotais));
    }

    public Optional<Curso> buscarPorId(int id) throws SQLException {
        return cursoRepository.buscarPorId(id);
    }

    public List<Curso> listarTodos() throws SQLException {
        return cursoRepository.listarTodos();
    }

    public List<Curso> listarPorAluno(int idAluno) throws SQLException {
        return cursoRepository.listarPorAluno(idAluno);
    }

    public void atualizar(Curso curso) throws SQLException {
        cursoRepository.atualizar(curso);
    }

    public void deletar(int id) throws SQLException {
        cursoRepository.deletar(id);
    }
}
