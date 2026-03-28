package com.inventory.ui;

import com.inventory.dao.SaleDAO;
import com.inventory.model.Sale;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Daily Report Dialog for viewing sales reports
 */
public class DailyReportDialog extends JDialog {
    
    private SaleDAO saleDAO;
    
    private JSpinner dateSpinner;
    private JButton btnGenerateReport, btnClose, btnExport;
    private JTable reportTable;
    private DefaultTableModel reportTableModel;
    private JLabel lblTotalSales, lblTotalRevenue, lblTotalTransactions;
    
    private final String[] reportColumns = {"Product Name", "Quantity Sold", "Avg Price", "Total Revenue"};
    
    /**
     * Constructor
     */
    public DailyReportDialog(JFrame parent) {
        super(parent, "Daily Sales Report", true);
        saleDAO = new SaleDAO();
        
        initializeUI();
        generateReport(); // Auto-generate for today
    }
    
    /**
     * Initialize UI components
     */
    private void initializeUI() {
        setSize(800, 600);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(10, 10));
        
        // Title Panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(52, 73, 94));
        JLabel lblTitle = new JLabel("Daily Sales Report");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(Color.WHITE);
        titlePanel.add(lblTitle);
        add(titlePanel, BorderLayout.NORTH);
        
        // Date Selection Panel
        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        datePanel.setBorder(BorderFactory.createTitledBorder("Select Date"));
        
        datePanel.add(new JLabel("Date:"));
        
        // Create date spinner with today's date
        SpinnerDateModel dateModel = new SpinnerDateModel();
        dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);
        dateSpinner.setPreferredSize(new Dimension(150, 30));
        datePanel.add(dateSpinner);
        
        btnGenerateReport = createStyledButton("Generate Report", new Color(52, 152, 219));
        btnGenerateReport.addActionListener(e -> generateReport());
        datePanel.add(btnGenerateReport);
        
        btnExport = createStyledButton("Export to Text", new Color(230, 126, 34));
        btnExport.addActionListener(e -> exportReport());
        datePanel.add(btnExport);
        
        add(datePanel, BorderLayout.NORTH);
        
        // Report Table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Sales Details"));
        
        reportTableModel = new DefaultTableModel(reportColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        reportTable = new JTable(reportTableModel);
        reportTable.setRowHeight(25);
        reportTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        JScrollPane scrollPane = new JScrollPane(reportTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        add(tablePanel, BorderLayout.CENTER);
        
        // Statistics Panel
        JPanel statsPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Summary Statistics"));
        statsPanel.setPreferredSize(new Dimension(0, 120));
        
        statsPanel.add(new JLabel("Total Transactions:"));
        lblTotalTransactions = new JLabel("0");
        lblTotalTransactions.setFont(new Font("Arial", Font.BOLD, 14));
        statsPanel.add(lblTotalTransactions);
        
        statsPanel.add(new JLabel("Total Items Sold:"));
        lblTotalSales = new JLabel("0");
        lblTotalSales.setFont(new Font("Arial", Font.BOLD, 14));
        statsPanel.add(lblTotalSales);
        
        statsPanel.add(new JLabel("Total Revenue:"));
        lblTotalRevenue = new JLabel("$0.00");
        lblTotalRevenue.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotalRevenue.setForeground(new Color(39, 174, 96));
        statsPanel.add(lblTotalRevenue);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        btnClose = createStyledButton("Close", new Color(149, 165, 166));
        btnClose.addActionListener(e -> dispose());
        buttonPanel.add(btnClose);
        
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(statsPanel, BorderLayout.CENTER);
        southPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(southPanel, BorderLayout.SOUTH);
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
        button.setPreferredSize(new Dimension(150, 35));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.darker(), 2),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return button;
    }
    
    /**
     * Generate report for selected date
     */
    private void generateReport() {
        // Clear existing data
        reportTableModel.setRowCount(0);
        
        // Get selected date
        java.util.Date selectedDate = (java.util.Date) dateSpinner.getValue();
        LocalDate localDate = new java.sql.Date(selectedDate.getTime()).toLocalDate();
        
        // Get sales data
        List<Sale> sales = saleDAO.getSalesGroupedByProduct(localDate);
        
        int totalQuantity = 0;
        double totalRevenue = 0.0;
        
        for (Sale sale : sales) {
            Object[] row = {
                sale.getProductName(),
                sale.getQuantity(),
                String.format("$%.2f", sale.getUnitPrice()),
                String.format("$%.2f", sale.getTotalAmount())
            };
            reportTableModel.addRow(row);
            
            totalQuantity += sale.getQuantity();
            totalRevenue += sale.getTotalAmount();
        }
        
        // Get transaction count
        int transactionCount = saleDAO.getCountSalesByDate(localDate);
        
        // Update statistics
        lblTotalTransactions.setText(String.valueOf(transactionCount));
        lblTotalSales.setText(String.valueOf(totalQuantity));
        lblTotalRevenue.setText(String.format("$%.2f", totalRevenue));
        
        if (sales.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No sales data found for the selected date.", 
                "Information", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Export report to text file
     */
    private void exportReport() {
        if (reportTableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, 
                "No data to export!", 
                "Warning", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Report");
        fileChooser.setSelectedFile(new java.io.File("daily_sales_report.txt"));
        
        int userSelection = fileChooser.showSaveDialog(this);
        
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            try (java.io.PrintWriter writer = new java.io.PrintWriter(fileChooser.getSelectedFile())) {
                // Write header
                java.util.Date selectedDate = (java.util.Date) dateSpinner.getValue();
                LocalDate localDate = new java.sql.Date(selectedDate.getTime()).toLocalDate();
                
                writer.println("========================================");
                writer.println("       DAILY SALES REPORT");
                writer.println("========================================");
                writer.println("Date: " + new java.text.SimpleDateFormat("yyyy-MM-dd").format(selectedDate));
                writer.println("Generated: " + new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date()));
                writer.println("========================================\n");
                
                // Write summary statistics
                writer.println("SUMMARY STATISTICS:");
                writer.println("Total Transactions: " + lblTotalTransactions.getText());
                writer.println("Total Items Sold: " + lblTotalSales.getText());
                writer.println("Total Revenue: " + lblTotalRevenue.getText());
                writer.println("\n========================================\n");
                
                // Write product summary table
                writer.println("PRODUCT SUMMARY:");
                writer.printf("%-30s %-15s %-15s %-15s%n", "Product Name", "Quantity Sold", "Avg Price", "Total Revenue");
                writer.println("--------------------------------------------------------------------------------");
                
                // Write product summary data
                for (int i = 0; i < reportTableModel.getRowCount(); i++) {
                    writer.printf("%-30s %-15s %-15s %-15s%n",
                        reportTableModel.getValueAt(i, 0),
                        reportTableModel.getValueAt(i, 1),
                        reportTableModel.getValueAt(i, 2),
                        reportTableModel.getValueAt(i, 3));
                }
                
                writer.println("\n========================================\n");
                
                // Write detailed transaction list with customer and payment info
                writer.println("DETAILED TRANSACTIONS:");
                List<Sale> detailedSales = saleDAO.getSalesByDate(localDate);
                
                if (!detailedSales.isEmpty()) {
                    writer.printf("%-25s %-10s %-12s %-15s %-20s %-15s%n", 
                        "Product", "Quantity", "Unit Price", "Total", "Customer", "Payment Method");
                    writer.println("---------------------------------------------------------------------------------------------------");
                    
                    for (Sale sale : detailedSales) {
                        writer.printf("%-25s %-10d $%-11.2f $%-14.2f %-20s %-15s%n",
                            sale.getProductName().length() > 25 ? sale.getProductName().substring(0, 22) + "..." : sale.getProductName(),
                            sale.getQuantity(),
                            sale.getUnitPrice(),
                            sale.getTotalAmount(),
                            sale.getCustomerName() != null ? 
                                (sale.getCustomerName().length() > 20 ? sale.getCustomerName().substring(0, 17) + "..." : sale.getCustomerName()) : "N/A",
                            sale.getPaymentMethod());
                    }
                }
                
                writer.println("\n========================================");
                writer.println("End of Report");
                writer.println("========================================");
                
                JOptionPane.showMessageDialog(this, 
                    "Report exported successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, 
                    "Failed to export report: " + e.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
