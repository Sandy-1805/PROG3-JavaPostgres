package com.productmanagement.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/product_management_db";
    private static final String USER = "product_manager_user";
    private static final String PASSWORD = "123456";
    
    public static Connection getDBConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver PostgreSQL non trouvé!");
            e.printStackTrace();
        }
        
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void testConnection() {
        try (Connection conn = getDBConnection()) {
            if (conn != null) {
                System.out.println("Connexion à PostgreSQL réussie!");
            } else {
                System.out.println("Échec de la connexion!");
            }
        } catch (SQLException e) {
            System.err.println("Erreur de connexion: " + e.getMessage());
            System.err.println("Vérifiez que:");
            System.err.println("1. PostgreSQL est démarré");
            System.err.println("2. La base 'product_management_db' existe");
            System.err.println("3. L'utilisateur 'product_manager_user' existe");
        }
    }
}