-- Inventory Management System Database Schema
-- This script creates the database and products table

-- Create database (uncomment and run if needed)
-- CREATE DATABASE inventory_db;
-- USE inventory_db;

-- Drop tables if exist (for clean setup)
DROP TABLE IF EXISTS sales;
DROP TABLE IF EXISTS products;

-- Create products table
CREATE TABLE products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    quantity INT NOT NULL,
    category VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert sample data for testing
INSERT INTO products (name, price, quantity, category) VALUES
('Laptop', 999.99, 15, 'Electronics'),
('Mouse', 25.50, 50, 'Electronics'),
('Keyboard', 45.00, 30, 'Electronics'),
('Office Chair', 150.00, 20, 'Furniture'),
('Desk', 200.00, 10, 'Furniture'),
('Notebook', 5.99, 100, 'Stationery'),
('Pen Set', 12.50, 75, 'Stationery');

-- Create sales table for billing system
CREATE TABLE sales (
    id INT PRIMARY KEY AUTO_INCREMENT,
    product_id INT NOT NULL,
    product_name VARCHAR(255) NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10, 2) NOT NULL,
    total_amount DECIMAL(10, 2) NOT NULL,
    customer_name VARCHAR(255),
    payment_method VARCHAR(50) NOT NULL,
    sale_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

-- Query to view all products
-- SELECT * FROM products ORDER BY id;

-- Query to view all sales
-- SELECT * FROM sales ORDER BY sale_date DESC;

-- Query to view daily sales report
-- SELECT DATE(sale_date) as date, COUNT(*) as total_sales, SUM(total_amount) as total_revenue FROM sales GROUP BY DATE(sale_date) ORDER BY date DESC;
