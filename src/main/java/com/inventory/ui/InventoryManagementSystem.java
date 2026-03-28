package com.inventory.ui;

import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Main GUI for Inventory Management System
 * Provides interface for all CRUD operations
 */
public class InventoryManagementSystem extends JFrame {
    
    // DAO
    private ProductDAO productDAO;
    
    // GUI Components
    private JTable productTable;
    private DefaultTableModel tableModel;
    private JButton btnAdd, btnUpdate, btnDelete, btnRefresh, btnSearch, btnBilling, btnDailyReport;
    private JTextField txtSearch;
    private JComboBox<String> cmbCategory;
    private JLabel lblTotalProducts, lblTotalValue;
    
    // Table column names
    private final String[] columnNames = {"ID", "Name", "Price", "Quantity", "Category"};
    
    /**
     * Constructor
     */
    public InventoryManagementSystem() {
        productDAO = new ProductDAO();
        initializeUI();
        loadProducts();
        updateStatistics();
    }
    
    /**
     * Initialize the user interface
     */
    private void initializeUI() {
        setTitle("Inventory Management System");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        // Create and add components
        add(createTopPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
        add(createStatisticsPanel(), BorderLayout.EAST);
    }
    
    /**
     * Create top panel with search and filter
     */
    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.setBackground(new Color(52, 73, 94));
        
        JLabel lblTitle = new JLabel("Inventory Management System");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setForeground(Color.WHITE);
        
        panel.add(lblTitle);
        
        return panel;
    }
    
    /**
     * Create table panel with products
     */
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JLabel lblSearch = new JLabel("Search:");
        lblSearch.setFont(new Font("Arial", Font.PLAIN, 16));
        searchPanel.add(lblSearch);
        
        txtSearch = new JTextField(20);
        txtSearch.setFont(new Font("Arial", Font.PLAIN, 16));
        searchPanel.add(txtSearch);
        
        btnSearch = new JButton("Search");
        btnSearch.setFont(new Font("Arial", Font.BOLD, 14));
        btnSearch.addActionListener(e -> searchProducts());
        searchPanel.add(btnSearch);
        
        JLabel lblCategory = new JLabel("  Category:");
        lblCategory.setFont(new Font("Arial", Font.PLAIN, 16));
        searchPanel.add(lblCategory);
        
        cmbCategory = new JComboBox<>();
        cmbCategory.setFont(new Font("Arial", Font.PLAIN, 16));
        cmbCategory.addItem("All Categories");
        loadCategories();
        cmbCategory.addActionListener(e -> filterByCategory());
        searchPanel.add(cmbCategory);
        
        btnRefresh = new JButton("Refresh");
        btnRefresh.setFont(new Font("Arial", Font.BOLD, 14));
        btnRefresh.addActionListener(e -> {
            loadProducts();
            updateStatistics();
        });
        searchPanel.add(btnRefresh);
        
        panel.add(searchPanel, BorderLayout.NORTH);
        
        // Table
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        productTable = new JTable(tableModel);
        productTable.setFont(new Font("Arial", Font.PLAIN, 16));
        productTable.setRowHeight(30);
        productTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        productTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        productTable.getTableHeader().setReorderingAllowed(false);
        
        // Set column widths
        productTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        productTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        productTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        productTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        productTable.getColumnModel().getColumn(4).setPreferredWidth(150);
        
        JScrollPane scrollPane = new JScrollPane(productTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Create button panel for CRUD operations
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panel.setBackground(new Color(240, 240, 240));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        btnAdd = createStyledButton("Add Product", Color.GREEN);
        btnAdd.addActionListener(e -> showAddProductDialog());
        
        btnUpdate = createStyledButton("Update Product", Color.BLUE);
        btnUpdate.addActionListener(e -> showUpdateProductDialog());
        
        btnDelete = createStyledButton("Delete Product", Color.RED);
        btnDelete.addActionListener(e -> deleteProduct());
        
        btnBilling = createStyledButton("Billing System", new Color(128, 0, 128));
        btnBilling.addActionListener(e -> showBillingDialog());
        
        btnDailyReport = createStyledButton("Daily Report", Color.YELLOW);
        btnDailyReport.addActionListener(e -> showDailyReportDialog());
        
        panel.add(btnAdd);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnBilling);
        panel.add(btnDailyReport);
        
        return panel;
    }
    
    /**
     * Create statistics panel
     */
    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            "Statistics",
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
            javax.swing.border.TitledBorder.DEFAULT_POSITION,
            new Font("Arial", Font.BOLD, 16)
        ));
        panel.setPreferredSize(new Dimension(220, 0));
        
        lblTotalProducts = new JLabel("Total Products: 0");
        lblTotalProducts.setFont(new Font("Arial", Font.PLAIN, 16));
        
        lblTotalValue = new JLabel("Total Value: $0.00");
        lblTotalValue.setFont(new Font("Arial", Font.PLAIN, 16));
        
        panel.add(Box.createVerticalStrut(10));
        panel.add(lblTotalProducts);
        panel.add(Box.createVerticalStrut(10));
        panel.add(lblTotalValue);
        panel.add(Box.createVerticalStrut(10));
        
        return panel;
    }
    
    /**
     * Create styled button with maximum visibility
     */
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        
        // Set colors - black text for all buttons
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        
        // Font settings for better readability - larger and bold
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setPreferredSize(new Dimension(180, 45));
        
        // Remove default focus painting and ensure button is fully painted
        button.setFocusPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setBorderPainted(true);
        
        // Create a raised 3D border effect for maximum visibility
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 3),
                BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, 
                    color.brighter(), color.darker())
            ),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        
        // Hand cursor for better UX
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add hover and press effects for visibility
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.brighter());
                button.setForeground(Color.BLACK);
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.CYAN, 3),
                        BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, 
                            color.brighter().brighter(), color.darker())
                    ),
                    BorderFactory.createEmptyBorder(5, 15, 5, 15)
                ));
            }
            
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
                button.setForeground(Color.BLACK);
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.BLACK, 3),
                        BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, 
                            color.brighter(), color.darker())
                    ),
                    BorderFactory.createEmptyBorder(5, 15, 5, 15)
                ));
            }
            
            public void mousePressed(MouseEvent e) {
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.BLACK, 3),
                        BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED, 
                            color.darker(), color.brighter())
                    ),
                    BorderFactory.createEmptyBorder(5, 15, 5, 15)
                ));
            }
            
            public void mouseReleased(MouseEvent e) {
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.CYAN, 3),
                        BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, 
                            color.brighter().brighter(), color.darker())
                    ),
                    BorderFactory.createEmptyBorder(5, 15, 5, 15)
                ));
            }
        });
        
        return button;
    }
    
    /**
     * Load all products into table
     */
    private void loadProducts() {
        tableModel.setRowCount(0); // Clear existing data
        List<Product> products = productDAO.getAllProducts();
        
        for (Product product : products) {
            Object[] row = {
                product.getId(),
                product.getName(),
                String.format("$%.2f", product.getPrice()),
                product.getQuantity(),
                product.getCategory()
            };
            tableModel.addRow(row);
        }
    }
    
    /**
     * Load categories into combo box
     */
    private void loadCategories() {
        List<String> categories = productDAO.getAllCategories();
        for (String category : categories) {
            cmbCategory.addItem(category);
        }
    }
    
    /**
     * Search products by name
     */
    private void searchProducts() {
        String searchTerm = txtSearch.getText().trim();
        
        if (searchTerm.isEmpty()) {
            loadProducts();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Product> products = productDAO.searchProductsByName(searchTerm);
        
        for (Product product : products) {
            Object[] row = {
                product.getId(),
                product.getName(),
                String.format("$%.2f", product.getPrice()),
                product.getQuantity(),
                product.getCategory()
            };
            tableModel.addRow(row);
        }
        
        updateStatistics();
    }
    
    /**
     * Filter products by category
     */
    private void filterByCategory() {
        String selectedCategory = (String) cmbCategory.getSelectedItem();
        
        if (selectedCategory == null || selectedCategory.equals("All Categories")) {
            loadProducts();
            updateStatistics();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Product> products = productDAO.getProductsByCategory(selectedCategory);
        
        for (Product product : products) {
            Object[] row = {
                product.getId(),
                product.getName(),
                String.format("$%.2f", product.getPrice()),
                product.getQuantity(),
                product.getCategory()
            };
            tableModel.addRow(row);
        }
        
        updateStatistics();
    }
    
    /**
     * Update statistics display
     */
    private void updateStatistics() {
        int totalProducts = tableModel.getRowCount();
        double totalValue = 0.0;
        
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String priceStr = tableModel.getValueAt(i, 2).toString().replace("$", "");
            int quantity = Integer.parseInt(tableModel.getValueAt(i, 3).toString());
            double price = Double.parseDouble(priceStr);
            totalValue += price * quantity;
        }
        
        lblTotalProducts.setText("Total Products: " + totalProducts);
        lblTotalValue.setText(String.format("Total Value: $%.2f", totalValue));
    }
    
    /**
     * Show dialog to add new product
     */
    private void showAddProductDialog() {
        ProductDialog dialog = new ProductDialog(this, "Add Product", null);
        dialog.setVisible(true);
        
        if (dialog.isConfirmed()) {
            Product product = dialog.getProduct();
            if (productDAO.createProduct(product)) {
                JOptionPane.showMessageDialog(this, 
                    "Product added successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                loadProducts();
                loadCategories();
                updateStatistics();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to add product!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Show dialog to update selected product
     */
    private void showUpdateProductDialog() {
        int selectedRow = productTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "Please select a product to update!", 
                "Warning", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int productId = (int) tableModel.getValueAt(selectedRow, 0);
        Product product = productDAO.getProductById(productId);
        
        if (product != null) {
            ProductDialog dialog = new ProductDialog(this, "Update Product", product);
            dialog.setVisible(true);
            
            if (dialog.isConfirmed()) {
                Product updatedProduct = dialog.getProduct();
                updatedProduct.setId(productId);
                
                if (productDAO.updateProduct(updatedProduct)) {
                    JOptionPane.showMessageDialog(this, 
                        "Product updated successfully!", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    loadProducts();
                    loadCategories();
                    updateStatistics();
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Failed to update product!", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    /**
     * Delete selected product
     */
    private void deleteProduct() {
        int selectedRow = productTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "Please select a product to delete!", 
                "Warning", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int productId = (int) tableModel.getValueAt(selectedRow, 0);
        String productName = tableModel.getValueAt(selectedRow, 1).toString();
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete: " + productName + "?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (productDAO.deleteProduct(productId)) {
                JOptionPane.showMessageDialog(this, 
                    "Product deleted successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                loadProducts();
                updateStatistics();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Failed to delete product!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Show billing dialog
     */
    private void showBillingDialog() {
        BillingDialog dialog = new BillingDialog(this);
        dialog.setVisible(true);
        // Refresh products after billing (quantities may have changed)
        loadProducts();
        updateStatistics();
    }
    
    /**
     * Show daily report dialog
     */
    private void showDailyReportDialog() {
        DailyReportDialog dialog = new DailyReportDialog(this);
        dialog.setVisible(true);
    }
    
    /**
     * Main method to run the application
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            InventoryManagementSystem frame = new InventoryManagementSystem();
            frame.setVisible(true);
        });
    }
}
