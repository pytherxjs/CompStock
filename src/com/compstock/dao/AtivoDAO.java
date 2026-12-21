package com.compstock.dao;

import com.compstock.model.Ativo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AtivoDAO {

    public void inserir(Ativo ativo) throws SQLException {
        String sql = "INSERT INTO Ativo (NumeroPatrimonio, NumeroSerie, TipoAtivo, MarcaAtivo, " +
                     "ModeloAtivo, StatusAtivo, LocalizacaoAtual) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ativo.getNumeroPatrimonio());
            stmt.setString(2, ativo.getNumeroSerie());
            stmt.setString(3, ativo.getTipoAtivo());
            stmt.setString(4, ativo.getMarcaAtivo());
            stmt.setString(5, ativo.getModeloAtivo());
            stmt.setString(6, ativo.getStatusAtivo());
            stmt.setString(7, ativo.getLocalizacaoAtual());
            stmt.executeUpdate();
        }
    }

    public List<Ativo> listarTodos() throws SQLException {
        List<Ativo> lista = new ArrayList<>();
        String sql = "SELECT * FROM Ativo";

        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Ativo a = new Ativo(
                    rs.getInt("idAtivo"),
                    rs.getString("NumeroPatrimonio"),
                    rs.getString("NumeroSerie"),
                    rs.getString("TipoAtivo"),
                    rs.getString("MarcaAtivo"),
                    rs.getString("ModeloAtivo"),
                    rs.getString("StatusAtivo"),
                    rs.getString("LocalizacaoAtual")
                );
                lista.add(a);
            }
        }
        return lista;
    }
}
