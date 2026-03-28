package com.inventory.dao;

import com.inventory.model.Product;
import com.inventory.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Product Data Access Object (DAO)
 * Handles all database operations for Product entities
 */
public class ProductDAO {
    
    /**
     * Create a new product in the database
     * @param product Product object to insert
     * @return true if successful, false otherwise
     */
    public boolean createProduct(Product product) {
        String sql = "INSERT INTO products (name, price, quantity, category) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, product.getName());
            pstmt.setDouble(2, product.getPrice());
            pstmt.setInt(3, product.getQuantity());
            pstmt.setString(4, product.getCategory());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                // Retrieve generated ID
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    product.setId(rs.getInt(1));
                }
                System.out.println("Product created successfully: " + product.getName());
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error creating product!");
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Retrieve all products from the database
     * @return List of all products
     */
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products ORDER BY id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Product product = new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity"),
                    rs.getString("category"),
                    rs.getTimestamp("created_at"),
                    rs.getTimestamp("updated_at")
                );
                products.add(product);
            }
            
            System.out.println("Retrieved " + products.size() + " products from database.");
            
        } catch (SQLException e) {
            System.err.println("Error retrieving products!");
            e.printStackTrace();
        }
        
        return products;
    }
    
    /**
     * Retrieve a product by ID
     * @param id Product ID
     * @return Product object or null if not found
     */
    public Product getProductById(int id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity"),
                    rs.getString("category"),
                    rs.getTimestamp("created_at"),
                    rs.getTimestamp("updated_at")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving product by ID!");
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Update an existing product
     * @param product Product object with updated values
     * @return true if successful, false otherwise
     */
    public boolean updateProduct(Product product) {
        String sql = "UPDATE products SET name = ?, price = ?, quantity = ?, category = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, product.getName());
            pstmt.setDouble(2, product.getPrice());
            pstmt.setInt(3, product.getQuantity());
            pstmt.setString(4, product.getCategory());
            pstmt.setInt(5, product.getId());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Product updated successfully: " + product.getName());
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error updating product!");
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Delete a product by ID
     * @param id Product ID
     * @return true if successful, false otherwise
     */
    public boolean deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("Product deleted successfully. ID: " + id);
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error deleting product!");
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Search products by name
     * @param searchTerm Search term
     * @return List of matching products
     */
    public List<Product> searchProductsByName(String searchTerm) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE name LIKE ? ORDER BY id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + searchTerm + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Product product = new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity"),
                    rs.getString("category"),
                    rs.getTimestamp("created_at"),
                    rs.getTimestamp("updated_at")
                );
                products.add(product);
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching products!");
            e.printStackTrace();
        }
        
        return products;
    }
    
    /**
     * Get products by category
     * @param category Category name
     * @return List of products in the category
     */
    public List<Product> getProductsByCategory(String category) {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE category = ? ORDER BY id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, category);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Product product = new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("quantity"),
                    rs.getString("category"),
                    rs.getTimestamp("created_at"),
                    rs.getTimestamp("updated_at")
                );
                products.add(product);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving products by category!");
            e.printStackTrace();
        }
        
        return products;
    }
    
    /**
     * Get all unique categories
     * @return List of category names
     */
    public List<String> getAllCategories() {
        List<String> categories = new ArrayList<>();
        String sql = "SELECT DISTINCT category FROM products ORDER BY category";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                categories.add(rs.getString("category"));
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving categories!");
            e.printStackTrace();
        }
        
        return categories;
    }
}
