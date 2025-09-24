package model;

import java.sql.*;
import java.util.*;

public class UsuarioModel extends Database {
    public UsuarioModel() {
        super();
        try {
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS usuarios (id INTEGER PRIMARY KEY, nome TEXT, email TEXT)");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela usuarios: " + e.getMessage());
        }
    }

    public void criar(String nome, String email) {
        try {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO usuarios (nome, email) VALUES (?, ?)");
            ps.setString(1, nome);
            ps.setString(2, email);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao criar usuário: " + e.getMessage());
        }
    }

    public List<Map<String, String>> listar() {
        List<Map<String, String>> usuarios = new ArrayList<>();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM usuarios");
            while (rs.next()) {
                Map<String, String> usuario = new HashMap<>();
                usuario.put("id", String.valueOf(rs.getInt("id")));
                usuario.put("nome", rs.getString("nome"));
                usuario.put("email", rs.getString("email"));
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar usuários: " + e.getMessage());
        }
        return usuarios;
    }

    public void deletar(int id) {
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM usuarios WHERE id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao deletar usuário: " + e.getMessage());
        }
    }

    // Listar eventos em que o usuário está inscrito
    public List<Map<String, String>> listarEventosInscrito(int usuarioId) {
        List<Map<String, String>> eventos = new ArrayList<>();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT e.id, e.nome, e.data, e.local FROM eventos e " +
                "JOIN inscricoes i ON e.id = i.evento_id WHERE i.usuario_id = ?");
            ps.setInt(1, usuarioId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, String> evento = new HashMap<>();
                evento.put("id", String.valueOf(rs.getInt("id")));
                evento.put("nome", rs.getString("nome"));
                evento.put("data", rs.getString("data"));
                evento.put("local", rs.getString("local"));
                eventos.add(evento);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar eventos inscritos: " + e.getMessage());
        }
        return eventos;
    }
}
