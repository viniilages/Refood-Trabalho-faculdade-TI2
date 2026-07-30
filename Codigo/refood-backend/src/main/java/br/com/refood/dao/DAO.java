
package br.com.refood.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DAO {

    protected Connection conexao;

    public DAO() {
        conexao = null;
    }

    public boolean conectar() {

        String driverName = "org.postgresql.Driver";
        String serverName = "localhost";
        String mydatabase = "refood";
        int porta = 5432;
        String url = "jdbc:postgresql://" + serverName + ":" + porta + "/" + mydatabase;

        String username = "postgres"; 
        String password = "123"; 

        boolean status = false;

        try {
            Class.forName(driverName);
            conexao = DriverManager.getConnection(url, username, password);
            status = true;
            System.out.println("Conectado ao PostgreSQL");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver não encontrado: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Erro na conexão: " + e.getMessage());
        }

        return status;
    }

    public boolean close() {
        boolean status = false;

        try {
            conexao.close();
            status = true;
        } catch (SQLException e) {
            System.out.println("Erro ao fechar conexão: " + e.getMessage());
        }

        return status;
    }
}