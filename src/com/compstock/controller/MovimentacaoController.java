package com.compstock.controller;

import com.compstock.model.Ativo;
import com.compstock.model.Colaborador;
import com.compstock.model.Movimentacao;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MovimentacaoController {
    private List<Movimentacao> movimentacoes = new ArrayList<>();

    public void registrarMovimentacao(int id, Ativo ativo, Colaborador colaborador,
                                      String tipo, String novaLocalizacao, String observacoes) {
        if (ativo == null || colaborador == null) {
            throw new IllegalArgumentException("Ativo e Colaborador devem ser informados.");
        }

        Movimentacao mov = new Movimentacao(id, ativo, colaborador, tipo, LocalDate.now(), observacoes);
        movimentacoes.add(mov);

        // Regra de negócio: atualiza localização e status do ativo
        ativo.setLocalizacaoAtual(novaLocalizacao);
        if (tipo.equalsIgnoreCase("Entrega")) {
            ativo.setStatusAtivo("Em uso");
        } else if (tipo.equalsIgnoreCase("Devolução")) {
            ativo.setStatusAtivo("Disponível");
        }
    }

    public List<Movimentacao> listarMovimentacoes() {
        return movimentacoes;
    }
}
