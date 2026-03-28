-- Manual SQL script to create sales table
-- Copy and paste this into MySQL Workbench or your MySQL client

USE inventory_db;

-- Drop sales table if it exists (to recreate fresh)
DROP TABLE IF EXISTS sales;

-- Create sales table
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

-- Verify table was created
SHOW TABLES;

-- Show table structure
DESCRIBE sales;

SELECT 'Sales table created successfully!' AS Status;
