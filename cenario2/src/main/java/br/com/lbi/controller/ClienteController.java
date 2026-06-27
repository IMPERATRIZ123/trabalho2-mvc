package br.com.lbi.controller;

import br.com.lbi.model.Cliente;
import br.com.lbi.service.ClienteService;

import java.sql.SQLException;
import java.util.List;

public class ClienteController {

    private final ClienteService clienteService = new ClienteService();

    public Cliente cadastrar(String nome, String telefone) {
        try {
            Cliente c = clienteService.cadastrar(nome, telefone);
            System.out.println("[OK] Cliente cadastrado: " + c);
            return c;
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getMessage());
            return null;
        }
    }

    public void listarTodos() {
        try {
            List<Cliente> lista = clienteService.listarTodos();
            System.out.println("=== Clientes cadastrados ===");
            lista.forEach(System.out::println);
        } catch (SQLException e) {
            System.out.println("[ERRO] " + e.getMessage());
        }
    }
}
