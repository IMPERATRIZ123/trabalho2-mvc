package br.com.lbi.service;

import br.com.lbi.model.Consulta;
import br.com.lbi.repository.AnimalRepository;
import br.com.lbi.repository.ConsultaRepository;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ConsultaService {

    private final ConsultaRepository consultaRepository = new ConsultaRepository();
    private final AnimalRepository animalRepository     = new AnimalRepository();

    public Consulta registrar(int idAnimal, LocalDate data, String motivo, BigDecimal valor) throws SQLException {
        // RN02 — animal deve estar cadastrado
        animalRepository.buscarPorId(idAnimal)
            .orElseThrow(() -> new IllegalArgumentException("Animal com id " + idAnimal + " não encontrado."));

        // RN03 — valor não pode ser negativo
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("O valor da consulta não pode ser negativo.");

        if (motivo == null || motivo.isBlank())
            throw new IllegalArgumentException("O motivo da consulta é obrigatório.");

        Consulta consulta = new Consulta(idAnimal, data, motivo.trim(), valor);
        return consultaRepository.salvar(consulta);
    }

    public Optional<Consulta> buscarPorId(int id) throws SQLException {
        return consultaRepository.buscarPorId(id);
    }

    public List<Consulta> listarTodos() throws SQLException {
        return consultaRepository.listarTodos();
    }

    // RN05 — histórico de consultas de um animal
    public List<Consulta> listarPorAnimal(int idAnimal) throws SQLException {
        return consultaRepository.listarPorAnimal(idAnimal);
    }

    public void atualizar(Consulta consulta) throws SQLException {
        if (consulta.getValor().compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("O valor da consulta não pode ser negativo.");
        consultaRepository.atualizar(consulta);
    }

    public void deletar(int id) throws SQLException {
        consultaRepository.deletar(id);
    }
}
