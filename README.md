# Inventory Management System

A comprehensive inventory management system built with Java Swing and MySQL database using JDBC.

## Features

✅ **Create** - Add new product entries with name, price, quantity, and category  
✅ **Read** - View all products in a table format with search and filter capabilities  
✅ **Update** - Modify existing product details (stock quantity, price, etc.)  
✅ **Delete** - Remove discontinued items from inventory  
✅ **Search** - Find products by name  
✅ **Filter** - View products by category  
✅ **Statistics** - Real-time display of total products and inventory value  

## Technology Stack

- **Java** - Core programming language
- **Java Swing** - GUI framework
- **MySQL** - Database management system
- **JDBC** - Database connectivity
- - **Python** - Report generation


## Project Structure

```
inventory-management-system/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── inventory/
│                   ├── model/
│                   │   └── Product.java
│                   ├── dao/
│                   │   └── ProductDAO.java
│                   ├── util/
│                   │   └── DatabaseConnection.java
│                   └── ui/
│                       ├── InventoryManagementSystem.java
│                       └── ProductDialog.java
└── database_schema.sql
```

## Prerequisites

1. **Java Development Kit (JDK)** - Version 8 or higher
2. **MySQL Server** - Version 5.7 or higher
3. **MySQL JDBC Driver** - mysql-connector-java-8.0.x.jar

## Database Setup

1. **Create the database:**
   ```sql
   CREATE DATABASE inventory_db;
   USE inventory_db;
   ```

2. **Run the schema script:**
   Execute the `database_schema.sql` file to create the products table and insert sample data.

3. **Update database credentials:**
   Open `src/main/java/com/inventory/util/DatabaseConnection.java` and update:
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/inventory_db";
   private static final String USERNAME = "root";
   private static final String PASSWORD = "your_password_here";
   ```

## Installation & Setup

### Option 1: Using Command Line

1. **Download MySQL JDBC Driver:**
   - Download from: https://dev.mysql.com/downloads/connector/j/
   - Or use Maven/Gradle to manage dependencies

2. **Compile the project:**
   ```bash
   javac -d bin -cp ".:mysql-connector-java-8.0.x.jar" src/main/java/com/inventory/**/*.java
   ```

3. **Run the application:**
   ```bash
   java -cp "bin:mysql-connector-java-8.0.x.jar" com.inventory.ui.InventoryManagementSystem
   ```

### Option 2: Using IDE (Eclipse/IntelliJ IDEA)

1. **Import the project** into your IDE
2. **Add MySQL JDBC Driver** to the project's build path/libraries
3. **Run** `InventoryManagementSystem.java` as Java Application

## Usage Guide

### Adding a Product
1. Click the **"Add Product"** button
2. Fill in the product details:
   - Product Name
   - Price
   - Quantity
   - Category
3. Click **"Save"** to add the product

### Updating a Product
1. Select a product from the table
2. Click the **"Update Product"** button
3. Modify the product details
4. Click **"Save"** to update

### Deleting a Product
1. Select a product from the table
2. Click the **"Delete Product"** button
3. Confirm the deletion

### Searching Products
1. Enter product name in the search field
2. Click **"Search"** button
3. Click **"Refresh"** to view all products again

### Filtering by Category
1. Select a category from the dropdown menu
2. The table will automatically filter products
3. Select "All Categories" to view all products

## Database Schema

### Products Table

| Column      | Type          | Description                    |
|-------------|---------------|--------------------------------|
| id          | INT           | Primary key, auto-increment    |
| name        | VARCHAR(255)  | Product name                   |
| price       | DECIMAL(10,2) | Product price                  |
| quantity    | INT           | Stock quantity                 |
| category    | VARCHAR(100)  | Product category               |
| created_at  | TIMESTAMP     | Creation timestamp             |
| updated_at  | TIMESTAMP     | Last update timestamp          |

## Features in Detail

### 1. Product Management
- Add new products with validation
- Update existing product information
- Delete products with confirmation dialog
- Real-time table updates

### 2. Search & Filter
- Search products by name (partial matching)
- Filter products by category
- Refresh to view all products

### 3. User Interface
- Clean and intuitive design
- Color-coded action buttons
- Table with column sorting
- Real-time statistics panel
- Responsive layout

### 4. Data Validation
- Empty field validation
- Price validation (non-negative numbers)
- Quantity validation (non-negative integers)
- Category validation

### 5. Statistics
- Total number of products
- Total inventory value calculation
- Real-time updates

## Troubleshooting

### Database Connection Issues
- Verify MySQL server is running
- Check database credentials in `DatabaseConnection.java`
- Ensure database `inventory_db` exists
- Verify JDBC driver is in classpath

### JDBC Driver Not Found
- Download MySQL Connector/J
- Add JAR file to project classpath
- For IDE: Add to project libraries

### Compilation Errors
- Verify JDK version (8 or higher)
- Check all source files are present
- Ensure proper package structure

## Future Enhancements

- Export data to CSV/Excel
- Import products from file
- Product images support
- Low stock alerts
- Sales tracking and reporting
- User authentication and authorization
- Barcode scanning integration
- Multi-warehouse support

## License

This project is open-source and available for educational purposes.

## Author

Developed as a comprehensive inventory management solution using Java Swing and MySQL.

## Support

For issues or questions, please refer to the code comments or contact the development team.

---

**Note:** Remember to update the database credentials before running the application!
