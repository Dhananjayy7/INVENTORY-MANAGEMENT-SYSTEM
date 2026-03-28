@echo off
echo =========================================
echo   Database Update for Billing System
echo =========================================
echo.
echo This script will update your database to add the sales table.
echo.
echo Please ensure:
echo   1. MySQL is running
echo   2. You have created the inventory_db database
echo   3. You know your MySQL root password
echo.
pause

echo.
echo Running database update...
echo.

mysql -u root -p inventory_db < update_schema.sql

if %ERRORLEVEL% EQU 0 (
    echo.
    echo =========================================
    echo   Database updated successfully!
    echo =========================================
    echo.
    echo You can now use the Billing System and Daily Report features.
) else (
    echo.
    echo =========================================
    echo   ERROR: Database update failed!
    echo =========================================
    echo.
    echo Please try manually:
    echo   1. Open MySQL Workbench or MySQL command line
    echo   2. Connect to inventory_db
    echo   3. Run the commands from update_schema.sql
)

echo.
pause
