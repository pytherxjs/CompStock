package com.compstock.controller;

import com.compstock.model.Ativo;
import java.util.ArrayList;
import java.util.List;

public class AtivoController {
    private List<Ativo> ativos = new ArrayList<>();

    public void cadastrarAtivo(Ativo ativo) {
        if (ativo.getNumeroPatrimonio() == null || ativo.getNumeroPatrimonio().isEmpty()) {
            throw new IllegalArgumentException("Número de patrimônio é obrigatório.");
        }
        ativos.add(ativo);
        // TODO: Chamar AtivoDAO.inserir(ativo)
    }

    public List<Ativo> listarAtivos() {
        return ativos;
    }

    public Ativo buscarPorId(int idAtivo) {
        for (Ativo a : ativos) {
            if (a.getIdAtivo() == idAtivo) {
                return a;
            }
        }
        return null;
    }

    public boolean atualizarStatus(int idAtivo, String novoStatus) {
        Ativo ativo = buscarPorId(idAtivo);
        if (ativo != null) {
            ativo.setStatusAtivo(novoStatus);
            return true;
        }
        return false;
    }
}
