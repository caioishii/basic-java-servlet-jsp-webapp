package br.ufscar.dc.dsw.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final String URL = System.getenv().getOrDefault("DB_URL", "jdbc:h2:~/prova_dsw1;MODE=MySQL;DB_CLOSE_DELAY=-1");
    private static final String USER = System.getenv().getOrDefault("DB_USER", "sa");
    private static final String PASS = System.getenv().getOrDefault("DB_PASS", "");

    static {
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver H2 não encontrado no classpath.", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
