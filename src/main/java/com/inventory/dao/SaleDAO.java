package com.inventory.dao;

import com.inventory.model.Sale;
import com.inventory.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

/**
 * Sale Data Access Object (DAO)
 * Handles all database operations for Sale entities
 */
public class SaleDAO {
    
    /**
     * Create a new sale record in the database
     * @param sale Sale object to insert
     * @return true if successful, false otherwise
     */
    public boolean createSale(Sale sale) {
        String sql = "INSERT INTO sales (product_id, product_name, quantity, unit_price, total_amount, customer_name, payment_method) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, sale.getProductId());
            pstmt.setString(2, sale.getProductName());
            pstmt.setInt(3, sale.getQuantity());
            pstmt.setDouble(4, sale.getUnitPrice());
            pstmt.setDouble(5, sale.getTotalAmount());
            pstmt.setString(6, sale.getCustomerName());
            pstmt.setString(7, sale.getPaymentMethod());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                // Retrieve generated ID
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    sale.setId(rs.getInt(1));
                }
                System.out.println("Sale created successfully for product: " + sale.getProductName());
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error creating sale!");
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * Retrieve all sales from the database
     * @return List of all sales
     */
    public List<Sale> getAllSales() {
        List<Sale> sales = new ArrayList<>();
        String sql = "SELECT * FROM sales ORDER BY sale_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Sale sale = new Sale(
                    rs.getInt("id"),
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getInt("quantity"),
                    rs.getDouble("unit_price"),
                    rs.getDouble("total_amount"),
                    rs.getString("customer_name"),
                    rs.getString("payment_method"),
                    rs.getTimestamp("sale_date")
                );
                sales.add(sale);
            }
            
            System.out.println("Retrieved " + sales.size() + " sales from database.");
            
        } catch (SQLException e) {
            System.err.println("Error retrieving sales!");
            e.printStackTrace();
        }
        
        return sales;
    }
    
    /**
     * Get sales for a specific date
     * @param date The date to filter sales
     * @return List of sales for the specified date
     */
    public List<Sale> getSalesByDate(LocalDate date) {
        List<Sale> sales = new ArrayList<>();
        String sql = "SELECT * FROM sales WHERE DATE(sale_date) = ? ORDER BY sale_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, Date.valueOf(date));
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Sale sale = new Sale(
                    rs.getInt("id"),
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getInt("quantity"),
                    rs.getDouble("unit_price"),
                    rs.getDouble("total_amount"),
                    rs.getString("customer_name"),
                    rs.getString("payment_method"),
                    rs.getTimestamp("sale_date")
                );
                sales.add(sale);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving sales by date!");
            e.printStackTrace();
        }
        
        return sales;
    }
    
    /**
     * Get total sales amount for a specific date
     * @param date The date to calculate total
     * @return Total sales amount
     */
    public double getTotalSalesByDate(LocalDate date) {
        String sql = "SELECT SUM(total_amount) as total FROM sales WHERE DATE(sale_date) = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, Date.valueOf(date));
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getDouble("total");
            }
            
        } catch (SQLException e) {
            System.err.println("Error calculating total sales!");
            e.printStackTrace();
        }
        
        return 0.0;
    }
    
    /**
     * Get count of sales for a specific date
     * @param date The date to count sales
     * @return Number of sales
     */
    public int getCountSalesByDate(LocalDate date) {
        String sql = "SELECT COUNT(*) as count FROM sales WHERE DATE(sale_date) = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, Date.valueOf(date));
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count");
            }
            
        } catch (SQLException e) {
            System.err.println("Error counting sales!");
            e.printStackTrace();
        }
        
        return 0;
    }
    
    /**
     * Get sales grouped by product for a specific date
     * @param date The date to filter sales
     * @return List of sales grouped by product
     */
    public List<Sale> getSalesGroupedByProduct(LocalDate date) {
        List<Sale> sales = new ArrayList<>();
        String sql = "SELECT product_id, product_name, SUM(quantity) as total_quantity, " +
                     "AVG(unit_price) as avg_price, SUM(total_amount) as total_amount " +
                     "FROM sales WHERE DATE(sale_date) = ? " +
                     "GROUP BY product_id, product_name ORDER BY total_amount DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, Date.valueOf(date));
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Sale sale = new Sale();
                sale.setProductId(rs.getInt("product_id"));
                sale.setProductName(rs.getString("product_name"));
                sale.setQuantity(rs.getInt("total_quantity"));
                sale.setUnitPrice(rs.getDouble("avg_price"));
                sale.setTotalAmount(rs.getDouble("total_amount"));
                sales.add(sale);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving grouped sales!");
            e.printStackTrace();
        }
        
        return sales;
    }
}
