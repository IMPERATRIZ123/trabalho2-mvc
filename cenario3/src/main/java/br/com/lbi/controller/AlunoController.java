package br.com.lbi.controller;

import br.com.lbi.model.Aluno;
import br.com.lbi.service.AlunoService;
import br.com.lbi.service.CursoService;
import br.com.lbi.model.Curso;

import java.sql.SQLException;
import java.util.List;

public class AlunoController {

    private final AlunoService alunoService = new AlunoService();
    private final CursoService cursoService = new CursoService();

    public Aluno cadastrar(String nome, String email, String telefone) {
        try {
            Aluno a = alunoService.cadastrar(nome, email, telefone);
            System.out.println("[OK] Aluno cadastrado: " + a);
            return a;
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getMessage());
            return null;
        }
    }

    public void listarTodos() {
        try {
            List<Aluno> lista = alunoService.listarTodos();
            System.out.println("=== Alunos cadastrados ===");
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    // RN08 — cursos de um aluno
    public void listarCursosDoAluno(int idAluno) {
        try {
            List<Curso> lista = cursoService.listarPorAluno(idAluno);
            System.out.println("=== Cursos do aluno id=" + idAluno + " ===");
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }
}
