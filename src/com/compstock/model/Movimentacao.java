package com.compstock.model;

import java.time.LocalDate;

public class Movimentacao {
    private int idMovimentacao;
    private Ativo ativo;
    private Colaborador colaborador;
    private String tipoMovimentacao;
    private LocalDate dataMovimentacao;
    private String observacoesMovimentacao;

    public Movimentacao() {}

    public Movimentacao(int idMovimentacao, Ativo ativo, Colaborador colaborador,
                        String tipoMovimentacao, LocalDate dataMovimentacao, String observacoesMovimentacao) {
        this.idMovimentacao = idMovimentacao;
        this.ativo = ativo;
        this.colaborador = colaborador;
        this.tipoMovimentacao = tipoMovimentacao;
        this.dataMovimentacao = dataMovimentacao;
        this.observacoesMovimentacao = observacoesMovimentacao;
    }

    public int getIdMovimentacao() { return idMovimentacao; }
    public void setIdMovimentacao(int idMovimentacao) { this.idMovimentacao = idMovimentacao; }

    public Ativo getAtivo() { return ativo; }
    public void setAtivo(Ativo ativo) { this.ativo = ativo; }

    public Colaborador getColaborador() { return colaborador; }
    public void setColaborador(Colaborador colaborador) { this.colaborador = colaborador; }

    public String getTipoMovimentacao() { return tipoMovimentacao; }
    public void setTipoMovimentacao(String tipoMovimentacao) { this.tipoMovimentacao = tipoMovimentacao; }

    public LocalDate getDataMovimentacao() { return dataMovimentacao; }
    public void setDataMovimentacao(LocalDate dataMovimentacao) { this.dataMovimentacao = dataMovimentacao; }

    public String getObservacoesMovimentacao() { return observacoesMovimentacao; }
    public void setObservacoesMovimentacao(String observacoesMovimentacao) { this.observacoesMovimentacao = observacoesMovimentacao; }
}
