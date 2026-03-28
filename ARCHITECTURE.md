# Inventory Management System - Architecture

## System Architecture Diagram

```mermaid
graph TB
    A[User Interface Layer] --> B[Business Logic Layer]
    B --> C[Data Access Layer]
    C --> D[Database Layer]
    
    subgraph "UI Layer - Java Swing"
        A1[InventoryManagementSystem.java<br/>Main Window]
        A2[ProductDialog.java<br/>Add/Edit Dialog]
    end
    
    subgraph "Model Layer"
        B1[Product.java<br/>Data Model]
    end
    
    subgraph "DAO Layer"
        C1[ProductDAO.java<br/>CRUD Operations]
        C2[DatabaseConnection.java<br/>Connection Pool]
    end
    
    subgraph "Database"
        D1[MySQL<br/>inventory_db]
        D2[products Table]
    end
    
    A1 --> A2
    A1 --> B1
    A2 --> B1
    A1 --> C1
    C1 --> C2
    C2 --> D1
    D1 --> D2
```

## Application Flow

### 1. Create Product Flow
```
User clicks "Add Product"
    ↓
ProductDialog opens
    ↓
User enters product details
    ↓
Validation checks
    ↓
Product object created
    ↓
ProductDAO.createProduct()
    ↓
SQL INSERT query
    ↓
Database updated
    ↓
UI refreshed
```

### 2. Read Products Flow
```
Application starts / Refresh clicked
    ↓
ProductDAO.getAllProducts()
    ↓
SQL SELECT query
    ↓
ResultSet processed
    ↓
Product list created
    ↓
Table model updated
    ↓
UI displays products
```

### 3. Update Product Flow
```
User selects product
    ↓
Clicks "Update Product"
    ↓
ProductDialog opens with data
    ↓
User modifies fields
    ↓
Validation checks
    ↓
ProductDAO.updateProduct()
    ↓
SQL UPDATE query
    ↓
Database updated
    ↓
UI refreshed
```

### 4. Delete Product Flow
```
User selects product
    ↓
Clicks "Delete Product"
    ↓
Confirmation dialog
    ↓
User confirms
    ↓
ProductDAO.deleteProduct()
    ↓
SQL DELETE query
    ↓
Database updated
    ↓
UI refreshed
```

## Database Schema

### Products Table Structure

```sql
CREATE TABLE products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    quantity INT NOT NULL,
    category VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

### Indexes
- PRIMARY KEY on `id`
- Recommended: INDEX on `category` for faster filtering
- Recommended: INDEX on `name` for faster searching

## Component Details

### 1. Model Layer

**Product.java**
- Represents a product entity
- Contains: id, name, price, quantity, category, timestamps
- Provides validation methods
- Implements getters/setters

### 2. Data Access Layer

**DatabaseConnection.java**
- Manages database connections
- JDBC configuration
- Connection pooling (basic)
- Error handling

**ProductDAO.java**
- Create: Insert new product
- Read: Get all products, get by ID, search, filter
- Update: Modify existing product
- Delete: Remove product
- Utility: Get categories

### 3. User Interface Layer

**InventoryManagementSystem.java**
- Main application window
- JTable for product display
- Search and filter controls
- CRUD operation buttons
- Statistics panel
- Event handlers

**ProductDialog.java**
- Modal dialog for add/edit
- Form validation
- Input fields with labels
- Save/Cancel buttons

## Design Patterns Used

### 1. Data Access Object (DAO) Pattern
- Separates persistence logic from business logic
- ProductDAO handles all database operations
- Easy to swap database implementations

### 2. Model-View-Controller (MVC) Pattern
- Model: Product.java
- View: InventoryManagementSystem.java, ProductDialog.java
- Controller: Event handlers in UI classes

### 3. Singleton Pattern
- DatabaseConnection provides single point of access
- Could be enhanced with true singleton implementation

### 4. Factory Pattern
- Product object creation through constructors
- Flexible object instantiation

## Technology Stack

| Layer | Technology |
|-------|------------|
| Frontend | Java Swing |
| Business Logic | Java |
| Data Access | JDBC |
| Database | MySQL |
| Build Tool | Maven (optional) |

## Key Features

### Database Operations
✅ Connection management
✅ Prepared statements (SQL injection prevention)
✅ Transaction support
✅ Error handling
✅ Resource cleanup

### UI Features
✅ Responsive table view
✅ Search functionality
✅ Category filtering
✅ Real-time statistics
✅ Input validation
✅ Confirmation dialogs
✅ Color-coded buttons

### Data Validation
✅ Empty field checks
✅ Data type validation
✅ Range validation (non-negative)
✅ Real-time feedback

## Security Considerations

1. **SQL Injection Prevention**
   - Uses PreparedStatement
   - Parameterized queries

2. **Input Validation**
   - Client-side validation
   - Type checking
   - Range validation

3. **Database Credentials**
   - Stored in configuration
   - Should use environment variables in production

## Performance Optimization

1. **Database**
   - Indexed columns for faster queries
   - Connection reuse
   - Batch operations possible

2. **UI**
   - Table model updates
   - Efficient rendering
   - Event handling

## Future Enhancements

### Phase 1
- [ ] User authentication
- [ ] Role-based access control
- [ ] Audit logging

### Phase 2
- [ ] Export to Excel/CSV
- [ ] Import from file
- [ ] Barcode support

### Phase 3
- [ ] Multi-warehouse support
- [ ] Stock alerts
- [ ] Reporting dashboard

### Phase 4
- [ ] REST API
- [ ] Web interface
- [ ] Mobile app

## Error Handling

### Database Errors
- Connection failures → User notification
- Query errors → Logged and displayed
- Constraint violations → Validation messages

### UI Errors
- Invalid input → Validation dialog
- No selection → Warning message
- Confirm actions → Confirmation dialog

## Testing Strategy

### Unit Testing
- Product model validation
- DAO operations
- Connection handling

### Integration Testing
- Database connectivity
- CRUD operations
- Transaction handling

### UI Testing
- Button actions
- Dialog behavior
- Table updates

## Deployment

### Prerequisites
1. Java Runtime Environment (JRE) 8+
2. MySQL Server 5.7+
3. MySQL Connector/J

### Steps
1. Set up database
2. Configure credentials
3. Compile application
4. Run application

### Distribution
- Executable JAR with dependencies
- Installer package
- Database migration scripts

## Maintenance

### Regular Tasks
- Database backup
- Log rotation
- Performance monitoring
- Security updates

### Monitoring
- Database connection pool
- Query performance
- Error logs
- User activity

---

**Last Updated:** 2025-10-23  
**Version:** 1.0.0  
**Author:** Inventory Management Team
