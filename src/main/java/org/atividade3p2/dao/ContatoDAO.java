package org.atividade3p2.dao;

import org.atividade3p2.model.Contato;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {

    private static final String URL = "jdbc:postgresql://localhost:5432/agenda";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres"; // troque se for diferente

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }


    public void salvarContato(Contato contato) {
        String sql = "INSERT INTO contatos (id, nome, telefone, email) VALUES (?, ?, ?, ?)";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, contato.getId());
            stmt.setString(2, contato.getNome());
            stmt.setString(3, contato.getTelefone());
            stmt.setString(4, contato.getEmail());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public List<Contato> listarContatos() {
        List<Contato> lista = new ArrayList<>();
        String sql = "SELECT * FROM contatos ORDER BY id";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Contato c = new Contato(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("telefone"),
                        rs.getString("email")
                );
                lista.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }


    public void atualizarContato(Contato contato) {
        String sql = "UPDATE contatos SET nome=?, telefone=?, email=? WHERE id=?";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getTelefone());
            stmt.setString(3, contato.getEmail());
            stmt.setInt(4, contato.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void excluirContato(int id) {
        String sql = "DELETE FROM contatos WHERE id=?";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public int gerarNovoId() {
        String sql = "SELECT MAX(id) AS maxid FROM contatos";

        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                int maxId = rs.getInt("maxid");
                return maxId + 1;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 1; // se não tiver nenhum registro
    }
}
