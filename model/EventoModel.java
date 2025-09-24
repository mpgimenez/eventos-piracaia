package model;

import java.sql.*;
import java.util.*;

public class EventoModel extends Database {
    public EventoModel() {
        super();
        try {
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS eventos (id INTEGER PRIMARY KEY, nome TEXT, data TEXT, local TEXT)");
            // Criação da tabela de inscrições
            stmt.execute("CREATE TABLE IF NOT EXISTS inscricoes (usuario_id INTEGER, evento_id INTEGER, PRIMARY KEY(usuario_id, evento_id))");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela eventos/inscricoes: " + e.getMessage());
        }
    }

    public void criar(String nome, String data, String local) {
        try {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO eventos (nome, data, local) VALUES (?, ?, ?)");
            ps.setString(1, nome);
            ps.setString(2, data);
            ps.setString(3, local);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao criar evento: " + e.getMessage());
        }
    }

    public List<Map<String, String>> listar() {
        List<Map<String, String>> eventos = new ArrayList<>();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM eventos");
            while (rs.next()) {
                Map<String, String> evento = new HashMap<>();
                evento.put("id", String.valueOf(rs.getInt("id")));
                evento.put("nome", rs.getString("nome"));
                evento.put("data", rs.getString("data"));
                evento.put("local", rs.getString("local"));
                eventos.add(evento);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar eventos: " + e.getMessage());
        }
        return eventos;
    }

    public void deletar(int id) {
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM eventos WHERE id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao deletar evento: " + e.getMessage());
        }
    }

    // Inscrever usuário em evento
    public void inscreverUsuario(int usuarioId, int eventoId) {
        try {
            PreparedStatement ps = conn.prepareStatement("INSERT OR IGNORE INTO inscricoes (usuario_id, evento_id) VALUES (?, ?)");
            ps.setInt(1, usuarioId);
            ps.setInt(2, eventoId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao inscrever usuário: " + e.getMessage());
        }
    }

    // Desinscrever usuário de evento
    public void desinscreverUsuario(int usuarioId, int eventoId) {
        try {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM inscricoes WHERE usuario_id = ? AND evento_id = ?");
            ps.setInt(1, usuarioId);
            ps.setInt(2, eventoId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao desinscrever usuário: " + e.getMessage());
        }
    }

    // Listar usuários inscritos em um evento
    public List<Map<String, String>> listarInscritos(int eventoId) {
        List<Map<String, String>> inscritos = new ArrayList<>();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT u.id, u.nome, u.email FROM usuarios u " +
                "JOIN inscricoes i ON u.id = i.usuario_id WHERE i.evento_id = ?");
            ps.setInt(1, eventoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, String> usuario = new HashMap<>();
                usuario.put("id", String.valueOf(rs.getInt("id")));
                usuario.put("nome", rs.getString("nome"));
                usuario.put("email", rs.getString("email"));
                inscritos.add(usuario);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar inscritos: " + e.getMessage());
        }
        return inscritos;
    }
}
