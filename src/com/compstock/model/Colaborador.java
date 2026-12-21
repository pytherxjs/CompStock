package com.compstock.model;

public class Colaborador {
    private int idColaborador;
    private String cpfColaborador;
    private String nomeColaborador;
    private String emailColaborador;
    private String setorColaborador;
    private Perfil perfil;

    public Colaborador() {}

    public Colaborador(int idColaborador, String cpfColaborador, String nomeColaborador,
                       String emailColaborador, String setorColaborador, Perfil perfil) {
        this.idColaborador = idColaborador;
        this.cpfColaborador = cpfColaborador;
        this.nomeColaborador = nomeColaborador;
        this.emailColaborador = emailColaborador;
        this.setorColaborador = setorColaborador;
        this.perfil = perfil;
    }

    public int getIdColaborador() { return idColaborador; }
    public void setIdColaborador(int idColaborador) { this.idColaborador = idColaborador; }

    public String getCpfColaborador() { return cpfColaborador; }
    public void setCpfColaborador(String cpfColaborador) { this.cpfColaborador = cpfColaborador; }

    public String getNomeColaborador() { return nomeColaborador; }
    public void setNomeColaborador(String nomeColaborador) { this.nomeColaborador = nomeColaborador; }

    public String getEmailColaborador() { return emailColaborador; }
    public void setEmailColaborador(String emailColaborador) { this.emailColaborador = emailColaborador; }

    public String getSetorColaborador() { return setorColaborador; }
    public void setSetorColaborador(String setorColaborador) { this.setorColaborador = setorColaborador; }

    public Perfil getPerfil() { return perfil; }
    public void setPerfil(Perfil perfil) { this.perfil = perfil; }
}
