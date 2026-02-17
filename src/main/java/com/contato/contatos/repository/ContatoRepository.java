package com.contato.contatos.repository;

import com.contato.contatos.model.Contato;
import com.contato.contatos.utils.Conexao;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ContatoRepository {

    public Contato criarContato(Contato contato)throws SQLException{
        String query = """
                INSERT INTO contato (nome, numero)
                VALUES (?,?)
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){
             stmt.setString(1, contato.getNome());
             stmt.setString(2, contato.getNumero());
             stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()){
                contato.setId(rs.getInt(1));
            }
        }
        return contato;
    }

    public List<Contato> listarContatos()throws SQLException{
        List<Contato> contatos = new ArrayList<>();
        String query ="""
                SELECT id, nome, numero
                FROM contato
                """;

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while (rs.next()){
                contatos.add(new Contato(
                   rs.getInt("id"),
                   rs.getString("nome"),
                   rs.getString("numero")
                ));
            }
        }
        return contatos;
    }

    public Contato atualizarContato(Contato contato)throws SQLException{
        String query = """
                UPDATE contato
                SET nome = ?,
                numero = ?
                WHERE id = ?
                """;
        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString(1,contato.getNome());
            stmt.setString(2,contato.getNumero());
            stmt.setInt(3,contato.getId());
            stmt.executeUpdate();
        }
        return contato;
    }

    public void deletarPorId(int id)throws SQLException{
        String query = """
                DELETE FROM contato
                WHERE id =?
                """;
        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

}
