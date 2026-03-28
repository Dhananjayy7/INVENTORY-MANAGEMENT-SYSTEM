package com.inventory.ui;

import com.inventory.dao.ProductDAO;
import com.inventory.dao.SaleDAO;
import com.inventory.model.Product;
import com.inventory.model.Sale;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Billing Dialog for processing sales transactions
 */
public class BillingDialog extends JDialog {
    
    private ProductDAO productDAO;
    private SaleDAO saleDAO;
    
    private JComboBox<String> cmbProduct;
    private JTextField txtQuantity, txtCustomerName;
    private JComboBox<String> cmbPaymentMethod;
    private JLabel lblUnitPrice, lblTotalAmount;
    private JButton btnAddToCart, btnProcessSale, btnClear, btnClose;
    
    private JTable cartTable;
    private DefaultTableModel cartTableModel;
    private final String[] cartColumns = {"Product", "Quantity", "Unit Price", "Total"};
    
    private List<Product> products;
    private List<CartItem> cartItems;
    
    /**
     * Constructor
     */
    public BillingDialog(JFrame parent) {
        super(parent, "Billing System", true);
        productDAO = new ProductDAO();
        saleDAO = new SaleDAO();
        cartItems = new ArrayList<>();
        
        initializeUI();
        loadProducts();
    }
    
    /**
     * Initialize UI components
     */
    private void initializeUI() {
        setSize(700, 600);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(52, 73, 94));
        JLabel lblTitle = new JLabel("Billing System");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(Color.WHITE);
        titlePanel.add(lblTitle);
        add(titlePanel, BorderLayout.NORTH);
        
        // Product Selection Panel
        JPanel selectionPanel = new JPanel(new GridBagLayout());
        selectionPanel.setBorder(BorderFactory.createTitledBorder("Product Selection"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Product
        gbc.gridx = 0;
        gbc.gridy = 0;
        selectionPanel.add(new JLabel("Product:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cmbProduct = new JComboBox<>();
        cmbProduct.addActionListener(e -> updatePriceDisplay());
        selectionPanel.add(cmbProduct, gbc);
        
        // Quantity
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        selectionPanel.add(new JLabel("Quantity:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        txtQuantity = new JTextField(10);
        txtQuantity.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                calculateTotal();
            }
        });
        selectionPanel.add(txtQuantity, gbc);
        
        // Unit Price
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        selectionPanel.add(new JLabel("Unit Price:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        lblUnitPrice = new JLabel("$0.00");
        lblUnitPrice.setFont(new Font("Arial", Font.BOLD, 14));
        selectionPanel.add(lblUnitPrice, gbc);
        
        // Total Amount
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        selectionPanel.add(new JLabel("Total:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        lblTotalAmount = new JLabel("$0.00");
        lblTotalAmount.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotalAmount.setForeground(new Color(39, 174, 96));
        selectionPanel.add(lblTotalAmount, gbc);
        
        // Add to Cart Button
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        btnAddToCart = new JButton("Add to Cart");
        btnAddToCart.setBackground(new Color(52, 152, 219));
        btnAddToCart.setForeground(Color.BLACK);
        btnAddToCart.setFocusPainted(false);
        btnAddToCart.addActionListener(e -> addToCart());
        selectionPanel.add(btnAddToCart, gbc);
        
        add(selectionPanel, BorderLayout.NORTH);
        
        // Cart Table
        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.setBorder(BorderFactory.createTitledBorder("Shopping Cart"));
        
        cartTableModel = new DefaultTableModel(cartColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        cartTable = new JTable(cartTableModel);
        cartTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(cartTable);
        cartPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(cartPanel, BorderLayout.CENTER);
        
        // Checkout Panel
        JPanel checkoutPanel = new JPanel(new GridBagLayout());
        checkoutPanel.setBorder(BorderFactory.createTitledBorder("Checkout"));
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Customer Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        checkoutPanel.add(new JLabel("Customer Name:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        txtCustomerName = new JTextField(15);
        checkoutPanel.add(txtCustomerName, gbc);
        
        // Payment Method
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        checkoutPanel.add(new JLabel("Payment Method:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        cmbPaymentMethod = new JComboBox<>(new String[]{"Cash", "Credit Card", "Debit Card", "UPI", "Net Banking"});
        checkoutPanel.add(cmbPaymentMethod, gbc);
        
        add(checkoutPanel, BorderLayout.SOUTH);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        btnProcessSale = createStyledButton("Process Sale", new Color(46, 204, 113));
        btnProcessSale.addActionListener(e -> processSale());
        
        btnClear = createStyledButton("Clear Cart", new Color(230, 126, 34));
        btnClear.addActionListener(e -> clearCart());
        
        btnClose = createStyledButton("Close", new Color(149, 165, 166));
        btnClose.addActionListener(e -> dispose());
        
        buttonPanel.add(btnProcessSale);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnClose);
        
        JPanel southContainer = new JPanel(new BorderLayout());
        southContainer.add(checkoutPanel, BorderLayout.NORTH);
        southContainer.add(buttonPanel, BorderLayout.SOUTH);
        
        add(southContainer, BorderLayout.SOUTH);
    }
    
    /**
     * Create styled button
     */
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(130, 35));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.darker(), 2),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return button;
    }
    
    /**
     * Load products into combo box
     */
    private void loadProducts() {
        products = productDAO.getAllProducts();
        cmbProduct.removeAllItems();
        
        for (Product product : products) {
            cmbProduct.addItem(product.getName() + " (Stock: " + product.getQuantity() + ")");
        }
        
        if (!products.isEmpty()) {
            updatePriceDisplay();
        }
    }
    
    /**
     * Update price display when product is selected
     */
    private void updatePriceDisplay() {
        int selectedIndex = cmbProduct.getSelectedIndex();
        if (selectedIndex >= 0 && selectedIndex < products.size()) {
            Product product = products.get(selectedIndex);
            lblUnitPrice.setText(String.format("$%.2f", product.getPrice()));
            calculateTotal();
        }
    }
    
    /**
     * Calculate total amount
     */
    private void calculateTotal() {
        try {
            int selectedIndex = cmbProduct.getSelectedIndex();
            if (selectedIndex >= 0 && selectedIndex < products.size()) {
                Product product = products.get(selectedIndex);
                int quantity = Integer.parseInt(txtQuantity.getText().trim());
                double total = product.getPrice() * quantity;
                lblTotalAmount.setText(String.format("$%.2f", total));
            }
        } catch (NumberFormatException e) {
            lblTotalAmount.setText("$0.00");
        }
    }
    
    /**
     * Add item to cart
     */
    private void addToCart() {
        int selectedIndex = cmbProduct.getSelectedIndex();
        if (selectedIndex < 0) {
            JOptionPane.showMessageDialog(this, "Please select a product!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            int quantity = Integer.parseInt(txtQuantity.getText().trim());
            if (quantity <= 0) {
                JOptionPane.showMessageDialog(this, "Quantity must be greater than 0!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Product product = products.get(selectedIndex);
            
            // Calculate quantity already in cart for this product
            int quantityInCart = 0;
            for (CartItem item : cartItems) {
                if (item.getProduct().getId() == product.getId()) {
                    quantityInCart += item.getQuantity();
                }
            }
            
            // Check if total quantity (in cart + new) exceeds available stock
            int totalQuantity = quantityInCart + quantity;
            if (totalQuantity > product.getQuantity()) {
                JOptionPane.showMessageDialog(this, 
                    String.format("Insufficient stock!\nAvailable: %d\nAlready in cart: %d\nYou can add: %d more", 
                        product.getQuantity(), quantityInCart, product.getQuantity() - quantityInCart), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double total = product.getPrice() * quantity;
            
            // Add to cart items
            CartItem item = new CartItem(product, quantity, total);
            cartItems.add(item);
            
            // Add to table
            Object[] row = {product.getName(), quantity, String.format("$%.2f", product.getPrice()), String.format("$%.2f", total)};
            cartTableModel.addRow(row);
            
            // Clear quantity field
            txtQuantity.setText("");
            calculateTotal();
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid quantity!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Process the sale
     */
    private void processSale() {
        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String customerName = txtCustomerName.getText().trim();
        if (customerName.isEmpty()) {
            customerName = "Walk-in Customer";
        }
        
        String paymentMethod = (String) cmbPaymentMethod.getSelectedItem();
        boolean allSuccess = true;
        
        for (CartItem item : cartItems) {
            // Create sale record
            Sale sale = new Sale(
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getQuantity(),
                item.getProduct().getPrice(),
                item.getTotal(),
                customerName,
                paymentMethod
            );
            
            if (saleDAO.createSale(sale)) {
                // Update product quantity
                Product product = item.getProduct();
                product.setQuantity(product.getQuantity() - item.getQuantity());
                productDAO.updateProduct(product);
            } else {
                allSuccess = false;
            }
        }
        
        if (allSuccess) {
            double grandTotal = cartItems.stream().mapToDouble(CartItem::getTotal).sum();
            JOptionPane.showMessageDialog(this, 
                String.format("Sale processed successfully!\nTotal Amount: $%.2f", grandTotal), 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            clearCart();
            loadProducts(); // Refresh product list
        } else {
            JOptionPane.showMessageDialog(this, "Some sales failed to process!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Clear the cart
     */
    private void clearCart() {
        cartItems.clear();
        cartTableModel.setRowCount(0);
        txtCustomerName.setText("");
        txtQuantity.setText("");
        calculateTotal();
    }
    
    /**
     * Inner class to represent cart items
     */
    private class CartItem {
        private Product product;
        private int quantity;
        private double total;
        
        public CartItem(Product product, int quantity, double total) {
            this.product = product;
            this.quantity = quantity;
            this.total = total;
        }
        
        public Product getProduct() {
            return product;
        }
        
        public int getQuantity() {
            return quantity;
        }
        
        public double getTotal() {
            return total;
        }
    }
}
