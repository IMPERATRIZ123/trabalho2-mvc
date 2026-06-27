package br.com.lbi.controller;

import br.com.lbi.model.Matricula;
import br.com.lbi.service.MatriculaService;

import java.math.BigDecimal;

public class MatriculaController {

    private final MatriculaService matriculaService = new MatriculaService();

    public Matricula matricular(int idAluno, int idCurso, BigDecimal valor) {
        try {
            Matricula m = matriculaService.matricular(idAluno, idCurso, valor);
            System.out.println("[OK] Matrícula realizada: " + m);
            return m;
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getMessage());
            return null;
        }
    }
}
