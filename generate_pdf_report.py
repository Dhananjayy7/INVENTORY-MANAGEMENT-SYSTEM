from reportlab.lib.pagesizes import letter, A4
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, PageBreak
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.units import inch
from reportlab.lib.enums import TA_CENTER, TA_JUSTIFY, TA_LEFT

# Create PDF document
doc = SimpleDocTemplate("Inventory_Management_System_Report_FINAL.pdf", pagesize=A4,
                        rightMargin=72, leftMargin=72,
                        topMargin=72, bottomMargin=18)

# Container for the 'Flowable' objects
story = []

# Get styles
styles = getSampleStyleSheet()
styles.add(ParagraphStyle(name='Justify', alignment=TA_JUSTIFY, fontSize=13, fontName="Times-Roman"))
styles.add(ParagraphStyle(name='CustomTOC', alignment=TA_LEFT, fontSize=13, fontName="Times-Roman"))
styles.add(ParagraphStyle(name='Heading1Center', alignment=TA_CENTER, fontSize=18, fontName="Times-Bold"))
styles.add(ParagraphStyle(name='Heading2Center', alignment=TA_CENTER, fontSize=16, fontName="Times-Bold"))
styles.add(ParagraphStyle(name='Heading3Center', alignment=TA_CENTER, fontSize=15, fontName="Times-Bold"))




# Title Page
story.append(Paragraph("INVENTORY MANAGEMENT SYSTEM", styles["Heading1Center"]))
story.append(Spacer(1, 0.5*inch))
story.append(Paragraph("Technical Report", styles["Heading2Center"]))
story.append(Spacer(1, 2*inch))

# Abstract
story.append(Paragraph("ABSTRACT", styles["Heading3Center"]))
story.append(Spacer(1, 0.3*inch))
story.append(Paragraph("This document presents a comprehensive technical report on the Inventory Management System, a Java Swing-based application with MySQL database integration. The system provides essential inventory management features including product tracking, billing functionality, and daily reporting capabilities. This report details the system's architecture, implementation, and functionality.", styles["Justify"]))
story.append(PageBreak())

# Table of Contents
story.append(Paragraph("TABLE OF CONTENTS", styles["Heading3Center"]))
story.append(Spacer(1, 0.3*inch))
story.append(Paragraph("Abstract ................................................................................ 1", styles["CustomTOC"]))
story.append(Paragraph("1. Introduction ........................................................................ 2", styles["CustomTOC"]))
story.append(Paragraph("2. Literature Survey .................................................................. 6", styles["CustomTOC"]))
story.append(Paragraph("3. Requirement Analysis .......................................................... 9", styles["CustomTOC"]))
story.append(Paragraph("4. Architecture & Design ....................................................... 12", styles["CustomTOC"]))
story.append(Paragraph("5. Implementation ................................................................. 15", styles["CustomTOC"]))
story.append(Paragraph("6. Results and Discussion ...................................................... 20", styles["CustomTOC"]))
story.append(Paragraph("7. Conclusion ........................................................................ 25", styles["CustomTOC"]))
story.append(Paragraph("8. References ........................................................................ 26", styles["CustomTOC"]))
story.append(PageBreak())

# Chapter 1: Introduction
story.append(Paragraph("1. INTRODUCTION", styles["Heading2"]))
story.append(Spacer(1, 0.3*inch))
story.append(Paragraph("1.1 Problem Statement", styles["Heading3"]))
story.append(Paragraph("Inventory management is a critical aspect of business operations, particularly for retail and wholesale organizations. Traditional manual inventory tracking methods are prone to errors, inefficiencies, and lack real-time visibility. The need for an automated inventory management system that can track products, manage stock levels, process sales, and generate reports is essential for modern businesses.", styles["Justify"]))
story.append(Spacer(1, 0.2*inch))
story.append(Paragraph("1.2 Scope of Work", styles["Heading3"]))
story.append(Paragraph("The Inventory Management System is designed to provide a comprehensive solution for managing product inventory with the following key features:", styles["Justify"]))
story.append(Spacer(1, 0.1*inch))
story.append(Paragraph("* Product Management: Add, update, delete, and view products with details such as name, description, quantity, and price", styles["Justify"]))
story.append(Paragraph("* Billing System: Process sales transactions with customer information and payment methods", styles["Justify"]))
story.append(Paragraph("* Daily Reporting: Generate reports on daily sales and inventory status", styles["Justify"]))
story.append(Paragraph("* Database Integration: MySQL database for persistent storage of product and transaction data", styles["Justify"]))
story.append(Paragraph("* User-Friendly Interface: Intuitive graphical user interface with enhanced button visibility", styles["Justify"]))
story.append(PageBreak())

# Chapter 2: Literature Survey
story.append(Paragraph("2. LITERATURE SURVEY", styles["Heading2"]))
story.append(Spacer(1, 0.3*inch))
story.append(Paragraph("Inventory management systems have evolved significantly with advances in technology. Traditional systems relied on manual record-keeping, which was time-consuming and error-prone. Modern inventory management systems leverage database technologies and graphical user interfaces to provide real-time tracking and reporting capabilities.", styles["Justify"]))
story.append(Spacer(1, 0.2*inch))
story.append(Paragraph("Java Swing has been widely used for developing desktop applications due to its platform independence and rich set of UI components. MySQL is a popular choice for database management due to its reliability, performance, and ease of use. The combination of Java Swing and MySQL provides a robust foundation for developing inventory management applications.", styles["Justify"]))
story.append(Spacer(1, 0.2*inch))
story.append(Paragraph("Recent trends in inventory management include integration with barcode scanning, cloud-based storage, and mobile accessibility. However, for small to medium-sized businesses, a desktop-based solution with local database storage remains a practical and cost-effective option.", styles["Justify"]))
story.append(PageBreak())

# Chapter 3: Requirement Analysis
story.append(Paragraph("3. REQUIREMENT ANALYSIS", styles["Heading2"]))
story.append(Spacer(1, 0.3*inch))
story.append(Paragraph("3.1 Software Requirements", styles["Heading3"]))
story.append(Paragraph("* Java Development Kit (JDK) 8 or higher", styles["Justify"]))
story.append(Paragraph("* MySQL Database Server 5.7 or higher", styles["Justify"]))
story.append(Paragraph("* MySQL Connector/J JDBC Driver", styles["Justify"]))
story.append(Paragraph("* Integrated Development Environment (IDE) such as IntelliJ IDEA or Eclipse", styles["Justify"]))
story.append(Paragraph("* Apache Maven for dependency management", styles["Justify"]))
story.append(Spacer(1, 0.2*inch))
story.append(Paragraph("3.2 Hardware Requirements", styles["Heading3"]))
story.append(Paragraph("* Minimum 2 GHz processor", styles["Justify"]))
story.append(Paragraph("* Minimum 4 GB RAM", styles["Justify"]))
story.append(Paragraph("* Minimum 500 MB available disk space", styles["Justify"]))
story.append(Paragraph("* Display resolution of 1024x768 or higher", styles["Justify"]))
story.append(PageBreak())

# Chapter 4: Architecture & Design
story.append(Paragraph("4. ARCHITECTURE & DESIGN", styles["Heading2"]))
story.append(Spacer(1, 0.3*inch))
story.append(Paragraph("4.1 System Architecture", styles["Heading3"]))
story.append(Paragraph("The Inventory Management System follows a three-tier architecture:", styles["Justify"]))
story.append(Spacer(1, 0.1*inch))
story.append(Paragraph("* Presentation Layer: Java Swing GUI components for user interaction", styles["Justify"]))
story.append(Paragraph("* Business Logic Layer: Service classes for processing business rules", styles["Justify"]))
story.append(Paragraph("* Data Access Layer: DAO classes for database operations", styles["Justify"]))
story.append(Spacer(1, 0.2*inch))
story.append(Paragraph("4.2 Database Design", styles["Heading3"]))
story.append(Paragraph("The system uses a MySQL database with the following tables:", styles["Justify"]))
story.append(Spacer(1, 0.1*inch))
story.append(Paragraph("Products Table:", styles["Justify"]))
story.append(Paragraph("- id (INT, PRIMARY KEY, AUTO_INCREMENT)", styles["Justify"]))
story.append(Paragraph("- name (VARCHAR)", styles["Justify"]))
story.append(Paragraph("- description (TEXT)", styles["Justify"]))
story.append(Paragraph("- quantity (INT)", styles["Justify"]))
story.append(Paragraph("- price (DECIMAL)", styles["Justify"]))
story.append(Spacer(1, 0.1*inch))
story.append(Paragraph("Sales Table:", styles["Justify"]))
story.append(Paragraph("- id (INT, PRIMARY KEY, AUTO_INCREMENT)", styles["Justify"]))
story.append(Paragraph("- product_name (VARCHAR)", styles["Justify"]))
story.append(Paragraph("- quantity (INT)", styles["Justify"]))
story.append(Paragraph("- unit_price (DECIMAL)", styles["Justify"]))
story.append(Paragraph("- total_amount (DECIMAL)", styles["Justify"]))
story.append(Paragraph("- sale_date (DATE)", styles["Justify"]))
story.append(Paragraph("- customer_name (VARCHAR)", styles["Justify"]))
story.append(Paragraph("- payment_method (VARCHAR)", styles["Justify"]))
story.append(PageBreak())

# Chapter 5: Implementation
story.append(Paragraph("5. IMPLEMENTATION", styles["Heading2"]))
story.append(Spacer(1, 0.3*inch))
story.append(Paragraph("5.1 Main Application Window", styles["Heading3"]))
story.append(Paragraph("The main application window (InventoryManagementSystem.java) provides navigation to all system features through a set of styled buttons with enhanced visibility.", styles["Justify"]))
story.append(Spacer(1, 0.2*inch))
story.append(Paragraph("5.2 Product Management", styles["Heading3"]))
story.append(Paragraph("The product management functionality allows users to:", styles["Justify"]))
story.append(Paragraph("- Add new products with name, description, quantity, and price", styles["Justify"]))
story.append(Paragraph("- Update existing product information", styles["Justify"]))
story.append(Paragraph("- Delete products from the inventory", styles["Justify"]))
story.append(Paragraph("- View all products in a table format", styles["Justify"]))
story.append(Spacer(1, 0.2*inch))
story.append(Paragraph("5.3 Billing System", styles["Heading3"]))
story.append(Paragraph("The billing system (BillingDialog.java) enables sales processing with features:", styles["Justify"]))
story.append(Paragraph("- Product selection from inventory", styles["Justify"]))
story.append(Paragraph("- Quantity specification with stock validation", styles["Justify"]))
story.append(Paragraph("- Shopping cart functionality", styles["Justify"]))
story.append(Paragraph("- Customer information capture", styles["Justify"]))
story.append(Paragraph("- Payment method selection", styles["Justify"]))
story.append(Paragraph("- Transaction recording", styles["Justify"]))
story.append(Spacer(1, 0.2*inch))
story.append(Paragraph("5.4 Daily Reporting", styles["Heading3"]))
story.append(Paragraph("The daily reporting system (DailyReportDialog.java) provides:", styles["Justify"]))
story.append(Paragraph("- Date-based sales reporting", styles["Justify"]))
story.append(Paragraph("- Summary statistics", styles["Justify"]))
story.append(Paragraph("- Detailed transaction listing", styles["Justify"]))
story.append(Paragraph("- Export functionality to text files", styles["Justify"]))
story.append(PageBreak())

# Chapter 6: Results and Discussion
story.append(Paragraph("6. RESULTS AND DISCUSSION", styles["Heading2"]))
story.append(Spacer(1, 0.3*inch))
story.append(Paragraph("The implemented system successfully addresses the inventory management requirements with a user-friendly interface and robust functionality. Key achievements include:", styles["Justify"]))
story.append(Spacer(1, 0.1*inch))
story.append(Paragraph("* Enhanced button visibility through improved styling with borders and hover effects", styles["Justify"]))
story.append(Paragraph("* Comprehensive billing system with stock validation to prevent overselling", styles["Justify"]))
story.append(Paragraph("* Daily reporting with detailed transaction information", styles["Justify"]))
story.append(Paragraph("* Reliable database integration with proper error handling", styles["Justify"]))
story.append(PageBreak())

# Chapter 7: Conclusion
story.append(Paragraph("7. CONCLUSION", styles["Heading2"]))
story.append(Spacer(1, 0.3*inch))
story.append(Paragraph("The Inventory Management System provides a complete solution for small to medium-sized businesses to manage their inventory effectively. The system's modular design allows for easy maintenance and future enhancements. The integration of billing and reporting features makes it a comprehensive business tool.", styles["Justify"]))
story.append(PageBreak())

# Chapter 8: References
story.append(Paragraph("8. REFERENCES", styles["Heading2"]))
story.append(Spacer(1, 0.3*inch))
story.append(Paragraph("[1] Oracle. Java Swing Documentation. https://docs.oracle.com/javase/tutorial/uiswing/", styles["Justify"]))
story.append(Paragraph("[2] MySQL AB. MySQL Documentation. https://dev.mysql.com/doc/", styles["Justify"]))
story.append(Paragraph("[3] Oracle. JDBC Documentation. https://docs.oracle.com/javase/tutorial/jdbc/", styles["Justify"]))
story.append(Paragraph("[4] Gamma, E., Helm, R., Johnson, R., & Vlissides, J. Design Patterns: Elements of Reusable Object-Oriented Software. Addison-Wesley, 1995.", styles["Justify"]))
story.append(Paragraph("[5] Fowler, M. Patterns of Enterprise Application Architecture. Addison-Wesley, 2002.", styles["Justify"]))

# Build PDF
doc.build(story)
print("PDF report generated successfully!")