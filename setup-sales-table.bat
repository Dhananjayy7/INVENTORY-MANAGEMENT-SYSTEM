@echo off
cls
echo =========================================================================
echo                  CREATE SALES TABLE - Setup Script
echo =========================================================================
echo.
echo This script will create the 'sales' table in your inventory_db database.
echo.
echo Database Information:
echo   - Database: inventory_db
echo   - Username: root
echo   - Password: Dj@031006
echo.
echo =========================================================================
echo.

echo Step 1: Checking if MySQL is accessible...
echo.

where mysql >nul 2>&1
if %ERRORLEVEL% EQU 0 (
    echo [OK] MySQL command found!
    echo.
    echo Step 2: Creating sales table...
    echo.
    
    mysql -u root -pDj@031006 inventory_db < create-sales-table.sql
    
    if %ERRORLEVEL% EQU 0 (
        echo.
        echo =========================================================================
        echo [SUCCESS] Sales table created successfully!
        echo =========================================================================
        echo.
        echo You can now use the Billing System feature.
        echo Run quick-run.bat to start the application.
    ) else (
        echo.
        echo =========================================================================
        echo [ERROR] Failed to create sales table
        echo =========================================================================
        echo.
        echo Please try MANUAL SETUP instead:
        echo.
        echo 1. Open MySQL Workbench
        echo 2. Connect to localhost (user: root, password: Dj@031006^)
        echo 3. Select 'inventory_db' database
        echo 4. Open and run 'create-sales-table.sql' file
        echo.
    )
) else (
    echo [WARNING] MySQL command not found in PATH
    echo.
    echo =========================================================================
    echo MANUAL SETUP REQUIRED
    echo =========================================================================
    echo.
    echo Since MySQL is not in your system PATH, please follow these steps:
    echo.
    echo 1. Open MySQL Workbench
    echo 2. Connect to your local MySQL server
    echo    - Host: localhost
    echo    - Username: root
    echo    - Password: Dj@031006
    echo.
    echo 3. Click on 'inventory_db' schema
    echo.
    echo 4. Click File ^> Open SQL Script
    echo.
    echo 5. Browse to and open: create-sales-table.sql
    echo    (located in this folder^)
    echo.
    echo 6. Click the Execute button (lightning bolt icon^)
    echo.
    echo 7. You should see "Sales table created successfully!"
    echo.
    echo =========================================================================
    echo.
    echo For detailed instructions, see: BILLING-TROUBLESHOOTING.txt
    echo.
)

echo.
echo =========================================================================
pause
