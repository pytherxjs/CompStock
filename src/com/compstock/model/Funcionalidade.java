package com.compstock.model;

public class Funcionalidade {
    private int idFuncionalidade;
    private String chaveFuncionalidade;
    private String nomeExibicao;

    public Funcionalidade() {}

    public Funcionalidade(int idFuncionalidade, String chaveFuncionalidade, String nomeExibicao) {
        this.idFuncionalidade = idFuncionalidade;
        this.chaveFuncionalidade = chaveFuncionalidade;
        this.nomeExibicao = nomeExibicao;
    }

    public int getIdFuncionalidade() { return idFuncionalidade; }
    public void setIdFuncionalidade(int idFuncionalidade) { this.idFuncionalidade = idFuncionalidade; }

    public String getChaveFuncionalidade() { return chaveFuncionalidade; }
    public void setChaveFuncionalidade(String chaveFuncionalidade) { this.chaveFuncionalidade = chaveFuncionalidade; }

    public String getNomeExibicao() { return nomeExibicao; }
    public void setNomeExibicao(String nomeExibicao) { this.nomeExibicao = nomeExibicao; }
}
