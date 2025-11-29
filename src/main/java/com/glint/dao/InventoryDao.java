package com.glint.dao;

import com.glint.dto.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InventoryDao {
    public InventoryDao() {
        String sql = "CREATE TABLE IF NOT EXISTS PRODUCT(" +
                "id INT PRIMARY KEY AUTO_INCREMENT," +
                "name VARCHAR(50), " +
                "category VARCHAR(50), " +
                "price DOUBLE, " +
                "quantity INT)";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addProduct(Product product) {
        String sql = "INSERT INTO product(name, category, price, quantity) VALUES(?, ?, ?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, product.getName());
            stmt.setString(2, product.getCategory());
            stmt.setDouble(3, product.getPrice());
            stmt.setInt(4, product.getQuantity());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Product> listAllProducts() {
        String sql = "SELECT * FROM PRODUCT";
        List<Product> products = new ArrayList<>();
        try (Connection con = DBConnection.getConnection(); PreparedStatement stmt = con.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Product product = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                );
                products.add(product);
            }
            return products;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
