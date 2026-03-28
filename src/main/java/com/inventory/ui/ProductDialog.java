package com.inventory.ui;

import com.inventory.model.Product;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Product Dialog for Add/Update operations
 */
public class ProductDialog extends JDialog {
    
    private JTextField txtName, txtPrice, txtQuantity, txtCategory;
    private JButton btnSave, btnCancel;
    private Product product;
    private boolean confirmed = false;
    
    /**
     * Constructor
     * @param parent Parent frame
     * @param title Dialog title
     * @param product Product to edit (null for new product)
     */
    public ProductDialog(JFrame parent, String title, Product product) {
        super(parent, title, true);
        this.product = product;
        
        initializeUI();
        
        if (product != null) {
            populateFields();
        }
    }
    
    /**
     * Initialize UI components
     */
    private void initializeUI() {
        setSize(400, 300);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));
        setResizable(false);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Product Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        JLabel lblName = new JLabel("Product Name:");
        lblName.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(lblName, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        txtName = new JTextField(20);
        txtName.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(txtName, gbc);
        
        // Price
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        JLabel lblPrice = new JLabel("Price ($):");
        lblPrice.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(lblPrice, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        txtPrice = new JTextField(20);
        txtPrice.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(txtPrice, gbc);
        
        // Quantity
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        JLabel lblQuantity = new JLabel("Quantity:");
        lblQuantity.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(lblQuantity, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        txtQuantity = new JTextField(20);
        txtQuantity.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(txtQuantity, gbc);
        
        // Category
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.3;
        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(lblCategory, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        txtCategory = new JTextField(20);
        txtCategory.setFont(new Font("Arial", Font.PLAIN, 16));
        formPanel.add(txtCategory, gbc);
        
        add(formPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        btnSave = new JButton("Save");
        btnSave.setPreferredSize(new Dimension(100, 35));
        btnSave.setBackground(new Color(46, 204, 113));
        btnSave.setForeground(Color.BLACK);
        btnSave.setFocusPainted(false);
        btnSave.addActionListener(e -> saveProduct());
        
        btnCancel = new JButton("Cancel");
        btnCancel.setPreferredSize(new Dimension(100, 35));
        btnCancel.setBackground(new Color(149, 165, 166));
        btnCancel.setForeground(Color.BLACK);
        btnCancel.setFocusPainted(false);
        btnCancel.addActionListener(e -> dispose());
        
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Add enter key listener for save
        KeyListener enterListener = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    saveProduct();
                }
            }
        };
        
        txtName.addKeyListener(enterListener);
        txtPrice.addKeyListener(enterListener);
        txtQuantity.addKeyListener(enterListener);
        txtCategory.addKeyListener(enterListener);
    }
    
    /**
     * Populate fields with product data (for update)
     */
    private void populateFields() {
        txtName.setText(product.getName());
        txtPrice.setText(String.valueOf(product.getPrice()));
        txtQuantity.setText(String.valueOf(product.getQuantity()));
        txtCategory.setText(product.getCategory());
    }
    
    /**
     * Validate and save product
     */
    private void saveProduct() {
        // Validate inputs
        if (!validateInputs()) {
            return;
        }
        
        // Create product object
        String name = txtName.getText().trim();
        double price = Double.parseDouble(txtPrice.getText().trim());
        int quantity = Integer.parseInt(txtQuantity.getText().trim());
        String category = txtCategory.getText().trim();
        
        product = new Product(name, price, quantity, category);
        confirmed = true;
        dispose();
    }
    
    /**
     * Validate input fields
     */
    private boolean validateInputs() {
        // Validate name
        if (txtName.getText().trim().isEmpty()) {
            showError("Product name cannot be empty!");
            txtName.requestFocus();
            return false;
        }
        
        // Validate price
        try {
            double price = Double.parseDouble(txtPrice.getText().trim());
            if (price < 0) {
                showError("Price cannot be negative!");
                txtPrice.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            showError("Invalid price! Please enter a valid number.");
            txtPrice.requestFocus();
            return false;
        }
        
        // Validate quantity
        try {
            int quantity = Integer.parseInt(txtQuantity.getText().trim());
            if (quantity < 0) {
                showError("Quantity cannot be negative!");
                txtQuantity.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            showError("Invalid quantity! Please enter a valid integer.");
            txtQuantity.requestFocus();
            return false;
        }
        
        // Validate category
        if (txtCategory.getText().trim().isEmpty()) {
            showError("Category cannot be empty!");
            txtCategory.requestFocus();
            return false;
        }
        
        return true;
    }
    
    /**
     * Show error message
     */
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Check if user confirmed the operation
     */
    public boolean isConfirmed() {
        return confirmed;
    }
    
    /**
     * Get the product object
     */
    public Product getProduct() {
        return product;
    }
}
