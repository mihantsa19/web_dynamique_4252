package model;

import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/parc_info";
    private static final String USER = "parc_user";
    private static final String PASSWORD = "parc123";
    
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Pilote PostgreSQL non trouve !");
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}