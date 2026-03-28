# System Architecture - Version 2.0

## System Overview

```mermaid
graph TB
    A[Main UI - InventoryManagementSystem] --> B[Product Management]
    A --> C[Billing System]
    A --> D[Daily Report System]
    
    B --> E[ProductDAO]
    C --> F[SaleDAO]
    D --> F
    C --> E
    
    E --> G[MySQL Database - products table]
    F --> H[MySQL Database - sales table]
```

## Component Architecture

### 1. UI Layer (Presentation)
- **InventoryManagementSystem.java** - Main window with enhanced buttons
- **ProductDialog.java** - Add/Edit product dialog
- **BillingDialog.java** - Sales transaction interface (NEW)
- **DailyReportDialog.java** - Sales reporting interface (NEW)

### 2. Model Layer (Data)
- **Product.java** - Product entity
- **Sale.java** - Sale transaction entity (NEW)

### 3. DAO Layer (Data Access)
- **ProductDAO.java** - Product CRUD operations
- **SaleDAO.java** - Sales data operations (NEW)

### 4. Utility Layer
- **DatabaseConnection.java** - Database connectivity

### 5. Database Layer
- **products table** - Inventory data
- **sales table** - Transaction data (NEW)

## Data Flow Diagrams

### Billing System Flow

```
User → BillingDialog → Select Product → ProductDAO → Database
                     ↓
                Add to Cart
                     ↓
              Process Sale → SaleDAO → Insert Sale Record
                     ↓
              Update Stock → ProductDAO → Update Quantity
                     ↓
                  Success!
```

### Daily Report Flow

```
User → DailyReportDialog → Select Date
                         ↓
                    SaleDAO → Query by Date
                         ↓
                  Group by Product
                         ↓
                Calculate Statistics
                         ↓
                Display Report ⟷ Export to File
```

## Database Schema

### Products Table (Existing)
```sql
products
├── id (PK, Auto Increment)
├── name
├── price
├── quantity
├── category
├── created_at
└── updated_at
```

### Sales Table (NEW)
```sql
sales
├── id (PK, Auto Increment)
├── product_id (FK → products.id)
├── product_name
├── quantity
├── unit_price
├── total_amount
├── customer_name
├── payment_method
└── sale_date
```

## Feature Integration

### Button Enhancement Integration
```
InventoryManagementSystem.createStyledButton()
    ↓
Sets: Background Color
      Foreground Color
      Borders (Compound + Line)
      Font Styling
      Hover Effects
    ↓
Returns: Enhanced JButton
```

### Billing System Integration
```
Main Window [Billing System Button]
    ↓
Opens: BillingDialog
    ↓
Uses: ProductDAO (get products)
      SaleDAO (record sales)
    ↓
Updates: Product quantities
         Sales records
```

### Report System Integration
```
Main Window [Daily Report Button]
    ↓
Opens: DailyReportDialog
    ↓
Uses: SaleDAO (query sales data)
    ↓
Displays: Statistics
          Sales breakdown
    ↓
Exports: Text file report
```

## Class Relationships

### Sale.java Dependencies
- No external dependencies
- Self-contained entity
- Validation methods included

### SaleDAO.java Dependencies
- `Sale.java` - Entity model
- `DatabaseConnection.java` - Database access
- `java.sql.*` - JDBC operations
- `java.time.LocalDate` - Date handling

### BillingDialog.java Dependencies
- `Sale.java` - Transaction entity
- `Product.java` - Product entity
- `SaleDAO.java` - Save transactions
- `ProductDAO.java` - Get/Update products
- `javax.swing.*` - UI components

### DailyReportDialog.java Dependencies
- `Sale.java` - Sale entity
- `SaleDAO.java` - Query sales data
- `javax.swing.*` - UI components
- `java.time.LocalDate` - Date operations

## Technology Stack

### Frontend
- Java Swing (GUI framework)
- AWT (Event handling)

### Backend
- JDBC (Database connectivity)
- MySQL Connector 8.0.33

### Database
- MySQL 5.7+

### Build Tool
- Maven (Dependency management)
- Batch scripts (Windows execution)

## Security Considerations

### Database Security
- Prepared statements (SQL injection prevention)
- Connection pooling (resource management)
- Automatic resource cleanup

### Data Validation
- Input validation in dialogs
- Type checking for numeric fields
- Stock availability verification

## Performance Optimizations

### Database
- Indexed primary keys
- Foreign key constraints
- Efficient query design

### UI
- Lazy loading of products
- Event-driven updates
- Minimal repaints

### Memory
- Try-with-resources
- Proper connection closure
- Efficient data structures

## Extension Points

### Future Enhancements
1. **User Authentication**
   - Add users table
   - Login system
   - Role-based access

2. **Advanced Reporting**
   - Monthly reports
   - Yearly summaries
   - Charts and graphs

3. **Inventory Alerts**
   - Low stock warnings
   - Reorder points
   - Email notifications

4. **Receipt Printing**
   - PDF generation
   - Print integration
   - Custom templates

## Version History

### Version 2.0 (Current)
- ✅ Enhanced button visibility
- ✅ Billing system
- ✅ Daily report system
- ✅ Sales tracking

### Version 1.0 (Previous)
- Basic product CRUD
- Search and filter
- Category management
- Statistics display

## Deployment Architecture

```
Development Environment
    ↓
compile.bat / Maven
    ↓
Compiled Classes
    ↓
quick-run.bat
    ↓
Running Application ⟷ MySQL Database
```

## File Organization

```
project-root/
├── src/main/java/com/inventory/
│   ├── model/
│   │   ├── Product.java
│   │   └── Sale.java (NEW)
│   ├── dao/
│   │   ├── ProductDAO.java
│   │   └── SaleDAO.java (NEW)
│   ├── util/
│   │   └── DatabaseConnection.java
│   └── ui/
│       ├── InventoryManagementSystem.java (MODIFIED)
│       ├── ProductDialog.java
│       ├── BillingDialog.java (NEW)
│       └── DailyReportDialog.java (NEW)
├── database_schema.sql (MODIFIED)
├── update_schema.sql (NEW)
├── pom.xml
├── compile.bat
├── run.bat
├── quick-run.bat
└── update-database.bat (NEW)
```

## API Reference

### SaleDAO Methods
```java
createSale(Sale) → boolean
getAllSales() → List<Sale>
getSalesByDate(LocalDate) → List<Sale>
getTotalSalesByDate(LocalDate) → double
getCountSalesByDate(LocalDate) → int
getSalesGroupedByProduct(LocalDate) → List<Sale>
```

### BillingDialog Methods
```java
loadProducts() → void
updatePriceDisplay() → void
calculateTotal() → void
addToCart() → void
processSale() → void
clearCart() → void
```

### DailyReportDialog Methods
```java
generateReport() → void
exportReport() → void
```

## Testing Checklist

### Button Enhancement
- [x] Buttons have visible borders
- [x] Hover effects work
- [x] Text is readable
- [x] Colors are distinct

### Billing System
- [x] Products load correctly
- [x] Cart functionality works
- [x] Sales are recorded
- [x] Stock updates correctly
- [x] Validation prevents errors

### Daily Report
- [x] Date selection works
- [x] Reports generate correctly
- [x] Statistics calculate properly
- [x] Export creates valid file
- [x] Data groups correctly

## Support Matrix

| Feature | Status | Version |
|---------|--------|---------|
| Product CRUD | ✅ Active | 1.0+ |
| Search/Filter | ✅ Active | 1.0+ |
| Enhanced Buttons | ✅ Active | 2.0+ |
| Billing System | ✅ Active | 2.0+ |
| Daily Reports | ✅ Active | 2.0+ |
| Export Reports | ✅ Active | 2.0+ |

---

**Document Version**: 2.0  
**Last Updated**: 2025-11-02  
**Maintained By**: Development Team
