package org.example;

import java.time.LocalDate;

public class EquipeDTO {

    private Integer id;
    private String nome;
    private String sigla;
    private String modalidade;
    private String categoria;
    private String capitao;
    private String tecnico;
    private int quantidadeDeAtletas;
    private LocalDate fundacao;
    private String status;

    public EquipeDTO() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSigla() { return sigla; }
    public void setSigla(String sigla) { this.sigla = sigla; }

    public String getModalidade() { return modalidade; }
    public void setModalidade(String modalidade) { this.modalidade = modalidade; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getCapitao() { return capitao; }
    public void setCapitao(String capitao) { this.capitao = capitao; }

    public String getTecnico() { return tecnico; }
    public void setTecnico(String tecnico) { this.tecnico = tecnico; }

    public int getQuantidadeDeAtletas() { return quantidadeDeAtletas; }
    public void setQuantidadeDeAtletas(int quantidadeDeAtletas) { this.quantidadeDeAtletas = quantidadeDeAtletas; }

    public LocalDate getFundacao() { return fundacao; }
    public void setFundacao(LocalDate fundacao) { this.fundacao = fundacao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "EquipeDTO{id=" + id + ", nome='" + nome + "', sigla='" + sigla +
               "', modalidade='" + modalidade + "', categoria='" + categoria +
               "', capitao='" + capitao + "', tecnico='" + tecnico +
               "', quantidadeDeAtletas=" + quantidadeDeAtletas +
               ", fundacao=" + fundacao + ", status='" + status + "'}";
    }
}
