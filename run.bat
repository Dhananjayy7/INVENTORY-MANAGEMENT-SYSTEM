@echo off
REM Batch script to run the Inventory Management System

echo ========================================
echo Starting Inventory Management System
echo ========================================
echo.
echo Make sure MySQL server is running!
echo Make sure you have created the database using database_schema.sql
echo.

REM Note: If you have MySQL JDBC driver, add it to classpath like this:
REM java -cp "bin;path\to\mysql-connector-java-8.0.x.jar" com.inventory.ui.InventoryManagementSystem

REM For now, running without external JAR (you need to add MySQL driver to classpath)
java -cp bin com.inventory.ui.InventoryManagementSystem

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ========================================
    echo Application failed to start!
    echo ========================================
    echo.
    echo Possible causes:
    echo 1. MySQL JDBC driver not in classpath
    echo 2. Database not created or not accessible
    echo 3. Incorrect database credentials
    echo.
    echo To fix:
    echo - Download MySQL Connector/J from https://dev.mysql.com/downloads/connector/j/
    echo - Update run.bat to include the JAR in classpath
    echo - Update database credentials in DatabaseConnection.java
    echo.
)

pause
