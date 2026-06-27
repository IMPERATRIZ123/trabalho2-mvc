package br.com.lbi.repository;

import br.com.lbi.model.Curso;
import br.com.lbi.util.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CursoRepository {

    public Curso salvar(Curso curso) throws SQLException {
        String sql = "INSERT INTO curso (nome, descricao, carga_horaria, vagas_totais, vagas_disponiveis) " +
                     "VALUES (?, ?, ?, ?, ?) RETURNING id";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, curso.getNome());
            ps.setString(2, curso.getDescricao());
            ps.setInt(3, curso.getCargaHoraria());
            ps.setInt(4, curso.getVagasTotais());
            ps.setInt(5, curso.getVagasDisponiveis());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) curso.setId(rs.getInt("id"));
        }
        return curso;
    }

    public Optional<Curso> buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM curso WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return Optional.of(mapear(rs));
        }
        return Optional.empty();
    }

    public List<Curso> listarTodos() throws SQLException {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT * FROM curso ORDER BY id";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    // RN08 — cursos em que um aluno está matriculado
    public List<Curso> listarPorAluno(int idAluno) throws SQLException {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT c.* FROM curso c " +
                     "JOIN matricula m ON c.id = m.id_curso " +
                     "WHERE m.id_aluno = ? ORDER BY c.nome";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAluno);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    // RN06 — decrementa vagas_disponiveis após matrícula
    public void decrementarVaga(int idCurso) throws SQLException {
        String sql = "UPDATE curso SET vagas_disponiveis = vagas_disponiveis - 1 WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCurso);
            ps.executeUpdate();
        }
    }

    public void atualizar(Curso curso) throws SQLException {
        String sql = "UPDATE curso SET nome = ?, descricao = ?, carga_horaria = ?, " +
                     "vagas_totais = ?, vagas_disponiveis = ? WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, curso.getNome());
            ps.setString(2, curso.getDescricao());
            ps.setInt(3, curso.getCargaHoraria());
            ps.setInt(4, curso.getVagasTotais());
            ps.setInt(5, curso.getVagasDisponiveis());
            ps.setInt(6, curso.getId());
            ps.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM curso WHERE id = ?";
        try (Connection conn = Conexao.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Curso mapear(ResultSet rs) throws SQLException {
        return new Curso(
            rs.getInt("id"),
            rs.getString("nome"),
            rs.getString("descricao"),
            rs.getInt("carga_horaria"),
            rs.getInt("vagas_totais"),
            rs.getInt("vagas_disponiveis")
        );
    }
}
