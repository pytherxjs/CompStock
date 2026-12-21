package com.compstock.model;

import java.time.LocalDate;

public class Chamado {
    private int idChamado;
    private Colaborador colaboradorSolicitante;
    private String tituloChamado;
    private String descricaoChamado;
    private String prioridadeChamado;
    private String statusChamado;
    private LocalDate dataAbertura;
    private LocalDate dataFechamento;

    public Chamado() {}

    public Chamado(int idChamado, Colaborador colaboradorSolicitante, String tituloChamado,
                   String descricaoChamado, String prioridadeChamado, String statusChamado,
                   LocalDate dataAbertura, LocalDate dataFechamento) {
        this.idChamado = idChamado;
        this.colaboradorSolicitante = colaboradorSolicitante;
        this.tituloChamado = tituloChamado;
        this.descricaoChamado = descricaoChamado;
        this.prioridadeChamado = prioridadeChamado;
        this.statusChamado = statusChamado;
        this.dataAbertura = dataAbertura;
        this.dataFechamento = dataFechamento;
    }

    public int getIdChamado() { return idChamado; }
    public void setIdChamado(int idChamado) { this.idChamado = idChamado; }

    public Colaborador getColaboradorSolicitante() { return colaboradorSolicitante; }
    public void setColaboradorSolicitante(Colaborador colaboradorSolicitante) { this.colaboradorSolicitante = colaboradorSolicitante; }

    public String getTituloChamado() { return tituloChamado; }
    public void setTituloChamado(String tituloChamado) { this.tituloChamado = tituloChamado; }

    public String getDescricaoChamado() { return descricaoChamado; }
    public void setDescricaoChamado(String descricaoChamado) { this.descricaoChamado = descricaoChamado; }

    public String getPrioridadeChamado() { return prioridadeChamado; }
    public void setPrioridadeChamado(String prioridadeChamado) { this.prioridadeChamado = prioridadeChamado; }

    public String getStatusChamado() { return statusChamado; }
    public void setStatusChamado(String statusChamado) { this.statusChamado = statusChamado; }

    public LocalDate getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDate dataAbertura) { this.dataAbertura = dataAbertura; }

    public LocalDate getDataFechamento() { return dataFechamento; }
    public void setDataFechamento(LocalDate dataFechamento) { this.dataFechamento = dataFechamento; }
}
