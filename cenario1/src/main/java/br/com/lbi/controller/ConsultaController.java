package br.com.lbi.controller;

import br.com.lbi.model.Consulta;
import br.com.lbi.service.ConsultaService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class ConsultaController {

    private final ConsultaService consultaService = new ConsultaService();

    public Consulta registrar(int idAnimal, LocalDate data, String motivo, BigDecimal valor) {
        try {
            Consulta consulta = consultaService.registrar(idAnimal, data, motivo, valor);
            System.out.println("[OK] Consulta registrada: " + consulta);
            return consulta;
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getMessage());
            return null;
        }
    }

    public void listarHistoricoAnimal(int idAnimal) {
        try {
            List<Consulta> lista = consultaService.listarPorAnimal(idAnimal);
            System.out.println("=== Histórico de consultas — animal id=" + idAnimal + " ===");
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    public void listarTodos() {
        try {
            List<Consulta> lista = consultaService.listarTodos();
            System.out.println("=== Todas as consultas ===");
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }
}
