package br.com.lbi.controller;

import br.com.lbi.model.OrdemServico;
import br.com.lbi.service.OrdemServicoService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class OrdemServicoController {

    private final OrdemServicoService osService = new OrdemServicoService();

    public OrdemServico abrir(int idVeiculo, String descricao, BigDecimal valor) {
        try {
            OrdemServico os = osService.abrir(idVeiculo, descricao, valor);
            System.out.println("[OK] Ordem de serviço aberta: " + os);
            return os;
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getMessage());
            return null;
        }
    }

    public void concluir(int id) {
        try {
            osService.concluir(id);
            System.out.println("[OK] Ordem de serviço id=" + id + " concluída.");
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }

    public void listarHistoricoVeiculo(int idVeiculo) {
        try {
            List<OrdemServico> lista = osService.listarPorVeiculo(idVeiculo);
            System.out.println("=== Histórico de ordens — veículo id=" + idVeiculo + " ===");
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }
}
