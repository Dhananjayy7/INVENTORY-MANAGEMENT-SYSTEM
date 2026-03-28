@echo off
REM Batch script to compile the Inventory Management System

echo ========================================
echo Compiling Inventory Management System
echo ========================================

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Compile all Java files
echo Compiling Java files...
javac -d bin src\main\java\com\inventory\model\*.java
javac -d bin -cp bin src\main\java\com\inventory\util\*.java
javac -d bin -cp bin src\main\java\com\inventory\dao\*.java
javac -d bin -cp bin src\main\java\com\inventory\ui\*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo Compilation successful!
    echo ========================================
    echo.
    echo To run the application, use: run.bat
) else (
    echo.
    echo ========================================
    echo Compilation failed! Check errors above.
    echo ========================================
)

pause
