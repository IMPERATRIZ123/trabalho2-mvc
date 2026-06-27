package br.com.lbi.model;

import java.math.BigDecimal;

public class OrdemServico {

    public enum Status { ABERTA, CONCLUIDA }

    private int id;
    private int idVeiculo;
    private String descricao;
    private BigDecimal valor;
    private Status status;

    public OrdemServico() {}

    public OrdemServico(int idVeiculo, String descricao, BigDecimal valor) {
        this.idVeiculo = idVeiculo;
        this.descricao = descricao;
        this.valor     = valor;
        this.status    = Status.ABERTA;
    }

    public OrdemServico(int id, int idVeiculo, String descricao, BigDecimal valor, Status status) {
        this.id        = id;
        this.idVeiculo = idVeiculo;
        this.descricao = descricao;
        this.valor     = valor;
        this.status    = status;
    }

    public int getId()                       { return id; }
    public void setId(int id)                { this.id = id; }
    public int getIdVeiculo()                { return idVeiculo; }
    public void setIdVeiculo(int idVeiculo)  { this.idVeiculo = idVeiculo; }
    public String getDescricao()             { return descricao; }
    public void setDescricao(String d)       { this.descricao = d; }
    public BigDecimal getValor()             { return valor; }
    public void setValor(BigDecimal valor)   { this.valor = valor; }
    public Status getStatus()                { return status; }
    public void setStatus(Status status)     { this.status = status; }

    @Override
    public String toString() {
        return "OrdemServico{id=" + id + ", idVeiculo=" + idVeiculo + ", descricao='" + descricao + "', valor=" + valor + ", status=" + status + "}";
    }
}
