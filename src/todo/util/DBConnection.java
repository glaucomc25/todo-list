/*
 * Classe que cria a connection
 **/


package todo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String DB_PATH = "/home/glauco/Projects/todo-list/db/todo.db";
    private static final String JDBC_URL = "jdbc:sqlite:" + DB_PATH;

    // Retorna uma conexão com o banco SQLite
    public static Connection getConnection() throws SQLException {
        try {
            // Força o carregamento do driver SQLite
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver SQLite não encontrado!");
            e.printStackTrace();
            throw new SQLException(e);
        }

        // Retorna a conexão
        return DriverManager.getConnection(JDBC_URL);
    }
}