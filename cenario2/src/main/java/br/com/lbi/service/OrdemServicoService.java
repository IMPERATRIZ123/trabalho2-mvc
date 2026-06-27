package br.com.lbi.service;

import br.com.lbi.model.OrdemServico;
import br.com.lbi.repository.OrdemServicoRepository;
import br.com.lbi.repository.VeiculoRepository;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class OrdemServicoService {

    private final OrdemServicoRepository osRepository     = new OrdemServicoRepository();
    private final VeiculoRepository      veiculoRepository = new VeiculoRepository();

    public OrdemServico abrir(int idVeiculo, String descricao, BigDecimal valor) throws SQLException {
        // RN02 — veículo deve estar cadastrado
        veiculoRepository.buscarPorId(idVeiculo)
            .orElseThrow(() -> new IllegalArgumentException("Veículo com id " + idVeiculo + " não encontrado."));

        // RN03 — valor não pode ser negativo
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("O valor do serviço não pode ser negativo.");

        if (descricao == null || descricao.isBlank())
            throw new IllegalArgumentException("A descrição do problema é obrigatória.");

        return osRepository.salvar(new OrdemServico(idVeiculo, descricao.trim(), valor));
    }

    public void concluir(int id) throws SQLException {
        OrdemServico os = osRepository.buscarPorId(id)
            .orElseThrow(() -> new IllegalArgumentException("Ordem de serviço com id " + id + " não encontrada."));
        os.setStatus(OrdemServico.Status.CONCLUIDA);
        osRepository.atualizar(os);
    }

    public Optional<OrdemServico> buscarPorId(int id) throws SQLException {
        return osRepository.buscarPorId(id);
    }

    public List<OrdemServico> listarTodos() throws SQLException {
        return osRepository.listarTodos();
    }

    // RN05 — histórico de manutenções de um veículo
    public List<OrdemServico> listarPorVeiculo(int idVeiculo) throws SQLException {
        return osRepository.listarPorVeiculo(idVeiculo);
    }

    public void deletar(int id) throws SQLException {
        osRepository.deletar(id);
    }
}
