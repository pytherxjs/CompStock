package com.compstock.controller;

import com.compstock.model.Documentacao;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DocumentacaoController {
    private List<Documentacao> documentos = new ArrayList<>();

    public void adicionarDocumento(Documentacao doc) {
        doc.setDataAtualizacao(LocalDate.now());
        documentos.add(doc);
    }

    public List<Documentacao> listarDocumentos() {
        return documentos;
    }
}
