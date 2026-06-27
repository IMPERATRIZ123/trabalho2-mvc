package br.com.lbi.service;

import br.com.lbi.model.Veiculo;
import br.com.lbi.repository.ClienteRepository;
import br.com.lbi.repository.VeiculoRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class VeiculoService {

    private final VeiculoRepository veiculoRepository = new VeiculoRepository();
    private final ClienteRepository clienteRepository = new ClienteRepository();

    public Veiculo cadastrar(String placa, String modelo, int ano, int idCliente) throws SQLException {
        if (placa == null || placa.isBlank())
            throw new IllegalArgumentException("Placa do veículo é obrigatória.");
        if (modelo == null || modelo.isBlank())
            throw new IllegalArgumentException("Modelo do veículo é obrigatório.");

        // RN06 — cliente deve existir
        clienteRepository.buscarPorId(idCliente)
            .orElseThrow(() -> new IllegalArgumentException("Cliente com id " + idCliente + " não encontrado."));

        return veiculoRepository.salvar(new Veiculo(placa.toUpperCase().trim(), modelo.trim(), ano, idCliente));
    }

    public Optional<Veiculo> buscarPorId(int id) throws SQLException {
        return veiculoRepository.buscarPorId(id);
    }

    public List<Veiculo> listarTodos() throws SQLException {
        return veiculoRepository.listarTodos();
    }

    public List<Veiculo> listarPorCliente(int idCliente) throws SQLException {
        return veiculoRepository.listarPorCliente(idCliente);
    }

    public void atualizar(Veiculo veiculo) throws SQLException {
        veiculoRepository.atualizar(veiculo);
    }

    public void deletar(int id) throws SQLException {
        veiculoRepository.deletar(id);
    }
}
