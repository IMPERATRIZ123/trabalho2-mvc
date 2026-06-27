package br.com.lbi.service;

import br.com.lbi.model.Aluno;
import br.com.lbi.repository.AlunoRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class AlunoService {

    private final AlunoRepository alunoRepository = new AlunoRepository();

    public Aluno cadastrar(String nome, String email, String telefone) throws SQLException {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome do aluno é obrigatório.");
        if (email == null || email.isBlank())
            throw new IllegalArgumentException("E-mail do aluno é obrigatório.");
        if (telefone == null || telefone.isBlank())
            throw new IllegalArgumentException("Telefone do aluno é obrigatório.");
        return alunoRepository.salvar(new Aluno(nome.trim(), email.trim().toLowerCase(), telefone.trim()));
    }

    public Optional<Aluno> buscarPorId(int id) throws SQLException {
        return alunoRepository.buscarPorId(id);
    }

    public List<Aluno> listarTodos() throws SQLException {
        return alunoRepository.listarTodos();
    }

    public List<Aluno> listarPorCurso(int idCurso) throws SQLException {
        return alunoRepository.listarPorCurso(idCurso);
    }

    public void atualizar(Aluno aluno) throws SQLException {
        alunoRepository.atualizar(aluno);
    }

    public void deletar(int id) throws SQLException {
        alunoRepository.deletar(id);
    }
}
