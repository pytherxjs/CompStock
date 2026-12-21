package com.compstock.controller;

import com.compstock.model.Colaborador;
import com.compstock.model.PerfilPermissao;
import java.util.ArrayList;
import java.util.List;

public class ColaboradorController {
    private List<Colaborador> colaboradores = new ArrayList<>();
    private List<PerfilPermissao> permissoes = new ArrayList<>();

    public void cadastrarColaborador(Colaborador colaborador) {
        if (colaborador.getCpfColaborador() == null || colaborador.getPerfil() == null) {
            throw new IllegalArgumentException("CPF e Perfil são obrigatórios.");
        }
        colaboradores.add(colaborador);
    }

    public List<Colaborador> listarColaboradores() {
        return colaboradores;
    }

    public void atribuirPermissao(PerfilPermissao permissao) {
        permissoes.add(permissao);
    }

    public boolean verificarPermissao(Colaborador colaborador, String chaveFuncionalidade) {
        for (PerfilPermissao pp : permissoes) {
            boolean mesmoPerfil = pp.getPerfil().getIdPerfil() == colaborador.getPerfil().getIdPerfil();
            boolean mesmaFunc = pp.getFuncionalidade().getChaveFuncionalidade().equalsIgnoreCase(chaveFuncionalidade);
            if (mesmoPerfil && mesmaFunc && !pp.getNivelPermissao().equalsIgnoreCase("Nenhum")) {
                return true;
            }
        }
        return false;
    }
}
