package br.com.lbi.repository;

import br.com.lbi.model.Matricula;
import br.com.lbi.util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MatriculaRepository {

    public Matricula salvar(Matricula matricula) throws SQLException {
        String sql = "INSERT INTO matricula (id_aluno, id_curso, data_matricula, valor) " +
                     "VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, matricula.getIdAluno());
            ps.setInt(2, matricula.getIdCurso());
            ps.setDate(3, Date.valueOf(matricula.getDataMatricula()));
            ps.setBigDecimal(4, matricula.getValor());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) matricula.setId(rs.getInt("id"));
        }
        return matricula;
    }

    public Optional<Matricula> buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM matricula WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapear(rs));
        }
        return Optional.empty();
    }

    // RN02 — verificar se matrícula duplicada existe
    public boolean existeMatricula(int idAluno, int idCurso) throws SQLException {
        String sql = "SELECT 1 FROM matricula WHERE id_aluno = ? AND id_curso = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAluno);
            ps.setInt(2, idCurso);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
    }

    public List<Matricula> listarTodos() throws SQLException {
        List<Matricula> lista = new ArrayList<>();
        String sql = "SELECT * FROM matricula ORDER BY id";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM matricula WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Matricula mapear(ResultSet rs) throws SQLException {
        return new Matricula(
            rs.getInt("id"),
            rs.getInt("id_aluno"),
            rs.getInt("id_curso"),
            rs.getDate("data_matricula").toLocalDate(),
            rs.getBigDecimal("valor")
        );
    }
}
