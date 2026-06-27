package br.com.lbi.controller;

import br.com.lbi.model.Aluno;
import br.com.lbi.model.Curso;
import br.com.lbi.service.AlunoService;
import br.com.lbi.service.CursoService;

import java.sql.SQLException;
import java.util.List;

public class CursoController {

    private final CursoService cursoService = new CursoService();
    private final AlunoService alunoService = new AlunoService();

    public Curso cadastrar(String nome, String descricao, int cargaHoraria, int vagas) {
        try {
            Curso c = cursoService.cadastrar(nome, descricao, cargaHoraria, vagas);
            System.out.println("[OK] Curso cadastrado: " + c);
            return c;
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getMessage());
            return null;
        }
    }

    public void listarTodos() {
        try {
            List<Curso> lista = cursoService.listarTodos();
            System.out.println("=== Cursos cadastrados ===");
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    // RN07 — alunos de um curso
    public void listarAlunosDoCurso(int idCurso) {
        try {
            List<Aluno> lista = alunoService.listarPorCurso(idCurso);
            System.out.println("=== Alunos matriculados no curso id=" + idCurso + " ===");
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }
}
