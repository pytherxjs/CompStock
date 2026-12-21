package com.compstock.controller;

import com.compstock.model.Manutencao;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ManutencaoController {
    private List<Manutencao> manutencoes = new ArrayList<>();

    public void abrirManutencao(Manutencao manutencao) {
        manutencao.setStatusManutencao("Em andamento");
        manutencao.setDataAbertura(LocalDate.now());
        manutencao.getAtivo().setStatusAtivo("Em manutenção");
        manutencoes.add(manutencao);
    }

    public boolean concluirManutencao(int idManutencao, String servicoRealizado) {
        for (Manutencao m : manutencoes) {
            if (m.getIdManutencao() == idManutencao) {
                m.setServicoRealizado(servicoRealizado);
                m.setStatusManutencao("Concluída");
                m.setDataConclusao(LocalDate.now());
                m.getAtivo().setStatusAtivo("Disponível");
                return true;
            }
        }
        return false;
    }

    public List<Manutencao> listarManutencoes() {
        return manutencoes;
    }
}
