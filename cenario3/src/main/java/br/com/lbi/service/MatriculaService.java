package br.com.lbi.service;

import br.com.lbi.model.Curso;
import br.com.lbi.model.Matricula;
import br.com.lbi.repository.AlunoRepository;
import br.com.lbi.repository.CursoRepository;
import br.com.lbi.repository.MatriculaRepository;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class MatriculaService {

    private final MatriculaRepository matriculaRepository = new MatriculaRepository();
    private final AlunoRepository     alunoRepository     = new AlunoRepository();
    private final CursoRepository     cursoRepository     = new CursoRepository();

    public Matricula matricular(int idAluno, int idCurso, BigDecimal valor) throws SQLException {
        // RN03 — aluno deve existir
        alunoRepository.buscarPorId(idAluno)
            .orElseThrow(() -> new IllegalArgumentException("Aluno com id " + idAluno + " não encontrado."));

        // RN04 — curso deve existir
        Curso curso = cursoRepository.buscarPorId(idCurso)
            .orElseThrow(() -> new IllegalArgumentException("Curso com id " + idCurso + " não encontrado."));

        // RN01 — curso não pode estar sem vagas
        if (curso.getVagasDisponiveis() <= 0)
            throw new IllegalStateException("Não há vagas disponíveis no curso '" + curso.getNome() + "'.");

        // RN02 — matrícula duplicada não permitida
        if (matriculaRepository.existeMatricula(idAluno, idCurso))
            throw new IllegalStateException("Aluno já está matriculado neste curso.");

        // RN05 — valor não pode ser negativo
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("O valor da matrícula não pode ser negativo.");

        Matricula matricula = new Matricula(idAluno, idCurso, LocalDate.now(), valor);
        matricula = matriculaRepository.salvar(matricula);

        // RN06 — decrementar vaga após matrícula bem-sucedida
        cursoRepository.decrementarVaga(idCurso);

        return matricula;
    }

    public Optional<Matricula> buscarPorId(int id) throws SQLException {
        return matriculaRepository.buscarPorId(id);
    }

    public List<Matricula> listarTodos() throws SQLException {
        return matriculaRepository.listarTodos();
    }

    public void deletar(int id) throws SQLException {
        matriculaRepository.deletar(id);
    }
}
