package com.compstock.model;

import java.time.LocalDate;

public class Documentacao {
    private int idDocumentacao;
    private String tituloDocumento;
    private String descricaoDocumento;
    private String caminhoArquivoUrl;
    private LocalDate dataAtualizacao;

    public Documentacao() {}

    public Documentacao(int idDocumentacao, String tituloDocumento, String descricaoDocumento,
                        String caminhoArquivoUrl, LocalDate dataAtualizacao) {
        this.idDocumentacao = idDocumentacao;
        this.tituloDocumento = tituloDocumento;
        this.descricaoDocumento = descricaoDocumento;
        this.caminhoArquivoUrl = caminhoArquivoUrl;
        this.dataAtualizacao = dataAtualizacao;
    }

    public int getIdDocumentacao() { return idDocumentacao; }
    public void setIdDocumentacao(int idDocumentacao) { this.idDocumentacao = idDocumentacao; }

    public String getTituloDocumento() { return tituloDocumento; }
    public void setTituloDocumento(String tituloDocumento) { this.tituloDocumento = tituloDocumento; }

    public String getDescricaoDocumento() { return descricaoDocumento; }
    public void setDescricaoDocumento(String descricaoDocumento) { this.descricaoDocumento = descricaoDocumento; }

    public String getCaminhoArquivoUrl() { return caminhoArquivoUrl; }
    public void setCaminhoArquivoUrl(String caminhoArquivoUrl) { this.caminhoArquivoUrl = caminhoArquivoUrl; }

    public LocalDate getDataAtualizacao() { return dataAtualizacao; }
    public void setDataAtualizacao(LocalDate dataAtualizacao) { this.dataAtualizacao = dataAtualizacao; }
}
