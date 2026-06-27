package br.com.lbi.repository;

import br.com.lbi.model.OrdemServico;
import br.com.lbi.util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrdemServicoRepository {

    public OrdemServico salvar(OrdemServico os) throws SQLException {
        String sql = "INSERT INTO ordem_servico (id_veiculo, descricao, valor, status) VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, os.getIdVeiculo());
            ps.setString(2, os.getDescricao());
            ps.setBigDecimal(3, os.getValor());
            ps.setString(4, os.getStatus().name());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) os.setId(rs.getInt("id"));
        }
        return os;
    }

    public Optional<OrdemServico> buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM ordem_servico WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapear(rs));
        }
        return Optional.empty();
    }

    public List<OrdemServico> listarTodos() throws SQLException {
        List<OrdemServico> lista = new ArrayList<>();
        String sql = "SELECT * FROM ordem_servico ORDER BY id";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    // RN05 — histórico de ordens de um veículo
    public List<OrdemServico> listarPorVeiculo(int idVeiculo) throws SQLException {
        List<OrdemServico> lista = new ArrayList<>();
        String sql = "SELECT * FROM ordem_servico WHERE id_veiculo = ? ORDER BY id";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idVeiculo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    public void atualizar(OrdemServico os) throws SQLException {
        String sql = "UPDATE ordem_servico SET id_veiculo = ?, descricao = ?, valor = ?, status = ? WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, os.getIdVeiculo());
            ps.setString(2, os.getDescricao());
            ps.setBigDecimal(3, os.getValor());
            ps.setString(4, os.getStatus().name());
            ps.setInt(5, os.getId());
            ps.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM ordem_servico WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private OrdemServico mapear(ResultSet rs) throws SQLException {
        return new OrdemServico(
            rs.getInt("id"),
            rs.getInt("id_veiculo"),
            rs.getString("descricao"),
            rs.getBigDecimal("valor"),
            OrdemServico.Status.valueOf(rs.getString("status"))
        );
    }
}
