package br.com.lbi.model;

public class Curso {

    private int id;
    private String nome;
    private String descricao;
    private int cargaHoraria;
    private int vagasTotais;
    private int vagasDisponiveis;

    public Curso() {}

    public Curso(String nome, String descricao, int cargaHoraria, int vagasTotais) {
        this.nome              = nome;
        this.descricao         = descricao;
        this.cargaHoraria      = cargaHoraria;
        this.vagasTotais       = vagasTotais;
        this.vagasDisponiveis  = vagasTotais; // inicia com todas disponíveis
    }

    public Curso(int id, String nome, String descricao, int cargaHoraria, int vagasTotais, int vagasDisponiveis) {
        this.id                = id;
        this.nome              = nome;
        this.descricao         = descricao;
        this.cargaHoraria      = cargaHoraria;
        this.vagasTotais       = vagasTotais;
        this.vagasDisponiveis  = vagasDisponiveis;
    }

    public int getId()                           { return id; }
    public void setId(int id)                    { this.id = id; }
    public String getNome()                      { return nome; }
    public void setNome(String nome)             { this.nome = nome; }
    public String getDescricao()                 { return descricao; }
    public void setDescricao(String descricao)   { this.descricao = descricao; }
    public int getCargaHoraria()                 { return cargaHoraria; }
    public void setCargaHoraria(int ch)          { this.cargaHoraria = ch; }
    public int getVagasTotais()                  { return vagasTotais; }
    public void setVagasTotais(int vt)           { this.vagasTotais = vt; }
    public int getVagasDisponiveis()             { return vagasDisponiveis; }
    public void setVagasDisponiveis(int vd)      { this.vagasDisponiveis = vd; }

    @Override
    public String toString() {
        return "Curso{id=" + id + ", nome='" + nome + "', cargaHoraria=" + cargaHoraria +
               ", vagasTotais=" + vagasTotais + ", vagasDisponiveis=" + vagasDisponiveis + "}";
    }
}
