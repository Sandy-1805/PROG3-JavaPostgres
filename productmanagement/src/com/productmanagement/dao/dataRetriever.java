package com.productmanagement.dao;

import com.productmanagement.model.Category;
import com.productmanagement.model.Product;
import com.productmanagement.util.DBConnection;
import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class dataRetriever {
    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT id, name FROM Product_Category ORDER BY name";

        try (Connection conn = DBConnection.getDBConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                categories.add(new Category(id, name));
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la récupération des catégories: " + e.getMessage());
        }
        return categories;
    }


    public List<Product> getAllProductList(int page, int size) {
        List<Product> products = new ArrayList<>();
        int offset = (page - 1) * size;

        String sql = "SELECT p.id, p.name, p.price, p.creation_datetime, " +
                     "pc.id as category_id, pc.name as category_name " +
                     "FROM Product p " +
                     "LEFT JOIN Product_category pc ON p.id = pc.product_id " +
                     "ORDER BY p.id " +
                     "LIMIT ? OFFSET ?";

         try (Connection conn = DBConnection.getDBConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, size);
            pstmt.setInt(2, offset);    
        } 
        catch (SQLException e) {
            System.err.println("Erreur lors de la récupération paginée des produits: " + e.getMessage());
        }

        return products;
    }

    public List<Product> getProductsByCriteria(String productName, String categoryName, 
                                              Instant creationMin, Instant creationMax) {
        List<Product> products = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT p.id, p.name, p.price, p.creation_datetime, " +
            "pc.id as category_id, pc.name as category_name " +
            "FROM Product p " +
            "LEFT JOIN Product_category pc ON p.id = pc.product_id " +
            "WHERE 1=1"
        );
        
        List<Object> parameters = new ArrayList<>();

        if (productName != null && !productName.trim().isEmpty()) {
            sql.append(" AND p.name ILIKE ?");
            parameters.add("%" + productName + "%");
        }
        
        if (categoryName != null && !categoryName.trim().isEmpty()) {
            sql.append(" AND pc.name ILIKE ?");
            parameters.add("%" + categoryName + "%");
        }
        
        if (creationMin != null) {
            sql.append(" AND p.creation_datetime >= ?");
            parameters.add(Timestamp.from(creationMin));
        }
        
        if (creationMax != null) {
            sql.append(" AND p.creation_datetime <= ?");
            parameters.add(Timestamp.from(creationMax));
        }
        
        sql.append(" ORDER BY p.id");
        
        try (Connection conn = DBConnection.getDBConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < parameters.size(); i++) {
                pstmt.setObject(i + 1, parameters.get(i));
            }
            
        } 
        catch (SQLException e) {
            System.err.println("Erreur lors du filtrage des produits: " + e.getMessage());
        }
        
        return products;
    }

    public List<Product> getProductsByCriteria(String productName, String categoryName,
                                              Instant creationMin, Instant creationMax,
                                              int page, int size) {
        List<Product> products = new ArrayList<>();
        int offset = (page - 1) * size;

        StringBuilder sql = new StringBuilder(
            "SELECT p.id, p.name, p.price, p.creation_datetime, " +
            "pc.id as category_id, pc.name as category_name " +
            "FROM Product p " +
            "LEFT JOIN Product_category pc ON p.id = pc.product_id " +
            "WHERE 1=1"
        );
        
        List<Object> parameters = new ArrayList<>();

        if (productName != null && !productName.trim().isEmpty()) {
            sql.append(" AND p.name ILIKE ?");
            parameters.add("%" + productName + "%");
        }
        
        if (categoryName != null && !categoryName.trim().isEmpty()) {
            sql.append(" AND pc.name ILIKE ?");
            parameters.add("%" + categoryName + "%");
        }
        
        if (creationMin != null) {
            sql.append(" AND p.creation_datetime >= ?");
            parameters.add(Timestamp.from(creationMin));
        }
        
        if (creationMax != null) {
            sql.append(" AND p.creation_datetime <= ?");
            parameters.add(Timestamp.from(creationMax));
        }
        
        sql.append(" ORDER BY p.id LIMIT ? OFFSET ?");
        parameters.add(size);
        parameters.add(offset);
        
        try (Connection conn = DBConnection.getDBConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < parameters.size(); i++) {
                pstmt.setObject(i + 1, parameters.get(i));
            }
 
        } 
        catch (SQLException e) {
            System.err.println("Erreur lors du filtrage paginé des produits: " + e.getMessage());
        }
        
        return products;
    }
}
