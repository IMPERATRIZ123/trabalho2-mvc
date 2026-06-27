package br.com.lbi;

import br.com.lbi.controller.AlunoController;
import br.com.lbi.controller.CursoController;
import br.com.lbi.controller.MatriculaController;
import br.com.lbi.model.Aluno;
import br.com.lbi.model.Curso;
import br.com.lbi.model.Matricula;

import java.math.BigDecimal;

/**
 * Simulação do fluxo completo:
 *   Aluno → Curso → Matrícula
 *
 * Antes de executar, crie o banco no PostgreSQL:
 *   CREATE DATABASE escola_cursos;
 * E rode os CREATEs do README.md.
 * Ajuste usuário/senha em util/Conexao.java se necessário.
 */
public class Main {

    public static void main(String[] args) {

        AlunoController     alunoCtrl     = new AlunoController();
        CursoController     cursoCtrl     = new CursoController();
        MatriculaController matriculaCtrl = new MatriculaController();

        System.out.println("========================================");
        System.out.println("   SISTEMA DE ESCOLA DE CURSOS LIVRES");
        System.out.println("========================================\n");

        // 1. Cadastrar alunos
        System.out.println("--- 1. Cadastrando alunos ---");
        Aluno aluno1 = alunoCtrl.cadastrar("Ana Lima",   "ana@email.com",   "(44) 91111-0001");
        Aluno aluno2 = alunoCtrl.cadastrar("Bruno Melo", "bruno@email.com", "(44) 92222-0002");

        // 2. Cadastrar curso com apenas 1 vaga
        System.out.println("\n--- 2. Cadastrando curso (1 vaga) ---");
        Curso curso = cursoCtrl.cadastrar(
            "Java para Iniciantes",
            "Introdução à linguagem Java com foco em orientação a objetos.",
            40,
            1  // apenas 1 vaga — para testar RN01
        );

        // 3. Matricular aluno1 — deve funcionar
        System.out.println("\n--- 3. Matriculando aluno1 (deve funcionar) ---");
        Matricula m1 = matriculaCtrl.matricular(aluno1.getId(), curso.getId(), new BigDecimal("299.90"));

        // 4. Tentar matricular aluno1 novamente — deve falhar (RN02: duplicada)
        System.out.println("\n--- 4. Tentando matricular aluno1 novamente (deve falhar — RN02) ---");
        matriculaCtrl.matricular(aluno1.getId(), curso.getId(), new BigDecimal("299.90"));

        // 5. Tentar matricular aluno2 — deve falhar (RN01: sem vagas)
        System.out.println("\n--- 5. Tentando matricular aluno2 sem vagas (deve falhar — RN01) ---");
        matriculaCtrl.matricular(aluno2.getId(), curso.getId(), new BigDecimal("299.90"));

        // 6. Tentar matricular com valor negativo — deve falhar (RN05)
        System.out.println("\n--- 6. Tentando matricular com valor negativo (deve falhar — RN05) ---");
        matriculaCtrl.matricular(aluno2.getId(), curso.getId(), new BigDecimal("-50.00"));

        // 7. Listar alunos do curso
        System.out.println("\n--- 7. Alunos matriculados no curso ---");
        cursoCtrl.listarAlunosDoCurso(curso.getId());

        // 8. Listar cursos do aluno1
        System.out.println("\n--- 8. Cursos do aluno1 ---");
        alunoCtrl.listarCursosDoAluno(aluno1.getId());

        System.out.println("\n========================================");
        System.out.println("Simulação concluída com sucesso!");
        System.out.println("========================================");
    }
}
