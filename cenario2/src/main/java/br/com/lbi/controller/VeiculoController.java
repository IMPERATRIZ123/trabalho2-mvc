package br.com.lbi.controller;

import br.com.lbi.model.Veiculo;
import br.com.lbi.service.VeiculoService;

import java.sql.SQLException;
import java.util.List;

public class VeiculoController {

    private final VeiculoService veiculoService = new VeiculoService();

    public Veiculo cadastrar(String placa, String modelo, int ano, int idCliente) {
        try {
            Veiculo v = veiculoService.cadastrar(placa, modelo, ano, idCliente);
            System.out.println("[OK] Veículo cadastrado: " + v);
            return v;
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getMessage());
            return null;
        }
    }

    public void listarTodos() {
        try {
            List<Veiculo> lista = veiculoService.listarTodos();
            System.out.println("=== Veículos cadastrados ===");
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }
}
