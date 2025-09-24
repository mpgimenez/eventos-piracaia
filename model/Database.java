package model;

import java.sql.*;

public abstract class Database {
    protected Connection conn;

    public Database() {
        try {
            System.out.println("Tentando estabelecer conexão com o banco de dados...");
            conn = DriverManager.getConnection("jdbc:sqlite:eventos-db.sqlite");
            System.out.println("Conexão com o banco estabelecida.");
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco: " + e.getMessage());
            e.printStackTrace();
        }
    }

    protected void close() {
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            System.out.println("Erro ao fechar conexão: " + e.getMessage());
        }
    }
}
