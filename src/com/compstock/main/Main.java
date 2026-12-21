package com.compstock.main;

import com.compstock.model.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Perfil perfilAdmin = new Perfil(1, "Administrador de TI");
        Colaborador colab = new Colaborador(
            1, "123.456.789-00", "Pyther Cardoso",
            "pyther@empresa.com.br", "TI", perfilAdmin
        );

        Ativo notebook = new Ativo(
            1, "PAT001", "SN987654321", "Notebook",
            "Samsung", "Galaxy Book2", "Em uso", "Sala TI"
        );

        Movimentacao mov = new Movimentacao(
            1, notebook, colab, "Entrega",
            LocalDate.now(), "Equipamento entregue configurado."
        );

        Chamado chamado = new Chamado(
            1, colab, "Instalação de software", "Instalar Eclipse IDE",
            "Média", "Aberto", LocalDate.now(), null
        );

        System.out.println("Movimentação registrada: " + mov.getAtivo().getModeloAtivo()
                + " -> " + mov.getColaborador().getNomeColaborador());
        System.out.println("Chamado #" + chamado.getIdChamado() + ": " + chamado.getTituloChamado());
    }
}
