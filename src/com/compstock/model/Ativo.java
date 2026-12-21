package com.compstock.model;

public class Ativo {
    private int idAtivo;
    private String numeroPatrimonio;
    private String numeroSerie;
    private String tipoAtivo;
    private String marcaAtivo;
    private String modeloAtivo;
    private String statusAtivo;
    private String localizacaoAtual;

    public Ativo() {}

    public Ativo(int idAtivo, String numeroPatrimonio, String numeroSerie, String tipoAtivo,
                 String marcaAtivo, String modeloAtivo, String statusAtivo, String localizacaoAtual) {
        this.idAtivo = idAtivo;
        this.numeroPatrimonio = numeroPatrimonio;
        this.numeroSerie = numeroSerie;
        this.tipoAtivo = tipoAtivo;
        this.marcaAtivo = marcaAtivo;
        this.modeloAtivo = modeloAtivo;
        this.statusAtivo = statusAtivo;
        this.localizacaoAtual = localizacaoAtual;
    }

    public int getIdAtivo() { return idAtivo; }
    public void setIdAtivo(int idAtivo) { this.idAtivo = idAtivo; }

    public String getNumeroPatrimonio() { return numeroPatrimonio; }
    public void setNumeroPatrimonio(String numeroPatrimonio) { this.numeroPatrimonio = numeroPatrimonio; }

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }

    public String getTipoAtivo() { return tipoAtivo; }
    public void setTipoAtivo(String tipoAtivo) { this.tipoAtivo = tipoAtivo; }

    public String getMarcaAtivo() { return marcaAtivo; }
    public void setMarcaAtivo(String marcaAtivo) { this.marcaAtivo = marcaAtivo; }

    public String getModeloAtivo() { return modeloAtivo; }
    public void setModeloAtivo(String modeloAtivo) { this.modeloAtivo = modeloAtivo; }

    public String getStatusAtivo() { return statusAtivo; }
    public void setStatusAtivo(String statusAtivo) { this.statusAtivo = statusAtivo; }

    public String getLocalizacaoAtual() { return localizacaoAtual; }
    public void setLocalizacaoAtual(String localizacaoAtual) { this.localizacaoAtual = localizacaoAtual; }
}
