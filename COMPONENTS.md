# System Components Overview

## Component Hierarchy

```
Inventory Management System
│
├── Presentation Layer (UI)
│   ├── InventoryManagementSystem.java (Main Window)
│   │   ├── Product Table (JTable)
│   │   ├── Search Panel
│   │   ├── Filter Panel
│   │   ├── Button Panel (Add/Update/Delete)
│   │   └── Statistics Panel
│   │
│   └── ProductDialog.java (Add/Edit Dialog)
│       ├── Input Form
│       ├── Validation Logic
│       └── Action Buttons
│
├── Business Logic Layer
│   └── Product.java (Model)
│       ├── Properties (id, name, price, quantity, category)
│       ├── Constructors
│       ├── Getters/Setters
│       └── Validation Methods
│
├── Data Access Layer
│   ├── ProductDAO.java (Data Access Object)
│   │   ├── createProduct()
│   │   ├── getAllProducts()
│   │   ├── getProductById()
│   │   ├── updateProduct()
│   │   ├── deleteProduct()
│   │   ├── searchProductsByName()
│   │   ├── getProductsByCategory()
│   │   └── getAllCategories()
│   │
│   └── DatabaseConnection.java (Connection Utility)
│       ├── getConnection()
│       ├── closeConnection()
│       └── testConnection()
│
└── Database Layer
    └── MySQL Database (inventory_db)
        └── products Table
```

## Component Details

### 1. InventoryManagementSystem.java
**Purpose:** Main application window and controller

**Responsibilities:**
- Initialize and display the main GUI
- Handle user interactions (button clicks, table selections)
- Coordinate between UI and DAO
- Manage table data display
- Update statistics in real-time

**Key Components:**
- `JTable productTable` - Displays all products
- `DefaultTableModel tableModel` - Table data model
- `JTextField txtSearch` - Search input field
- `JComboBox cmbCategory` - Category filter dropdown
- `JButton` controls - Add, Update, Delete, Refresh, Search
- `JLabel` statistics - Total products and value

**Key Methods:**
- `initializeUI()` - Sets up the GUI layout
- `loadProducts()` - Loads products into table
- `searchProducts()` - Handles search functionality
- `filterByCategory()` - Filters products by category
- `showAddProductDialog()` - Opens add product dialog
- `showUpdateProductDialog()` - Opens update product dialog
- `deleteProduct()` - Handles product deletion
- `updateStatistics()` - Calculates and displays statistics

### 2. ProductDialog.java
**Purpose:** Dialog for adding and editing products

**Responsibilities:**
- Collect product information from user
- Validate input data
- Return Product object to caller

**Key Components:**
- `JTextField txtName` - Product name input
- `JTextField txtPrice` - Price input
- `JTextField txtQuantity` - Quantity input
- `JTextField txtCategory` - Category input
- `JButton btnSave` - Save button
- `JButton btnCancel` - Cancel button

**Key Methods:**
- `initializeUI()` - Creates dialog layout
- `populateFields()` - Fills fields for editing
- `validateInputs()` - Validates user input
- `saveProduct()` - Creates Product object
- `isConfirmed()` - Returns confirmation status
- `getProduct()` - Returns the Product object

### 3. Product.java
**Purpose:** Data model representing a product

**Responsibilities:**
- Store product data
- Provide data access methods
- Validate product data

**Properties:**
- `int id` - Unique product identifier
- `String name` - Product name
- `double price` - Product price
- `int quantity` - Stock quantity
- `String category` - Product category
- `Timestamp createdAt` - Creation timestamp
- `Timestamp updatedAt` - Last update timestamp

**Key Methods:**
- Constructors (multiple overloads)
- Getters and Setters for all properties
- `toString()` - String representation
- `isValid()` - Validates product data

### 4. ProductDAO.java
**Purpose:** Data Access Object for product operations

**Responsibilities:**
- Execute SQL queries
- Convert between database records and Product objects
- Handle database exceptions

**CRUD Operations:**

**Create:**
```java
boolean createProduct(Product product)
```
- Inserts new product into database
- Returns auto-generated ID
- Returns success status

**Read:**
```java
List<Product> getAllProducts()
Product getProductById(int id)
List<Product> searchProductsByName(String searchTerm)
List<Product> getProductsByCategory(String category)
```
- Retrieves products from database
- Converts ResultSet to Product objects
- Returns list or single product

**Update:**
```java
boolean updateProduct(Product product)
```
- Updates existing product
- Uses product ID for identification
- Returns success status

**Delete:**
```java
boolean deleteProduct(int id)
```
- Removes product from database
- Uses ID for identification
- Returns success status

**Utility:**
```java
List<String> getAllCategories()
```
- Retrieves unique categories
- Used for filter dropdown

### 5. DatabaseConnection.java
**Purpose:** Database connection management

**Responsibilities:**
- Establish database connections
- Manage connection lifecycle
- Handle connection errors

**Configuration:**
```java
URL = "jdbc:mysql://localhost:3306/inventory_db"
USERNAME = "root"
PASSWORD = "" // Update with your password
DRIVER = "com.mysql.cj.jdbc.Driver"
```

**Key Methods:**
- `getConnection()` - Creates new connection
- `closeConnection(Connection)` - Closes connection
- `testConnection()` - Verifies connectivity

## Data Flow

### Create Product Flow
```
User → ProductDialog → Validation → Product Object
     ↓
InventoryManagementSystem → ProductDAO.createProduct()
     ↓
DatabaseConnection → MySQL Database
     ↓
Success Response → UI Update → Statistics Update
```

### Read Products Flow
```
InventoryManagementSystem → ProductDAO.getAllProducts()
     ↓
DatabaseConnection → MySQL Query → ResultSet
     ↓
Product Objects List → Table Model → UI Display
     ↓
Statistics Calculation → Statistics Panel Update
```

### Update Product Flow
```
Table Selection → ProductDAO.getProductById()
     ↓
ProductDialog (populated) → User Edits → Validation
     ↓
ProductDAO.updateProduct() → Database Update
     ↓
Success → Table Reload → Statistics Update
```

### Delete Product Flow
```
Table Selection → Confirmation Dialog
     ↓
User Confirms → ProductDAO.deleteProduct()
     ↓
Database Deletion → Table Reload → Statistics Update
```

## Database Schema

### products Table
```sql
Column       Type          Constraints
----------------------------------------
id           INT           PRIMARY KEY, AUTO_INCREMENT
name         VARCHAR(255)  NOT NULL
price        DECIMAL(10,2) NOT NULL
quantity     INT           NOT NULL
category     VARCHAR(100)  NOT NULL
created_at   TIMESTAMP     DEFAULT CURRENT_TIMESTAMP
updated_at   TIMESTAMP     DEFAULT CURRENT_TIMESTAMP ON UPDATE
```

### Indexes
- Primary Index: `id`
- Recommended: Index on `category` for faster filtering
- Recommended: Index on `name` for faster searching

## UI Components

### Main Window Layout
```
┌─────────────────────────────────────────────────────────┐
│ [Header: Inventory Management System]                  │
├─────────────────────────────────────────────────────────┤
│ Search: [______] [Search] Category: [Dropdown] [Refresh│
├─────────────────────────────────────┬───────────────────┤
│                                     │   Statistics      │
│   Product Table                     │   ┌─────────────┐ │
│   ┌──┬────────┬───────┬────┬──────┐│   │ Total: 0    │ │
│   │ID│Name    │Price  │Qty │Cat   ││   │ Value: $0   │ │
│   ├──┼────────┼───────┼────┼──────┤│   └─────────────┘ │
│   │  │        │       │    │      ││                   │
│   │  │        │       │    │      ││                   │
│   └──┴────────┴───────┴────┴──────┘│                   │
├─────────────────────────────────────┴───────────────────┤
│  [Add Product] [Update Product] [Delete Product]       │
└─────────────────────────────────────────────────────────┘
```

### Product Dialog Layout
```
┌──────────────────────────────────┐
│  Add/Update Product              │
├──────────────────────────────────┤
│  Product Name:  [____________]   │
│  Price ($):     [____________]   │
│  Quantity:      [____________]   │
│  Category:      [____________]   │
├──────────────────────────────────┤
│         [Save]    [Cancel]       │
└──────────────────────────────────┘
```

## Error Handling

### Validation Errors
- Empty field → "Field cannot be empty"
- Invalid price → "Please enter a valid number"
- Negative price → "Price cannot be negative"
- Invalid quantity → "Please enter a valid integer"
- Negative quantity → "Quantity cannot be negative"

### Database Errors
- Connection failed → SQLException caught and logged
- Query error → Error dialog displayed
- No results → Empty list returned

### UI Errors
- No selection → "Please select a product"
- Delete confirmation → "Are you sure?"

## Security Features

1. **SQL Injection Prevention**
   - All queries use PreparedStatement
   - No string concatenation in SQL

2. **Input Validation**
   - Client-side validation before database
   - Type checking for all inputs
   - Range validation for numerical values

3. **Confirmation Dialogs**
   - Delete operations require confirmation
   - Prevents accidental data loss

## Performance Considerations

1. **Database**
   - Connection reuse
   - Prepared statements (compiled once)
   - Efficient queries with WHERE clauses

2. **UI**
   - Table updates only when needed
   - Statistics calculated on data change
   - Single selection mode for better performance

3. **Memory**
   - Connections properly closed
   - Resources released after use
   - Garbage collection friendly

## Extension Points

### Adding New Features

1. **New Product Field**
   - Add column to database
   - Add property to Product.java
   - Update ProductDAO queries
   - Add field to ProductDialog

2. **New Search Criteria**
   - Add method to ProductDAO
   - Add UI control to main window
   - Wire event handler

3. **Export Functionality**
   - Add export button
   - Implement export logic
   - Use ProductDAO.getAllProducts()

4. **Reporting**
   - Create new UI panel
   - Add report generation logic
   - Query data from ProductDAO

## Dependencies

### External Libraries
- MySQL Connector/J 8.0.33
  - Group: mysql
  - Artifact: mysql-connector-java
  - Scope: runtime

### Standard Libraries
- java.sql.* (JDBC)
- javax.swing.* (GUI)
- java.awt.* (GUI components)
- java.util.* (Collections)

## Testing Components

### Unit Tests (Recommended)
- Product validation
- DAO operations (with test database)
- Connection handling

### Integration Tests (Recommended)
- End-to-end CRUD operations
- UI interactions
- Database transactions

### Manual Tests
1. Add product
2. View products
3. Search products
4. Filter by category
5. Update product
6. Delete product
7. Refresh display
8. Statistics calculation

---

**Last Updated:** 2025-10-23  
**Version:** 1.0.0
