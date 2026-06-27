package br.com.lbi.repository;

import br.com.lbi.model.Consulta;
import br.com.lbi.util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ConsultaRepository {

    public Consulta salvar(Consulta consulta) throws SQLException {
        String sql = "INSERT INTO consulta (id_animal, data, motivo, valor) VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, consulta.getIdAnimal());
            ps.setDate(2, Date.valueOf(consulta.getData()));
            ps.setString(3, consulta.getMotivo());
            ps.setBigDecimal(4, consulta.getValor());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) consulta.setId(rs.getInt("id"));
        }
        return consulta;
    }

    public Optional<Consulta> buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM consulta WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapear(rs));
        }
        return Optional.empty();
    }

    public List<Consulta> listarTodos() throws SQLException {
        List<Consulta> lista = new ArrayList<>();
        String sql = "SELECT * FROM consulta ORDER BY data DESC";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    // RN05 — histórico de consultas de um animal específico
    public List<Consulta> listarPorAnimal(int idAnimal) throws SQLException {
        List<Consulta> lista = new ArrayList<>();
        String sql = "SELECT * FROM consulta WHERE id_animal = ? ORDER BY data DESC";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAnimal);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    public void atualizar(Consulta consulta) throws SQLException {
        String sql = "UPDATE consulta SET id_animal = ?, data = ?, motivo = ?, valor = ? WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, consulta.getIdAnimal());
            ps.setDate(2, Date.valueOf(consulta.getData()));
            ps.setString(3, consulta.getMotivo());
            ps.setBigDecimal(4, consulta.getValor());
            ps.setInt(5, consulta.getId());
            ps.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM consulta WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Consulta mapear(ResultSet rs) throws SQLException {
        return new Consulta(
            rs.getInt("id"),
            rs.getInt("id_animal"),
            rs.getDate("data").toLocalDate(),
            rs.getString("motivo"),
            rs.getBigDecimal("valor")
        );
    }
}
