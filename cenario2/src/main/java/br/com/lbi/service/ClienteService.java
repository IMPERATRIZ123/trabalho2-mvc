package br.com.lbi.service;

import br.com.lbi.model.Cliente;
import br.com.lbi.repository.ClienteRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ClienteService {

    private final ClienteRepository clienteRepository = new ClienteRepository();

    public Cliente cadastrar(String nome, String telefone) throws SQLException {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome do cliente é obrigatório.");
        if (telefone == null || telefone.isBlank())
            throw new IllegalArgumentException("Telefone do cliente é obrigatório.");
        return clienteRepository.salvar(new Cliente(nome.trim(), telefone.trim()));
    }

    public Optional<Cliente> buscarPorId(int id) throws SQLException {
        return clienteRepository.buscarPorId(id);
    }

    public List<Cliente> listarTodos() throws SQLException {
        return clienteRepository.listarTodos();
    }

    public void atualizar(Cliente cliente) throws SQLException {
        clienteRepository.atualizar(cliente);
    }

    public void deletar(int id) throws SQLException {
        clienteRepository.deletar(id);
    }
}
