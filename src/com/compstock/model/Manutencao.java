package com.compstock.model;

import java.time.LocalDate;

public class Manutencao {
    private int idManutencao;
    private Ativo ativo;
    private String problemaRelatado;
    private String servicoRealizado;
    private String statusManutencao;
    private LocalDate dataAbertura;
    private LocalDate dataConclusao;

    public Manutencao() {}

    public Manutencao(int idManutencao, Ativo ativo, String problemaRelatado, String servicoRealizado,
                      String statusManutencao, LocalDate dataAbertura, LocalDate dataConclusao) {
        this.idManutencao = idManutencao;
        this.ativo = ativo;
        this.problemaRelatado = problemaRelatado;
        this.servicoRealizado = servicoRealizado;
        this.statusManutencao = statusManutencao;
        this.dataAbertura = dataAbertura;
        this.dataConclusao = dataConclusao;
    }

    public int getIdManutencao() { return idManutencao; }
    public void setIdManutencao(int idManutencao) { this.idManutencao = idManutencao; }

    public Ativo getAtivo() { return ativo; }
    public void setAtivo(Ativo ativo) { this.ativo = ativo; }

    public String getProblemaRelatado() { return problemaRelatado; }
    public void setProblemaRelatado(String problemaRelatado) { this.problemaRelatado = problemaRelatado; }

    public String getServicoRealizado() { return servicoRealizado; }
    public void setServicoRealizado(String servicoRealizado) { this.servicoRealizado = servicoRealizado; }

    public String getStatusManutencao() { return statusManutencao; }
    public void setStatusManutencao(String statusManutencao) { this.statusManutencao = statusManutencao; }

    public LocalDate getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDate dataAbertura) { this.dataAbertura = dataAbertura; }

    public LocalDate getDataConclusao() { return dataConclusao; }
    public void setDataConclusao(LocalDate dataConclusao) { this.dataConclusao = dataConclusao; }
}
