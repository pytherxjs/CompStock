package com.compstock.controller;

import com.compstock.model.Chamado;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ChamadoController {
    private List<Chamado> chamados = new ArrayList<>();

    public void abrirChamado(Chamado chamado) {
        chamado.setStatusChamado("Aberto");
        chamado.setDataAbertura(LocalDate.now());
        chamado.setDataFechamento(null);
        chamados.add(chamado);
    }

    public boolean fecharChamado(int idChamado) {
        for (Chamado c : chamados) {
            if (c.getIdChamado() == idChamado) {
                c.setStatusChamado("Fechado");
                c.setDataFechamento(LocalDate.now());
                return true;
            }
        }
        return false;
    }

    public List<Chamado> listarChamados() {
        return chamados;
    }
}
