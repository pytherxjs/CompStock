package com.compstock.model;

public class PerfilPermissao {
    private Perfil perfil;
    private Funcionalidade funcionalidade;
    private String nivelPermissao;

    public PerfilPermissao() {}

    public PerfilPermissao(Perfil perfil, Funcionalidade funcionalidade, String nivelPermissao) {
        this.perfil = perfil;
        this.funcionalidade = funcionalidade;
        this.nivelPermissao = nivelPermissao;
    }

    public Perfil getPerfil() { return perfil; }
    public void setPerfil(Perfil perfil) { this.perfil = perfil; }

    public Funcionalidade getFuncionalidade() { return funcionalidade; }
    public void setFuncionalidade(Funcionalidade funcionalidade) { this.funcionalidade = funcionalidade; }

    public String getNivelPermissao() { return nivelPermissao; }
    public void setNivelPermissao(String nivelPermissao) { this.nivelPermissao = nivelPermissao; }
}
