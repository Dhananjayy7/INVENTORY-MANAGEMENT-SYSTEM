# 🛠️ Billing System Setup - QUICK FIX

## ⚠️ Problem: Can't Process Sales

The most common reason for sales processing issues is that the **sales table doesn't exist** in your database yet.

---

## ✅ Quick Solution (3 Steps)

### Step 1: Open MySQL Workbench

1. Launch **MySQL Workbench** on your computer
2. Click on your **Local instance** connection (usually labeled "Local instance MySQL80" or similar)
3. Enter password: `Dj@031006`

### Step 2: Create the Sales Table

**Option A - Using the SQL File:**
1. In MySQL Workbench, click **File** → **Open SQL Script**
2. Navigate to this folder and select: **`create-sales-table.sql`**
3. Click the **⚡ Execute** button (or press Ctrl+Shift+Enter)
4. You should see: `"Sales table created successfully!"`

**Option B - Copy & Paste:**
1. In MySQL Workbench, make sure `inventory_db` is selected
2. Open a new SQL tab (File → New Query Tab)
3. Copy this SQL code:

```sql
USE inventory_db;

CREATE TABLE IF NOT EXISTS sales (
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
```

4. Paste it into the query window
5. Click **⚡ Execute**

### Step 3: Verify and Test

1. In MySQL Workbench, run this query to verify:
   ```sql
   USE inventory_db;
   SHOW TABLES;
   ```
   You should see both `products` and `sales` tables.

2. Now run your application:
   ```
   quick-run.bat
   ```

3. Click the **Billing System** button (purple)
4. Try processing a sale!

---

## 🎯 Testing the Billing System

Once the table is created, test it:

1. **Launch App**: Run `quick-run.bat`
2. **Open Billing**: Click purple "Billing System" button
3. **Select Product**: Choose any product from dropdown
4. **Enter Quantity**: Type a number (e.g., 2)
5. **Add to Cart**: Click "Add to Cart" button
6. **Customer Info**: Optionally enter customer name
7. **Payment Method**: Select payment type
8. **Process**: Click "Process Sale"

✅ **Success:** You'll see "Sale processed successfully!" and the inventory will update.

---

## 🔍 Verification Queries

After processing sales, verify they were recorded:

```sql
-- View all sales
SELECT * FROM sales ORDER BY sale_date DESC;

-- Sales summary by product
SELECT 
    product_name,
    SUM(quantity) as total_sold,
    SUM(total_amount) as revenue
FROM sales 
GROUP BY product_name
ORDER BY revenue DESC;

-- Today's sales
SELECT * FROM sales 
WHERE DATE(sale_date) = CURDATE();
```

---

## ❌ Common Errors & Solutions

### Error: "Table 'inventory_db.sales' doesn't exist"
**Solution**: Follow Step 2 above to create the sales table

### Error: "Insufficient stock!"
**Solution**: The product doesn't have enough quantity. Add more stock first.

### Error: "Cart is empty!"
**Solution**: Click "Add to Cart" before clicking "Process Sale"

### Error: "Database connection failed"
**Solution**: 
- Make sure MySQL is running
- Check password is correct (Dj@031006)
- Verify inventory_db exists

---

## 📋 Alternative: Using Batch Script

If you prefer, try running:

```
setup-sales-table.bat
```

This will attempt to create the table automatically (if MySQL is in your PATH).

---

## 📚 Additional Resources

- **Full Troubleshooting Guide**: See `BILLING-TROUBLESHOOTING.txt`
- **SQL Script**: `create-sales-table.sql`
- **Feature Documentation**: `NEW_FEATURES.md`

---

## 🎉 That's It!

Once the sales table is created, you're all set to use the billing system. The table only needs to be created **once**. After that, it will persist in your database and you can process sales anytime!

---

**Need help?** Check the console output when running the app for detailed error messages.
