@echo off
cls
echo ============================================
echo   Inventory Management System
echo ============================================
echo.

REM Create directories if they don't exist
if not exist "lib" mkdir lib
if not exist "bin" mkdir bin

REM Step 1: Download MySQL Connector if needed
echo [Step 1/3] Checking MySQL Connector...
if not exist "lib\mysql-connector-j-8.0.33.jar" (
    echo Downloading MySQL Connector J 8.0.33...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.0.33/mysql-connector-j-8.0.33.jar' -OutFile 'lib\mysql-connector-j-8.0.33.jar'"
    if %errorlevel% neq 0 (
        echo ERROR: Failed to download MySQL Connector!
        echo Please download manually from: https://dev.mysql.com/downloads/connector/j/
        pause
        exit /b 1
    )
    echo Download complete!
) else (
    echo MySQL Connector already available.
)

echo.
echo [Step 2/3] Compiling Java files...
javac -encoding UTF-8 -d bin -cp "lib\mysql-connector-j-8.0.33.jar" src\main\java\com\inventory\model\*.java src\main\java\com\inventory\util\*.java src\main\java\com\inventory\dao\*.java src\main\java\com\inventory\ui\*.java

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed!
    echo.
    echo Possible reasons:
    echo   1. Java JDK is not installed
    echo   2. Java is not in your PATH
    echo   3. Syntax errors in source code
    echo.
    echo To check Java: java -version
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo [Step 3/3] Starting application...
echo If the window doesn't appear, check the error messages below.
echo.
java -cp "bin;lib\mysql-connector-j-8.0.33.jar" com.inventory.ui.InventoryManagementSystem

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Application failed to start!
    echo Check the error messages above for details.
    pause
)
